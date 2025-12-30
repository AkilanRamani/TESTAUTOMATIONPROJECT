package PerformanceTestAutomation;

import static org.testng.Assert.assertTrue;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.lang.management.ManagementFactory;
import java.lang.management.ThreadInfo;
import java.lang.management.ThreadMXBean;
import java.net.HttpURLConnection;
import java.net.URI;
import java.net.URL;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.time.Duration;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Timer;
import java.util.TimerTask;
import java.util.concurrent.BrokenBarrierException;
import java.util.concurrent.Callable;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.CyclicBarrier;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.ForkJoinPool;
import java.util.concurrent.Future;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

import org.apache.commons.io.FileUtils;
import org.apache.hc.client5.http.async.methods.SimpleHttpRequest;
import org.apache.hc.client5.http.async.methods.SimpleHttpResponse;
import org.apache.hc.client5.http.config.RequestConfig;
import org.apache.hc.client5.http.impl.async.CloseableHttpAsyncClient;
import org.apache.hc.client5.http.impl.async.HttpAsyncClients;
import org.apache.hc.core5.concurrent.FutureCallback;
import org.apache.hc.core5.http.Method;
import org.json.JSONObject;
import org.testng.annotations.Test;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.node.ArrayNode;
import com.fasterxml.jackson.databind.node.ObjectNode;

import okhttp3.MediaType;
import okhttp3.MultipartBody;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.RequestBody;
import okhttp3.Response;

public class ParallelStreamTaskExecutorTest {

	private volatile boolean deadlockDetected = false;
	ExecutorService executor;
	private final Object lock = new Object(); // Synchronization lock

	@Test
	public void parallelStreamTaskExecutor() {
		String API_URL = "http://10.63.39.201:8181/RayMedi_HQ/rest/itemmaster/bulkupdate/getsupplier"; // Replace with
																										// your API
																										// endpoint
		int numRequestsPerConfig = 10; // Total number of requests
		int CONCURRENCY_LEVEL = 5; // Number of concurrent requests

		HttpClient client = HttpClient.newBuilder().connectTimeout(Duration.ofSeconds(10)).build();

		long startTime = System.currentTimeMillis();

		// Use ForkJoinPool for parallel execution with a defined concurrency level
		ForkJoinPool forkJoinPool = new ForkJoinPool(CONCURRENCY_LEVEL);

		// Counters for successful and failed requests
		AtomicInteger successCount = new AtomicInteger(0);
		AtomicInteger failureCount = new AtomicInteger(0);

		// Create a list of tasks for each request
		List<Callable<Void>> tasks = new ArrayList<>();
		for (int i = 1; i <= numRequestsPerConfig; i++) {
			final int requestNumber = i;
			tasks.add(() -> {
				HttpRequest request = HttpRequest.newBuilder().uri(URI.create(API_URL))
						.header("Content-Type", "application/json").header("Cookie", getAuthCookie())
						.timeout(Duration.ofSeconds(10)).GET() // Use GET method
						.build();

				long startRequestTime = System.currentTimeMillis();

				try {
					HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());
					long endRequestTime = System.currentTimeMillis();

					if (response.statusCode() == 200) {
						successCount.incrementAndGet();
						System.out.println("Request " + requestNumber + " Success");
						System.out.println("Request " + requestNumber + " Success - Time: "
								+ (endRequestTime - startRequestTime) + " ms");
						System.out.println("Response Body: " + response.body());
					} else {
						failureCount.incrementAndGet();
						System.err.println("Request " + requestNumber + " Failed - Status: " + response.statusCode());
						System.out.println("Request " + requestNumber + " failed - Time: "
								+ (endRequestTime - startRequestTime) + " ms");
						System.out.println("Response Body: " + response.body());
					}
				} catch (Exception e) {
					failureCount.incrementAndGet();
					System.err.println("Request " + requestNumber + " failed: " + e.getMessage());
				}
				return null;
			});
		}

		// Execute tasks in parallel within the ForkJoinPool
		forkJoinPool.submit(() -> tasks.parallelStream().forEach(task -> {
			try {
				task.call();
			} catch (Exception e) {
				e.printStackTrace();
			}
		})).join();

		// Print total duration and summary of results
		long totalEndTime = System.currentTimeMillis();
		long totalDuration = totalEndTime - startTime;

		System.out.println("All requests completed in: " + (totalDuration / 1000) + " seconds and "
				+ (totalDuration % 1000) + " milliseconds");
		System.out.println("Success count: " + successCount.get());
		System.out.println("Failure count: " + failureCount.get());
	}

	private String getAuthCookie() {
		// Replace with actual logic to generate or fetch authentication cookie
		return "JSESSIONID=A7573BF7802A652E0796FB8D14D6D075.jvm1";
	}

	@Test
	public void forkedJoinThreadPoolLoadTest()
			throws InterruptedException, java.util.concurrent.ExecutionException, TimeoutException {

		String API_URL = "http://10.63.39.201:8181/RayMedi_HQ/rest/trans/priceupdate/get/csa-info";
		; // Replace with your API endpoint
		int numRequestsPerConfig = 100; // Total number of requests
		int CONCURRENCY_LEVEL = 50; // Number of concurrent requests

		HttpClient client = HttpClient.newBuilder().connectTimeout(Duration.ofSeconds(10)).build();

		long startTime = System.currentTimeMillis();

		// Use ForkJoinPool for parallel execution with a defined concurrency level
		ForkJoinPool forkJoinPool = new ForkJoinPool(CONCURRENCY_LEVEL);

		// Counters for successful and failed requests
		AtomicInteger successCount = new AtomicInteger(0);
		AtomicInteger failureCount = new AtomicInteger(0);

		// Create a list of tasks for each request
		List<Callable<Void>> tasks = new ArrayList<>();
		for (int i = 1; i <= numRequestsPerConfig; i++) {
			final int requestNumber = i;
			tasks.add(() -> {
				HttpRequest request = HttpRequest.newBuilder().uri(URI.create(API_URL))
						.header("Content-Type", "application/json").header("Cookie", getAuthCookie())
						.timeout(Duration.ofSeconds(10)).GET() // Use GET method
						.build();
				long startRequestTime = System.currentTimeMillis();

				try {
					HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());
					long endRequestTime = System.currentTimeMillis();
					if (response.statusCode() == 200) {
						successCount.incrementAndGet();
						System.out.println("Request " + requestNumber + " Success");
						System.out.println("Request " + requestNumber + " Success - Time: "
								+ (endRequestTime - startRequestTime) + " ms");
						System.out.println("Response Body: " + response.body());

					} else {
						failureCount.incrementAndGet();
						System.err.println("Request " + requestNumber + " Failed - Status: " + response.statusCode());

						System.out.println("Request " + requestNumber + " failed - Time: "
								+ (endRequestTime - startRequestTime) + " ms");
						System.out.println("Response Body: " + response.body());
					}
				} catch (Exception e) {
					failureCount.incrementAndGet();
					System.err.println("Request " + requestNumber + " failed: " + e.getMessage());
				}
				return null;
			});
		}

		// Execute tasks in parallel within the ForkJoinPool
		List<Future<Void>> futures = forkJoinPool.invokeAll(tasks);

		// Track incomplete tasks
		List<Callable<Void>> incompleteTasks = new ArrayList<>();

		// Wait for all tasks to complete or handle timeouts
		for (Future<Void> future : futures) {
			try {
				// Set a timeout for waiting for each task to complete (e.g., 30 seconds)
				future.get(30, TimeUnit.SECONDS);
			} catch (TimeoutException e) {
				System.err.println("Task timed out");
				incompleteTasks.add(tasks.get(futures.indexOf(future))); // Track the incomplete task
			} catch (ExecutionException e) {
				System.err.println("Execution exception: " + e.getCause().getMessage());
			} catch (InterruptedException e) {
				Thread.currentThread().interrupt(); // Preserve interrupt status
				System.err.println("Task was interrupted");
			}
		}

		// Optionally retry incomplete tasks
		if (!incompleteTasks.isEmpty()) { // True
			System.out.println("Retrying incomplete tasks...");
			List<Future<Void>> retryFutures = forkJoinPool.invokeAll(incompleteTasks);
			for (Future<Void> retryFuture : retryFutures) {
				retryFuture.get(30, TimeUnit.SECONDS); // Retry with timeout handling
			}
		}

		// Print total duration and summary of results
		long totalEndTime = System.currentTimeMillis();
		long totalDuration = totalEndTime - startTime;
		System.out.println("All requests completed in: " + (totalDuration / 1000) + " seconds and "
				+ (totalDuration % 1000) + " milliseconds");
		System.out.println("Success count: " + successCount.get());
		System.out.println("Failure count: " + failureCount.get());
	}

	@Test
	public void executeGetLoadTest() {
		int numRequestsPerConfig = 1000;
		java.net.http.HttpClient client = java.net.http.HttpClient.newHttpClient();
		List<CompletableFuture<Void>> futures = new ArrayList<>();
		String API_URL = "http://10.63.39.201:8181/RayMedi_HQ/rest/itemgrouping/detail/1/56";

		long startTime = System.currentTimeMillis(); // Start time for total execution

		// Loop to create and send multiple GET requests
		for (int i = 0; i < numRequestsPerConfig; i++) {
			final int requestId = i + 1;

			CompletableFuture<Void> future = CompletableFuture.runAsync(() -> {
				long requestStartTime = System.currentTimeMillis(); // Start time for each request
				HttpRequest request = HttpRequest.newBuilder().uri(URI.create(API_URL))
						.header("Cookie", getAuthCookie()).GET().build();

				// Send asynchronous request and handle response
				client.sendAsync(request, HttpResponse.BodyHandlers.ofString()).thenAccept(response -> {
					long requestEndTime = System.currentTimeMillis(); // End time for each request
					long requestDuration = requestEndTime - requestStartTime; // Duration in milliseconds
					System.out.println("Request " + requestId + " - Response code: " + response.statusCode()
							+ ", Time taken for this request: " + requestDuration + " ms");
				}).exceptionally(ex -> {
					long requestEndTime = System.currentTimeMillis(); // End time for each request
					long requestDuration = requestEndTime - requestStartTime; // Duration in milliseconds
					System.err.println("Request " + requestId + " - Request failed after " + requestDuration + " ms: "
							+ ex.getMessage());
					return null;
				});
			});
			futures.add(future);

			try {
				Thread.sleep(10); // Optional: 10 milliseconds delay to throttle requests
			} catch (InterruptedException e) {
				Thread.currentThread().interrupt();
			}
		}

		// Wait for all requests to complete
		CompletableFuture<Void> allOf = CompletableFuture.allOf(futures.toArray(new CompletableFuture[0]));
		allOf.join(); // Ensure all futures are completed

		long endTime = System.currentTimeMillis(); // End time for total execution
		long totalDuration = endTime - startTime; // Total duration in milliseconds
		long totalDurationInSeconds = totalDuration / 1000; // Convert to seconds
		long millisecondsRemaining = totalDuration % 1000; // Remaining milliseconds

		System.out.println("All requests completed in: " + totalDurationInSeconds + " seconds and "
				+ millisecondsRemaining + " milliseconds");
		System.out.println("All requests completed in: " + totalDuration + " ms");
		System.out.println("All requests completed.");
	}

	@Test
	public void executeGetLoadTestForPrallel() {
		int numRequestsPerConfig = 1000;
		String API_URL = "http://10.63.39.201:8181/RayMedi_HQ/rest/itemgrouping/detail/1/56";

		// Create a fixed thread pool with a specific number of threads
		int numThreads = 10; // Set the number of threads in the pool
		ExecutorService executorService = Executors.newFixedThreadPool(numThreads);

		HttpClient client = HttpClient.newHttpClient();
		List<CompletableFuture<Void>> futures = new ArrayList<>();
		long startTime = System.currentTimeMillis(); // Start time for total execution

		// Loop to create and send multiple GET requests
		for (int i = 0; i < numRequestsPerConfig; i++) {
			final int requestId = i + 1;

			// Asynchronous task that runs when the loop executes
			CompletableFuture<Void> future = CompletableFuture.runAsync(() -> {
				long requestStartTime = System.currentTimeMillis(); // Start time for each request

				// Create GET request
				HttpRequest request = HttpRequest.newBuilder().uri(URI.create(API_URL))
						.header("Cookie", getAuthCookie()).GET().build();

				// Send asynchronous request and handle response
				client.sendAsync(request, HttpResponse.BodyHandlers.ofString()).thenAccept(response -> {
					long requestEndTime = System.currentTimeMillis(); // End time for each request
					long requestDuration = requestEndTime - requestStartTime; // Duration in milliseconds
					System.out.println("Request " + requestId + " - Response code: " + response.statusCode()
							+ ", Time taken for this request: " + requestDuration + " ms");
				}).exceptionally(ex -> {
					long requestEndTime = System.currentTimeMillis(); // End time for each request
					long requestDuration = requestEndTime - requestStartTime; // Duration in milliseconds
					System.err.println("Request " + requestId + " - Request failed after " + requestDuration + " ms: "
							+ ex.getMessage());
					return null; // Return null to indicate the exception handling is complete
				});
			}, executorService); // Pass the ExecutorService to runAsync

			futures.add(future);

			try {
				Thread.sleep(10); // Optional: 10 milliseconds delay to throttle requests
			} catch (InterruptedException e) {
				Thread.currentThread().interrupt();
			}
		}

		// Wait for all requests to complete
		CompletableFuture<Void> allOf = CompletableFuture.allOf(futures.toArray(new CompletableFuture[0]));
		allOf.join(); // Wait for all tasks to complete

		long endTime = System.currentTimeMillis(); // End time for total execution
		long totalDuration = endTime - startTime; // Total duration in milliseconds
		long totalDurationInSeconds = totalDuration / 1000; // Convert to seconds
		long millisecondsRemaining = totalDuration % 1000; // Remaining milliseconds

		System.out.println("All requests completed in: " + totalDurationInSeconds + " seconds and "
				+ millisecondsRemaining + " milliseconds");
		System.out.println("All requests completed in: " + totalDuration + " ms");
		System.out.println("All requests completed.");

		// Shutdown the executor service to release resources
		executorService.shutdown();

	}

	@Test
	public void forkedJoinThreadPoolLoadTest1() throws InterruptedException, ExecutionException, TimeoutException {
		int NUM_REQUESTS_PER_CONFIG = 100;
		final int CONCURRENCY_LEVEL = 50;
		HttpClient client = HttpClient.newBuilder().connectTimeout(Duration.ofSeconds(10)).build();

		long startTime = System.currentTimeMillis();

		// Create ExecutorService with a fixed thread pool (instead of ForkJoinPool)
		ExecutorService executorService = Executors.newFixedThreadPool(CONCURRENCY_LEVEL);

		// Atomic counters for success and failure counts
		AtomicInteger successCount = new AtomicInteger(0);
		AtomicInteger failureCount = new AtomicInteger(0);

		// Create a list of tasks for each request
		List<Callable<Void>> tasks = new ArrayList<>();
		for (int i = 1; i <= NUM_REQUESTS_PER_CONFIG; i++) {
			final int requestNumber = i;
			tasks.add(() -> {
				HttpRequest request = HttpRequest.newBuilder()
						.uri(URI.create("http://10.63.39.201:8181/RayMedi_HQ/rest/trans/priceupdate/get/csa-info"))
						.header("Content-Type", "application/json").header("Cookie", getAuthCookie()) // Replace with
																										// actual auth
																										// logic
						.timeout(Duration.ofSeconds(10)).GET().build();

				long requestStartTime = System.currentTimeMillis();

				try {
					HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());
					long requestEndTime = System.currentTimeMillis();

					if (response.statusCode() == 200) {
						successCount.incrementAndGet();
						System.out.println("Request " + requestNumber + " Success - Time: "
								+ (requestEndTime - requestStartTime) + " ms");
						System.out.println("Response Body: " + response.body());
					} else {
						failureCount.incrementAndGet();
						System.err.println("Request " + requestNumber + " Failed - Status: " + response.statusCode());
						System.out.println("Response Body: " + response.body());
					}
				} catch (Exception e) {
					failureCount.incrementAndGet();
					System.err.println("Request " + requestNumber + " failed: " + e.getMessage());
				}
				return null;
			});
		}

		// Execute tasks in parallel using ExecutorService
		List<Future<Void>> futures = executorService.invokeAll(tasks);

		// Handle task results and timeouts
		List<Callable<Void>> incompleteTasks = new ArrayList<>();
		for (int i = 0; i < futures.size(); i++) {
			try {
				// Set a timeout for task completion
				futures.get(i).get(30, TimeUnit.SECONDS);
			} catch (TimeoutException e) {
				System.err.println("Task " + (i + 1) + " timed out");
				incompleteTasks.add(tasks.get(i)); // Track incomplete tasks
			} catch (ExecutionException e) {
				System.err.println("Execution exception for Task " + (i + 1) + ": " + e.getCause().getMessage());
			} catch (InterruptedException e) {
				Thread.currentThread().interrupt();
				System.err.println("Task " + (i + 1) + " was interrupted");
			}
		}

		// Retry incomplete tasks, if any
		if (!incompleteTasks.isEmpty()) {
			System.out.println("Retrying incomplete tasks...");
			List<Future<Void>> retryFutures = executorService.invokeAll(incompleteTasks);
			for (Future<Void> retryFuture : retryFutures) {
				retryFuture.get(30, TimeUnit.SECONDS); // Retry with timeout handling
			}
		}

		// Calculate total execution time and print results
		long totalEndTime = System.currentTimeMillis();
		long totalDuration = totalEndTime - startTime;

		System.out.println("All requests completed in: " + (totalDuration / 1000) + " seconds and "
				+ (totalDuration % 1000) + " milliseconds");
		System.out.println("Success count: " + successCount.get());
		System.out.println("Failure count: " + failureCount.get());

		// Shutdown executor service
		executorService.shutdown();
	}

	@Test
	public void taskTimerScheduleExecute() {

		String API_URL = "http://10.63.39.201:8181/RayMedi_HQ/rest/trans/priceupdate/get/assembly-auto-update-prop";
		int NUM_REQUESTS_PER_CONFIG = 100; // Total number of requests

		// Atomic counters for success and failure counts
		AtomicInteger successCount = new AtomicInteger(0);
		AtomicInteger failureCount = new AtomicInteger(0);

		// Create HTTP client
		HttpClient client = HttpClient.newBuilder().connectTimeout(Duration.ofSeconds(10)).build();

		Timer timer = new Timer();
		long startTime = System.currentTimeMillis();

		// Schedule the requests
		for (int i = 1; i <= NUM_REQUESTS_PER_CONFIG; i++) {
			final int requestNumber = i;
			timer.schedule(new TimerTask() {
				@Override
				public void run() {
					long startRequestTime = System.currentTimeMillis();
					HttpRequest request = HttpRequest.newBuilder().uri(URI.create(API_URL))
							.header("Content-Type", "application/json").header("Cookie", getAuthCookie())
							.timeout(Duration.ofSeconds(10)).GET().build();

					try {
						HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());
						long endRequestTime = System.currentTimeMillis();

						if (response.statusCode() == 200) {
							successCount.incrementAndGet();
							System.out.printf("Request %d Success - Time: %d ms%n", requestNumber,
									(endRequestTime - startRequestTime));
							System.out.println("Response Body: " + response.body());
						} else {
							failureCount.incrementAndGet();
							System.err.printf("Request %d Failed - Status: %d - Time: %d ms%n", requestNumber,
									response.statusCode(), (endRequestTime - startRequestTime));
							System.out.println("Response Body: " + response.body());
						}
					} catch (Exception e) {
						failureCount.incrementAndGet();
						long endRequestTime = System.currentTimeMillis();
						System.err.printf("Request %d failed: %s - Time: %d ms%n", requestNumber, e.getMessage(),
								(endRequestTime - startRequestTime));
					}
				}
			}, i * 100); // Delay each request by 100ms
		}

		// Wait for all tasks to complete
		try {
			Thread.sleep(NUM_REQUESTS_PER_CONFIG * 100 + 1000); // Wait for all requests to complete
		} catch (InterruptedException e) {
			Thread.currentThread().interrupt();
			System.err.println("Main thread was interrupted while waiting for tasks to complete.");
		}

		// Cancel the timer after use
		timer.cancel();

		// Print total duration and summary of results
		long totalEndTime = System.currentTimeMillis();
		long totalDuration = totalEndTime - startTime;
		System.out.printf("All requests completed in: %d seconds and %d milliseconds%n", totalDuration / 1000,
				totalDuration % 1000);
		System.out.println("Success count: " + successCount.get());
		System.out.println("Failure count: " + failureCount.get());
	}

	@Test
	public void ScheduledExecutorServiceTest() throws InterruptedException {
		final String API_URL = "http://10.63.39.201:8181/RayMedi_HQ/rest/trans/itemconversion/defaultApplicableOnline"; // Replace
																														// with
																														// your
																														// API
																														// endpoint
		final int NUM_REQUESTS_PER_CONFIG = 100; // Total number of requests
		final int THREAD_POOL_SIZE = 10; // Number of threads in the thread pool

		// Create the HTTP client
		HttpClient client = HttpClient.newBuilder().connectTimeout(Duration.ofSeconds(10)).build();

		// Track the start time
		long startTime = System.currentTimeMillis();

		// Create a ScheduledExecutorService for periodic task execution
		ScheduledExecutorService scheduler = Executors.newScheduledThreadPool(THREAD_POOL_SIZE);

		// Atomic counters for completed and failed requests
		AtomicInteger successCount = new AtomicInteger(0);
		AtomicInteger failureCount = new AtomicInteger(0);

		// Schedule tasks to execute at fixed intervals
		for (int i = 1; i <= NUM_REQUESTS_PER_CONFIG; i++) {
			final int requestNumber = i;

			scheduler.schedule(() -> {
				long requestStartTime = System.currentTimeMillis();
				System.out.printf("Request %d Start - Time: %d ms%n", requestNumber, requestStartTime);

				HttpRequest request = HttpRequest.newBuilder().uri(URI.create(API_URL))
						.header("Content-Type", "application/json").header("Cookie", getAuthCookie()) // Add
																										// authentication
																										// cookie
						.timeout(Duration.ofSeconds(10)).GET().build();

				try {
					// Send the request and handle the response
					HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());
					long requestEndTime = System.currentTimeMillis();
					long requestDuration = requestEndTime - requestStartTime;

					if (response.statusCode() == 200) {
						successCount.incrementAndGet();
						System.out.printf("Request %d Success - Duration: %d ms%n", requestNumber, requestDuration);
						System.out.println("Response Body: " + response.body());
					} else {
						failureCount.incrementAndGet();
						System.err.printf("Request %d Failed - Status: %d - Duration: %d ms%n", requestNumber,
								response.statusCode(), requestDuration);
						System.out.println("Response Body: " + response.body());
					}
				} catch (Exception e) {
					long requestEndTime = System.currentTimeMillis();
					long requestDuration = requestEndTime - requestStartTime;
					failureCount.incrementAndGet();
					System.err.printf("Request %d failed: %s - Duration: %d ms%n", requestNumber, e.getMessage(),
							requestDuration);
				}
			}, i * 10, TimeUnit.MILLISECONDS); // Stagger requests by 10 milliseconds each
		}

		// Await termination and shutdown scheduler
		scheduler.shutdown();
		if (!scheduler.awaitTermination(1, TimeUnit.MINUTES)) { // Adjust timeout based on your request volume
			System.err.println("Scheduler did not terminate within the specified time.");
		}

		// Calculate and print the total duration
		long totalEndTime = System.currentTimeMillis();
		long totalDuration = totalEndTime - startTime;
		System.out.printf("All requests completed in: %d seconds and %d milliseconds%n", totalDuration / 1000,
				totalDuration % 1000);
		System.out.println("Success count: " + successCount.get());
		System.out.println("Failure count: " + failureCount.get());
	}

	@Test
	public void test1() {
		// Creating an IntStream
		IntStream stream = IntStream.rangeClosed(1, 3);

		// Displaying the elements in range
		// including the lower and upper bound
		stream.forEach(System.out::println);

		int numRequestsPerConfig = 10; // Specify the total number of requests

		// Generate a list of integers from 1 to numRequestsPerConfig (inclusive)
		List<Integer> requestNumbers = IntStream.rangeClosed(1, numRequestsPerConfig).boxed() // Convert IntStream to
																								// Stream<Integer>
				.collect(Collectors.toList()); // Collect into a List<Integer>

		// Print the generated list
		System.out.println("Generated Request Numbers: " + requestNumbers);

	}

	@Test
	public void parallelStreamLoadTestForGetReq() {
		String API_URL = "http://10.63.39.201:8181/RayMedi_HQ/rest/trans/itemconversion/get/item-info?itemName=&itemCode=&isMapped=no&selectAll=1"; // Replace
																																					// with
																																					// your
																																					// API
																																					// endpoint
		int numRequestsPerConfig = 100; // Total number of requests
		HttpClient client = HttpClient.newBuilder().connectTimeout(Duration.ofSeconds(10)).build();

		long startTime = System.currentTimeMillis();

		// Generate a list of request numbers from 1 to numRequestsPerConfig (inclusive)
		List<Integer> requestNumbers = IntStream.rangeClosed(1, numRequestsPerConfig).boxed()
				.collect(Collectors.toList());

		// Use parallel stream to send requests concurrently
		requestNumbers.parallelStream().forEach(requestNumber -> {
			long requestStartTime = System.currentTimeMillis(); // Start time of the request
			System.out.println("Request " + requestNumber + " Start - Time: " + requestStartTime);

			// Build the GET request
			HttpRequest request = HttpRequest.newBuilder().uri(URI.create(API_URL))
					.header("Content-Type", "application/json").header("Cookie", getAuthCookie()) // Ensure
																									// getAuthCookie()
																									// provides valid
																									// cookies
					.timeout(Duration.ofSeconds(10)).GET() // Use GET method
					.build();

			try {
				// Send the GET request
				HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());
				long requestEndTime = System.currentTimeMillis(); // End time of the request
				long requestDuration = requestEndTime - requestStartTime; // Duration of the request

				// Log the results
				if (response.statusCode() == 200) {
					System.out.println("Request " + requestNumber + " Success");
					System.out.println("Request " + requestNumber + " Duration: " + requestDuration + " ms");
					System.out.println("Response Body: " + response.body());
				} else {
					System.out.println("Request " + requestNumber + " Failed");
					System.out.println("Request " + requestNumber + " Duration: " + requestDuration + " ms");
					System.out.println("Response Body: " + response.body());
				}
			} catch (Exception e) {
				long requestEndTime = System.currentTimeMillis(); // End time of the request (in case of failure)
				long requestDuration = requestEndTime - requestStartTime; // Duration of the request

				System.err.println("Request " + requestNumber + " failed: " + e.getMessage());
				System.out.println("Request " + requestNumber + " Duration: " + requestDuration + " ms");
			}
		});

		long totalEndTime = System.currentTimeMillis();
		long totalDuration = totalEndTime - startTime;
		System.out.println("All requests completed in: " + (totalDuration / 1000) + " seconds and "
				+ (totalDuration % 1000) + " milliseconds");
	}

	@Test
	public void asyncSupplyReqLoadTest()
			throws java.util.concurrent.ExecutionException, InterruptedException, TimeoutException {
		String API_URL = "http://10.63.39.201:8181/RayMedi_HQ/rest/trans/itemconversion/get/item-info?itemName=&itemCode=&isMapped=no&selectAll=1"; // Replace
		// endpoint
		int numRequestsPerConfig = 100; // Total number of requests

		// Create an HttpClient with a connection timeout
		HttpClient client = HttpClient.newBuilder().connectTimeout(Duration.ofSeconds(10)).build();

		long startTime = System.currentTimeMillis();

		// List to hold CompletableFuture instances for tracking request completion
		List<CompletableFuture<Void>> futures = new ArrayList<>();

		// Schedule requests asynchronously using IntStream
		IntStream.rangeClosed(1, numRequestsPerConfig).forEach(requestNumber -> {
			CompletableFuture<Void> future = CompletableFuture.runAsync(() -> {
				long requestStartTime = System.currentTimeMillis();
				System.out.println("Request " + requestNumber + " Start - Time: " + requestStartTime);

				// Build the GET request
				HttpRequest request = HttpRequest.newBuilder().uri(URI.create(API_URL))
						.header("Content-Type", "application/json").header("Cookie", getAuthCookie()) // Ensure
																										// `getAuthCookie()`
																										// returns valid
																										// cookies
						.timeout(Duration.ofSeconds(10)).GET() // Use GET method
						.build();

				try {
					// Send the GET request
					HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());
					long requestEndTime = System.currentTimeMillis();
					System.out.println("Request " + requestNumber + " End - Time: " + requestEndTime);
					System.out.println(
							"Request " + requestNumber + " Duration: " + (requestEndTime - requestStartTime) + " ms");

					// Handle response
					if (response.statusCode() == 200) {
						System.out.println("Request " + requestNumber + " Success");
						System.out.println("Response Body: " + response.body());
					} else {
						System.err.println(
								"Request " + requestNumber + " Failed - Status Code: " + response.statusCode());
						System.err.println("Response Body: " + response.body());
					}
				} catch (IOException e) {
					long requestEndTime = System.currentTimeMillis();
					System.err.println("Request " + requestNumber + " Failed: " + e.getMessage());
					System.err.println(
							"Request " + requestNumber + " Duration: " + (requestEndTime - requestStartTime) + " ms");
					Thread.currentThread().interrupt(); // Reset the interrupted status
				} catch (InterruptedException e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				}
			});
			futures.add(future);
		});

		// Wait for all requests to complete
		CompletableFuture<Void> allOf = CompletableFuture.allOf(futures.toArray(new CompletableFuture[0]));
		try {
			allOf.get(30, TimeUnit.SECONDS);
		} catch (InterruptedException | ExecutionException e) {
			System.err.println("Error while waiting for all requests to complete: " + e.getMessage());
			e.printStackTrace();
			Thread.currentThread().interrupt(); // Reset the interrupted status
		}

		long totalEndTime = System.currentTimeMillis();
		long totalDuration = totalEndTime - startTime;
		System.out.println("All requests completed in: " + (totalDuration / 1000) + " seconds and "
				+ (totalDuration % 1000) + " milliseconds");
	}

	@Test
	public void runAsynchronousReqGetCall() {
		String API_URL = "http://10.63.39.201:8181/RayMedi_HQ/rest/trans/priceupdate/get/csa-info"; // Replace with your
																									// endpoint
		int numRequestsPerConfig = 100;
		long startTime = System.currentTimeMillis();

		// Step 1: Create a custom ForkJoinPool with 50 threads
		ForkJoinPool customPool = new ForkJoinPool(50);

		try {
			// Step 2: Create a list of CompletableFutures for asynchronous tasks
			List<CompletableFuture<Void>> requests = IntStream.rangeClosed(1, numRequestsPerConfig)
					.mapToObj(requestId -> CompletableFuture.runAsync(() -> {
						long requestStartTime = System.currentTimeMillis(); // Start time for each request
						System.out.println("Sending GET request #" + requestId + " Start Time: " + requestStartTime);

						// Setup HTTP client and request
						HttpClient client = HttpClient.newHttpClient();
						HttpRequest request = HttpRequest.newBuilder().header("Content-Type", "application/json")
								.header("Cookie", getAuthCookie()) // Replace with a valid cookie
								.uri(URI.create(API_URL)).GET().build();

						// Asynchronous HTTP GET request
						client.sendAsync(request, HttpResponse.BodyHandlers.ofString()).thenAccept(response -> {
							long requestEndTime = System.currentTimeMillis();
							long requestDuration = requestEndTime - requestStartTime; // Duration for this request

							// Log response status and body
							System.out.println(
									"Request #" + requestId + " completed with status code: " + response.statusCode());
							System.out.println("Request #" + requestId + " Response Body: " + response.body());
							System.out.println("Request #" + requestId + " Duration: " + requestDuration + " ms");
						}).exceptionally(ex -> {
							long requestEndTime = System.currentTimeMillis();
							long requestDuration = requestEndTime - requestStartTime;
							System.err.println("Request #" + requestId + " failed with exception: " + ex.getMessage());
							System.err.println("Request #" + requestId + " Duration: " + requestDuration + " ms");
							return null;
						}).join(); // Wait for the current request to complete
					}, customPool)).collect(Collectors.toList());

			// Wait for all requests to complete
			CompletableFuture.allOf(requests.toArray(new CompletableFuture[0])).join();

			long totalEndTime = System.currentTimeMillis();
			long totalDuration = totalEndTime - startTime;
			System.out.println("All requests completed in: " + (totalDuration / 1000) + " seconds and "
					+ (totalDuration % 1000) + " milliseconds");
		} finally {
			// Ensure the custom thread pool is properly shut down
			customPool.shutdown();
			try {
				if (!customPool.awaitTermination(60, TimeUnit.SECONDS)) {
					System.err.println("Custom thread pool did not terminate properly.");
				}
			} catch (InterruptedException e) {
				System.err.println("Thread pool termination interrupted: " + e.getMessage());
				Thread.currentThread().interrupt(); // Restore the interrupted status
			}
		}
	}

	@Test
	public void test13() {

		CompletableFuture<String> future = CompletableFuture.supplyAsync(() -> {
			try {
				// Simulate a delay (e.g., fetching data from a remote server)
				System.out.println("Task started...");
				Thread.sleep(2000); // Simulating a 2-second delay
			} catch (InterruptedException e) {
				e.printStackTrace();
			}
			return "Hello, CompletableFuture!"; // The result of the task
		});

		// Step 2: Apply a callback to process the result when it's ready
		future.thenAccept(result -> {
			System.out.println("Result received: " + result);
		});

		// Step 3: Block the main thread until the CompletableFuture is complete (for
		// demonstration purposes)
		try {
			String result = future.get(); // Blocking to get the result of the asynchronous task
			System.out.println("Final result: " + result); // Prints the final result once the task is complete
		} catch (InterruptedException | ExecutionException e) {
			e.printStackTrace();
		}

		System.out.println("Main thread is not blocked while waiting for the result!");
	}

	@Test
	public void closeableHTTPClientasyncRequest() {
		String API_URL = "http://10.63.39.201:8181/RayMedi_HQ/rest/trans/priceupdate/get/csa-info";
		int numRequestsPerConfig = 100;

		// Correct RequestConfig setup for HttpClient 5
		RequestConfig requestConfig = RequestConfig.custom().setConnectionRequestTimeout(5000, TimeUnit.MILLISECONDS)
				.setResponseTimeout(5000, TimeUnit.MILLISECONDS).build();

		// Create and start the async HTTP client using HttpAsyncClients (client5)
		CloseableHttpAsyncClient asyncClient = HttpAsyncClients.custom().setDefaultRequestConfig(requestConfig).build();

		asyncClient.start();

		long startTime = System.currentTimeMillis();

		// Create a latch to wait for all requests to complete
		CountDownLatch latch = new CountDownLatch(numRequestsPerConfig);

		// Loop to trigger asynchronous requests
		for (int i = 1; i <= numRequestsPerConfig; i++) {
			final int requestNumber = i;
			long requestStartTime = System.currentTimeMillis();
			System.out.println("Request " + requestNumber + " Start - Time: " + requestStartTime);

			// Create a SimpleHttpRequest
			SimpleHttpRequest request = SimpleHttpRequest.create(Method.GET, URI.create(API_URL));

			// Adding request headers
			request.addHeader("Content-Type", "application/json");
			request.addHeader("Cookie", getAuthCookie()); // Add your cookie handling logic here
			asyncClient.execute(request, new FutureCallback<SimpleHttpResponse>() {

				@Override
				public void completed(SimpleHttpResponse result) {
					long requestEndTime = System.currentTimeMillis();
					System.out.println("Request completed at: " + requestEndTime);
					System.out.println("Request duration: " + (requestEndTime - requestStartTime) + " ms");
					if (result != null) {
						String responseBody = result.getBodyText();
						System.out.println("Request completed with status code: " + result.getCode());
						System.out.println("Response Body: " + responseBody);
					}
					latch.countDown();

				}

				@Override
				public void failed(Exception ex) {
					System.out.println("Request failed with exception: " + ex.getMessage());
					latch.countDown();
				}

				@Override
				public void cancelled() {
					System.out.println("Request was cancelled.");
					latch.countDown();
				}
			}

			);
		}

		// Wait for all requests to finish
		try {
			latch.await(); // Block the current thread until all requests are completed
		} catch (InterruptedException e) {
			System.out.println("Waiting for requests to finish was interrupted.");
		}

		long totalEndTime = System.currentTimeMillis();
		long totalDuration = totalEndTime - startTime;
		System.out.println("All requests completed in: " + (totalDuration / 1000) + " seconds and "
				+ (totalDuration % 1000) + " milliseconds");

		// Close the client after all requests are processed
		try {
			asyncClient.close();
		} catch (IOException e) {
			System.out.println("Failed to close HTTP client: " + e.getMessage());
		}
	}

	@Test
	public void LoadTestWithoutExecutorService() throws InterruptedException {
		List<Long> responseTimes = new ArrayList<>();
		List<Thread> threads = new ArrayList<>();
		long totalStartTime = System.currentTimeMillis();

		// Print test header
		System.out.println("Load Test Without Executor Service");

		// Create and start each thread
		for (int i = 0; i < 10; i++) {
			Thread thread = new Thread(() -> {
				long requestStartTime = System.currentTimeMillis();
				ApiResponse apiResponse = sendApiRequestCall();
				long requestEndTime = System.currentTimeMillis();
				long responseTime = requestEndTime - requestStartTime;

				synchronized (responseTimes) {
					responseTimes.add(responseTime);

					// Print timing and response details for each request
					System.out
							.println("Request #" + responseTimes.size() + " - Response Time: " + responseTime + " ms");
					System.out.println(
							"Request #" + responseTimes.size() + " - Status Code: " + apiResponse.getStatusCode());
					System.out.println(
							"Request #" + responseTimes.size() + " - Response Body: " + apiResponse.getResponseBody());
				}
			});
			threads.add(thread);
			thread.start();
			System.out.println("Thread #" + threads.size() + " started.");
		}

		// Wait for all threads to complete
		for (Thread thread : threads) {
			thread.join();
			System.out.println("Thread completed.");
		}

		long totalEndTime = System.currentTimeMillis();
		long totalDuration = totalEndTime - totalStartTime;
		double averageTime = responseTimes.stream().mapToLong(Long::longValue).average().orElse(0.0);

		// Print total and average timing
		System.out.println("Total time for " + responseTimes.size() + " requests: " + totalDuration + " ms");
		System.out.println("Average response time per request: " + averageTime + " ms");
	}

	// Method to send an API request and return the response as ApiResponse
	private ApiResponse sendApiRequestCall() {
		long startTime = System.currentTimeMillis();
		StringBuilder responseBody = new StringBuilder();
		int statusCode = -1;

		try {
			String API_URL = "http://10.63.39.202:8181/RayMedi_HQ/rest/outletmaster/outlets";
			URL url = new URL(API_URL);
			HttpURLConnection connection = (HttpURLConnection) url.openConnection();
			connection.setRequestMethod("GET");
			connection.setConnectTimeout(5000);
			connection.setReadTimeout(5000);
			connection.addRequestProperty("Cookie", getAuthCookie());

			statusCode = connection.getResponseCode();
			BufferedReader reader;

			if (statusCode == HttpURLConnection.HTTP_OK) {
				reader = new BufferedReader(new InputStreamReader(connection.getInputStream()));
				System.out.println("Request successful. Status Code: " + statusCode);
			} else {
				reader = new BufferedReader(new InputStreamReader(connection.getErrorStream()));
				System.out.println("Request failed with response code: " + statusCode);
			}

			String inputLine;
			while ((inputLine = reader.readLine()) != null) {
				responseBody.append(inputLine);
			}
			reader.close();

		} catch (IOException e) {
			System.out.println("Request failed: " + e.getMessage());
		}

		long endTime = System.currentTimeMillis();
		System.out.println("Request completed in " + (endTime - startTime) + " ms.");

		return new ApiResponse(statusCode, responseBody.toString());
	}

	// ApiResponse class to hold status code and response body
	private static class ApiResponse {
		private final int statusCode;
		private final String responseBody;

		public ApiResponse(int statusCode, String responseBody) {
			this.statusCode = statusCode;
			this.responseBody = responseBody;
		}

		public int getStatusCode() {
			return statusCode;
		}

		public String getResponseBody() {
			return responseBody;
		}
	}

	@Test
	public void ApiLoadTester() throws InterruptedException {
		int CONCURRENCY_LEVEL = 100;
		int numRequestsPerConfig = 1000;
		String API_URL = "http://10.63.39.201:8181/RayMedi_HQ/rest/markupDown/getPriceLevel";

		HttpClient client = HttpClient.newBuilder().connectTimeout(Duration.ofSeconds(10)).build();

		CountDownLatch latch = new CountDownLatch(numRequestsPerConfig); // Initialize the latch with total requests
																			// count
		List<CompletableFuture<Void>> futures = new ArrayList<>();
		AtomicInteger requestCounter = new AtomicInteger(1); // To keep track of request number
		AtomicInteger successCount = new AtomicInteger(0); // To count successful requests
		AtomicInteger failureCount = new AtomicInteger(0); // To count failed requests
		long startTime = System.currentTimeMillis(); // Start time to measure total duration

		// Start a loop from 1 to NUM_REQUESTS (inclusive)
		for (int i = 1; i <= numRequestsPerConfig; i++) {
			CompletableFuture<Void> future = CompletableFuture.runAsync(() -> {
				int currentRequestNumber = requestCounter.getAndIncrement(); // Get and increment request number
				HttpRequest request = HttpRequest.newBuilder().uri(URI.create(API_URL))
						.header("Content-Type", "application/json").header("Cookie", getAuthCookie())
						.timeout(Duration.ofSeconds(10)).GET() // Use POST if you are sending data
						.build();

				long requestStartTime = System.currentTimeMillis();

				client.sendAsync(request, HttpResponse.BodyHandlers.ofString()).thenAccept(response -> {
					long requestEndTime = System.currentTimeMillis();
					long duration = requestEndTime - requestStartTime;
					if (response.statusCode() == 200) {
						successCount.incrementAndGet();
						System.out.println("Request " + currentRequestNumber + " Success - Time: " + duration + " ms");
						System.out.println("Response Body: " + response.body());
					} else {
						failureCount.incrementAndGet();
						System.err.println("Request " + currentRequestNumber + " Failed - Status: "
								+ response.statusCode() + ", Time: " + duration + " ms");
						System.err.println("Response Body: " + response.body());
					}
					latch.countDown(); // Decrement latch count when request is done
				}).exceptionally(ex -> {
					failureCount.incrementAndGet();
					System.err.println("Request " + currentRequestNumber + " failed: " + ex.getMessage());
					latch.countDown(); // Decrement latch count if there is an exception
					return null;
				});
			});
			futures.add(future); // Add future to list

			// Control concurrency with batch processing
			if (i > 0 && i % CONCURRENCY_LEVEL == 0) {
				latch.await(10, TimeUnit.SECONDS); // Wait for the batch of requests to complete
			}
		}

		// Wait for all requests to complete
		CompletableFuture.allOf(futures.toArray(new CompletableFuture[0])).join();
		latch.await(); // Ensure all requests have completed

		long totalEndTime = System.currentTimeMillis();
		long totalDuration = totalEndTime - startTime;
		System.out.println("All requests completed in: " + (totalDuration / 1000) + " seconds and "
				+ (totalDuration % 1000) + " milliseconds");
		System.out.println("Successful requests: " + successCount.get());
		System.out.println("Failed requests: " + failureCount.get());
	}

	@Test
	public void cyclicBarrierGetCallTest()
			throws BrokenBarrierException, java.util.concurrent.ExecutionException, IOException {
		int maxRetries = 3;
		int CONCURRENCY_LEVEL = 2;
		int numRequestsPerConfig = 5;
		String API_URL = "http://10.63.39.201:8181/RayMedi_HQ/rest/trans/priceupdate/get/csa-info";

		HttpClient client = HttpClient.newBuilder().connectTimeout(Duration.ofSeconds(30)).build();
		AtomicInteger successCount = new AtomicInteger(0);
		AtomicInteger failureCount = new AtomicInteger(0);

		long startTime = System.currentTimeMillis();
		ExecutorService executor = Executors.newFixedThreadPool(CONCURRENCY_LEVEL * 2); // Increased the thread pool
																						// size to handle more
		// tasks
		CyclicBarrier barrier = new CyclicBarrier(CONCURRENCY_LEVEL, () -> {
			// Called when all threads in the batch reach the barrier
			System.out.println("Batch of " + CONCURRENCY_LEVEL + " requests completed.");
		});

		// Start submitting requests
		List<Future<?>> futures = new ArrayList<>();
		for (int i = 1; i <= numRequestsPerConfig; i++) {
			final int requestNumber = i;
			futures.add(executor.submit(() -> {
				HttpRequest request = HttpRequest.newBuilder().uri(URI.create(API_URL))
						.header("Content-Type", "application/json").header("Cookie", getAuthCookie())
						.timeout(Duration.ofSeconds(10)) // Timeout for the HTTP request
						.GET() // Change from POST to GET
						.build();

				int attempt = 0;
				boolean success = false;
				while (attempt < maxRetries && !success) {
					try {
						attempt++;
						// Log the request attempt
						System.out
								.println("Request " + requestNumber + " - Attempt " + attempt + " is being processed.");
						long startRequestTime = System.currentTimeMillis();
						HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());
						long endRequestTime = System.currentTimeMillis();

						if (response.statusCode() == 200) {
							successCount.incrementAndGet();
							success = true;
							System.out.println("Request " + requestNumber + " Success - Time: "
									+ (endRequestTime - startRequestTime) + " ms");
							System.out.println("Response Body: " + response.body());
						} else {
							System.err.println("Request " + requestNumber + " Attempt " + attempt + " Failed - Status: "
									+ response.statusCode() + ", Time: " + (endRequestTime - startRequestTime) + " ms");
							System.err.println("Response Body: " + response.body());
							failureCount.incrementAndGet();
						}
					} catch (Exception e) {
						System.err.println(
								"Request " + requestNumber + " Attempt " + attempt + " failed: " + e.getMessage());
						failureCount.incrementAndGet();
					}
				}

				try {
					// Log the thread reaching the barrier
					System.out.println("Thread for request " + requestNumber + " reaching the barrier.");
					barrier.await(130, TimeUnit.SECONDS); // Increased timeout to 60 seconds
					System.out.println("Thread " + Thread.currentThread().getName() + " passed the barrier.");
					Thread.sleep(1000); // Sleep for 1 second after barrier
				} catch (InterruptedException e) {
					System.err.println("Thread " + Thread.currentThread().getName()
							+ " was interrupted while waiting at the barrier.");
					Thread.currentThread().interrupt(); // Restore interrupted status
				} catch (BrokenBarrierException e) {
					System.err.println("BrokenBarrierException: Barrier was broken unexpectedly.");
				} catch (TimeoutException e) {
					System.err.println("Thread " + Thread.currentThread().getName() + " timed out at barrier.");
					e.printStackTrace();
				}
			}));

			// Wait for the batch to complete before continuing
			if (requestNumber > 0 && requestNumber % CONCURRENCY_LEVEL == 0) {
				try {
					System.out.println("Waiting for batch to complete...");
					barrier.await(130, TimeUnit.SECONDS); // Increased timeout to 60 seconds
				} catch (TimeoutException e) {
					System.err.println("TimeoutException: Waiting for barrier timed out.");
				} catch (InterruptedException e) {
					System.err.println("InterruptedException: Thread interrupted while waiting at barrier.");
					Thread.currentThread().interrupt();
				}
			}
		}

		// Wait for all futures to complete
		for (Future<?> future : futures) {
			try {
				future.get();
			} catch (ExecutionException e) {
				System.err.println("ExecutionException while waiting for future: " + e.getMessage());
			} catch (InterruptedException e) {
				Thread.currentThread().interrupt();
				System.err.println("Thread interrupted while waiting for future.");
			}
		}

		// Shut down the executor service
		executor.shutdown();
		System.out.println("Executor shutdown initiated.");
		try {
			if (!executor.awaitTermination(60, TimeUnit.SECONDS)) {
				executor.shutdownNow(); // Forcefully shut down if tasks aren't finished
				System.err.println("Executor did not terminate in the specified time.");
			}
		} catch (InterruptedException e) {
			executor.shutdownNow();
			Thread.currentThread().interrupt();
		}

		// Final summary - force a delay to ensure everything has completed
		try {
			Thread.sleep(3000); // Add 3-second delay to ensure tasks finish
		} catch (InterruptedException e) {
			e.printStackTrace();
		}

		System.out.println("Attempting to print final summary.");
		// Print final summary
		long totalEndTime = System.currentTimeMillis();
		long totalDuration = totalEndTime - startTime;
		System.out.println("All requests completed in: " + (totalDuration / 1000) + " seconds and "
				+ (totalDuration % 1000) + " milliseconds");
		System.out.println("Successful requests: " + successCount.get());
		System.out.println("Failed requests: " + failureCount.get());

	}

	@Test
	public void executeDataDrivenLoadTest() throws IOException {
		String CSV_FILE_PATH = "C:\\Users\\akilan-18633\\Desktop\\WorkSpace\\TESTAUTOMATION\\src\\test\\java\\PerformanceTestAutomation\\change_selling.csv"; // Path
		// file
		int numRequestsPerConfig = 2; // Number of requests per configuration

		HttpClient client = HttpClient.newHttpClient();
		List<CompletableFuture<Void>> futures = new ArrayList<>();

		long totalStartTime = System.currentTimeMillis();

		// Read CSV and generate JSON payloads
		List<Map<String, String>> dataMapList = readCsvFile(CSV_FILE_PATH);
		System.out.println("The List is :" + dataMapList);
		CountDownLatch latch = new CountDownLatch(100 * dataMapList.size()); // Initialize the latch

		if (dataMapList.isEmpty()) {
			System.err.println("No data available for testing.");
			return;
		}

		// System.out.println("Data read from CSV: " + dataMapList);

		String API_URL = "http://10.63.39.201:8181/RayMedi_HQ/rest/trans/priceupdate/get/cs-items"; // Specify your URL
																									// here

		// Send multiple requests per configuration
		for (int i = 1; i <= numRequestsPerConfig; i++) {
			for (Map<String, String> dataMap : dataMapList) {
				System.out.println("The map data is :" + dataMap);
				int requestNumber = i; // Make a final variable for async logging
				String jsonPayload = generateJsonPayload(dataMap);

				if (jsonPayload == null) {
					System.err.println("Error generating JSON payload for request " + requestNumber);
					continue;
				}

				CompletableFuture<Void> future = CompletableFuture.runAsync(() -> {
					long requestStartTime = System.currentTimeMillis();

					// Create POST request
					HttpRequest request = HttpRequest.newBuilder().uri(URI.create(API_URL))
							.header("Content-Type", "application/json").header("Cookie", getAuthCookie())
							.POST(HttpRequest.BodyPublishers.ofString(jsonPayload)).build();

					// Send async request and handle response
					client.sendAsync(request, HttpResponse.BodyHandlers.ofString()).thenAccept(response -> {
						long requestEndTime = System.currentTimeMillis();
						long duration = requestEndTime - requestStartTime;
						String responseBody = response.body(); // Get the response body
						System.out.println("Request " + requestNumber + " - Response code: " + response.statusCode()
								+ ", Time taken: " + duration + " ms, Response: " + responseBody);
						latch.countDown();
					}).exceptionally(ex -> {
						System.err.println("Request " + requestNumber + " failed: " + ex.getMessage());
						latch.countDown();
						return null;
					});
				});
				futures.add(future);
			}
		}

		// Wait for all requests to complete
		CompletableFuture<Void> allOf = CompletableFuture.allOf(futures.toArray(new CompletableFuture[0]));
		allOf.join(); // Join to wait for completion of all requests

		try {
			latch.await(); // Ensure latch reaches zero
		} catch (InterruptedException e) {
			Thread.currentThread().interrupt();
		}

		long totalEndTime = System.currentTimeMillis();
		long totalDuration = totalEndTime - totalStartTime;
		System.out.println("All requests completed in: " + (totalDuration / 1000) + " seconds and "
				+ (totalDuration % 1000) + " milliseconds");
	}

	// Method to read CSV and store ITEMCODE and SP as key-value pairs
	public static List<Map<String, String>> readCsvFile(String filePath) {
		List<Map<String, String>> dataMapList = new ArrayList<>();
		try (BufferedReader br = new BufferedReader(new FileReader(filePath))) {
			String line;
			br.readLine(); // Skip header line
			while ((line = br.readLine()) != null) {
				String[] values = line.split(","); // assuming comma-separated values
				if (values.length >= 2) {
					Map<String, String> dataMap = new HashMap<>();
					dataMap.put("bulkCode", values[0].trim());
					dataMap.put("bulkSp", values[1].trim());
					dataMapList.add(dataMap);
				}
			}
		} catch (IOException e) {
			System.err.println("Error reading CSV file: " + e.getMessage());
		}
		return dataMapList;
	}

	// Method to generate JSON payload with the CSV data
	public static String generateJsonPayload(Map<String, String> dataMap) {
		ObjectMapper mapper = new ObjectMapper();
		ObjectNode payload = mapper.createObjectNode();

		payload.put("productType", "1");
		payload.put("type", "B");
		payload.put("base", "0");
		payload.put("groupCode", "");
		payload.put("bulkType", "E");
		payload.put("bulkCode", dataMap.get("bulkCode"));
		payload.put("bulkSp", dataMap.get("bulkSp"));
		payload.put("spBasedOn", "0");
		payload.put("applyFor", "0");
		payload.put("refOutlet", "");
		payload.put("refArea", "");
		payload.put("catCode", "");
		payload.put("catValueCode", "");
		payload.put("itemCode", "");
		payload.put("isChildItems", "false");
		payload.put("hstock", "false");
		payload.put("catName", "");

		try {
			return mapper.writerWithDefaultPrettyPrinter().writeValueAsString(payload);
		} catch (IOException e) {
			System.err.println("Error generating JSON payload: " + e.getMessage());
			return null;
		}
	}

	@Test
	public void fileUploadPostRequest12() throws IOException {
		// using the POST request

		OkHttpClient client = new OkHttpClient();

		// Replace with your file path and target URL
		String filePath = "C:\\Users\\akilan-18633\\Desktop\\WorkSpace\\TestAutomationFramework\\data\\Price_Outlet_Batch_Wise_Export_27112024_010309.csv";
		String url = "http://10.63.39.201:8181/RayMedi_HQ/rest/trans/priceupdate/import/outlet-batchwise";

		File file = new File(filePath);

		byte[] bytesArray = FileUtils.readFileToByteArray(file);
		MediaType type = MediaType.parse("multipart/form-data; boundary=----WebKitFormBoundaryDc0Iy98KE33zbKd8");
		RequestBody body = RequestBody.create(bytesArray, type);
		// Create multipart request body using MultipartBody.Builder
		RequestBody requestBody = new MultipartBody.Builder().setType(MultipartBody.FORM)
				.addFormDataPart("file", file.getName(), body).build();

		// Create POST request with the constructed body
		Request request = new Request.Builder().url(url).post(requestBody).addHeader("Cookie", getAuthCookie()).build();

		// Execute the request
		try (Response response = client.newCall(request).execute()) {
			if (!response.isSuccessful()) {
				throw new IOException("Unexpected code " + response);
			}

			// Print response body
			System.out.println("Response body: " + response.body().string());
		} catch (IOException e) {
			e.printStackTrace();
		}
	}

	@Test
	public void offerImportBasedOnProductCode() throws IOException {

		String apiUrl = "http://10.63.39.201:8181/RayMedi_HQ/rest/trans/priceupdate/import/outlet-batchwise";
		String filePath = "C:\\Users\\akilan-18633\\Desktop\\WorkSpace\\TestAutomationFramework\\data\\Price_Outlet_Batch_Wise_Export_27112024_010309.csv";

		File uploadFile = new File(filePath);

		OkHttpClient client = new OkHttpClient();

		RequestBody fileRequestBody = RequestBody.create(uploadFile, MediaType.parse("application/json"));
		// Create MultipartBody for the POST request
		RequestBody requestBody = new MultipartBody.Builder().setType(MultipartBody.FORM)
				.addFormDataPart("file", uploadFile.getName(), fileRequestBody).build();

		// Create POST request
		Request request = new Request.Builder().url(apiUrl).post(requestBody).addHeader("Cookie", getAuthCookie())
				.addHeader("Accept", "application/json, text/plain, */*").addHeader("Accept-Encoding", "gzip, deflate")
				.addHeader("Content-Type", "multipart/form-data").build();

		// Execute the request
		try (Response response = client.newCall(request).execute()) {
			if (!response.isSuccessful()) {
				throw new IOException("Unexpected HTTP code " + response);
			}

			// Print response body
			System.out.println("Response status: " + response.code());
			System.out.println("Response body: " + response.body().string());
		}
	}

	@Test
	public void parallelStreamTaskExecutorLoad() throws IOException {
		// Define API URL, request configuration, and file path
		String API_URL = "http://10.63.39.201:8181/RayMedi_HQ/rest/trans/priceupdate/import/outlet-batchwise"; // Replace
																												// with
																												// your
																												// API
																												// endpoint
		int numRequestsPerConfig = 5; // Total number of requests
		int CONCURRENCY_LEVEL = 5; // Number of concurrent requests
		String CSV_FILE_PATH = "C:\\Users\\akilan-18633\\Desktop\\WorkSpace\\TestAutomationFramework\\data\\Price_Outlet_Batch_Wise_Export_27112024_010309.csv";

		// Ensure the concurrency level is within a safe range
		CONCURRENCY_LEVEL = Math.min(CONCURRENCY_LEVEL, Runtime.getRuntime().availableProcessors());

		// OkHttpClient to handle the multipart requests
		OkHttpClient client = new OkHttpClient();

		// Counters for successful and failed requests
		AtomicInteger successCount = new AtomicInteger(0);
		AtomicInteger failureCount = new AtomicInteger(0);

		// Path to the CSV file
		File uploadFile = new File(CSV_FILE_PATH);

		System.out.println("File to be sent: " + uploadFile.getAbsolutePath());

		// ForkJoinPool for managing parallel execution
		ForkJoinPool forkJoinPool = new ForkJoinPool(CONCURRENCY_LEVEL);

		// Create tasks for parallel execution
		List<Callable<Void>> tasks = new ArrayList<>();
		for (int i = 1; i <= numRequestsPerConfig; i++) {
			final int requestNumber = i;
			tasks.add(() -> {
				// Prepare the multipart request for file upload
				RequestBody fileRequestBody = RequestBody.create(uploadFile, MediaType.parse("text/csv"));
				RequestBody requestBody = new MultipartBody.Builder().setType(MultipartBody.FORM)
						.addFormDataPart("file", uploadFile.getName(), fileRequestBody).build();

				Request request = new Request.Builder().url(API_URL).post(requestBody)
						.addHeader("Cookie", getAuthCookie()) // Add your authentication cookie
						.addHeader("Accept", "application/json, text/plain, */*")
						.addHeader("Accept-Encoding", "gzip, deflate").addHeader("Content-Type", "multipart/form-data")
						.build();

				long requestStartTime = System.currentTimeMillis();
				try (Response response = client.newCall(request).execute()) {
					long requestEndTime = System.currentTimeMillis();
					if (response.isSuccessful()) {
						successCount.incrementAndGet();
						String responseBody = response.body().string(); // Capture the response body
						System.out.println("Request " + requestNumber + " succeeded in "
								+ (requestEndTime - requestStartTime) + " ms");
						System.out.println("Response Body: " + responseBody); // Print the response body
					} else {
						failureCount.incrementAndGet();
						System.err.println("Request " + requestNumber + " failed with status code: " + response.code()
								+ ". Response: " + response.body().string());
					}
				} catch (IOException e) {
					failureCount.incrementAndGet();
					System.err.println("Request " + requestNumber + " failed due to exception: " + e.getMessage());
				}
				return null;
			});
		}

		// Start timer for performance measurement
		long startTime = System.currentTimeMillis();

		// Execute tasks in parallel using ForkJoinPool
		try {
			forkJoinPool.submit(() -> tasks.parallelStream().forEach(task -> {
				try {
					task.call();
				} catch (Exception e) {
					System.err.println("Task execution failed: " + e.getMessage());
				}
			})).join();
		} finally {
			forkJoinPool.shutdown();
		}

		// Print results and summary
		long totalEndTime = System.currentTimeMillis();
		long totalDuration = totalEndTime - startTime;

		System.out.println("\n=========================");
		System.out.println("Test Execution Completed");
		System.out.println("=========================");
		System.out.println(
				"Total Time: " + (totalDuration / 1000) + " seconds and " + (totalDuration % 1000) + " milliseconds");
		System.out.println("Total Success: " + successCount.get());
		System.out.println("Total Failures: " + failureCount.get());
	}

	@Test
	public void testPostRequestPerformanceUnderLoad() {
		int numberOfThreads = 5; // Number of concurrent threads
		int requestsPerThread = 10; // Requests each thread will handle
		ExecutorService executor = Executors.newFixedThreadPool(numberOfThreads);
		long startTime = System.currentTimeMillis();
		long startMemory = Runtime.getRuntime().totalMemory() - Runtime.getRuntime().freeMemory();

		// Submitting tasks to the executor service
		for (int i = 1; i <= requestsPerThread; i++) {
			final int requestNo = i;
			executor.submit(() -> {

				try {
					// Construct the JSON request payload using JSONObject
					JSONObject requestPayload = new JSONObject();
					requestPayload.put("productType", "1");
					requestPayload.put("type", "S");
					requestPayload.put("base", "0");
					requestPayload.put("groupCode", "");
					requestPayload.put("bulkType", "");
					requestPayload.put("bulkCode", "");
					requestPayload.put("bulkSp", "");
					requestPayload.put("spBasedOn", "1");
					requestPayload.put("applyFor", "1");
					requestPayload.put("refOutlet", "101");
					requestPayload.put("refArea", "");
					requestPayload.put("catCode", "");
					requestPayload.put("catValueCode", "");
					requestPayload.put("itemCode", "991803");
					requestPayload.put("isChildItems", "false");
					requestPayload.put("hstock", "false");
					requestPayload.put("catName", "");

					// Define the API URL
					String API_URL = "http://10.63.39.201:8181/RayMedi_HQ/rest/trans/priceupdate/get/cs-items";
					URL url = new URL(API_URL);
					HttpURLConnection connection = (HttpURLConnection) url.openConnection();
					connection.setRequestMethod("POST");
					connection.setRequestProperty("Content-Type", "application/json");
					connection.setDoOutput(true);

					// Add authentication cookie if needed
					connection.addRequestProperty("Cookie", getAuthCookie());

					// Write the JSON payload to the output stream
					try (OutputStream os = connection.getOutputStream()) {
						os.write(requestPayload.toString().getBytes());
						os.flush();
					}

					// Get the response code
					int responseCode = connection.getResponseCode();
					String responseBody = "";
					try (BufferedReader in = new BufferedReader(new InputStreamReader(connection.getInputStream()))) {
						String inputLine;
						StringBuilder response = new StringBuilder();
						while ((inputLine = in.readLine()) != null) {
							response.append(inputLine);
						}
						responseBody = response.toString();
					}

					// Synchronized output for ordered logging
					synchronized (System.out) {
						System.out.println("Sending Request #" + requestNo);
						System.out.println("Response Code for Request #" + requestNo + ": " + responseCode);
						System.out.println("Response Body for Request #" + requestNo + ": " + responseBody);
						if (responseCode == HttpURLConnection.HTTP_OK
								|| responseCode == HttpURLConnection.HTTP_CREATED) {
							System.out.println(
									"POST request # " + requestNo + " passed with response code: " + responseCode);
						} else {
							System.out.println(
									"POST request # " + requestNo + " failed with response code: " + responseCode);
						}
					}
				} catch (IOException e) {
					e.printStackTrace();
				}
			});
		}

		// Shutting down the executor service
		executor.shutdown();
		try {
			boolean finished = executor.awaitTermination(1, TimeUnit.HOURS);
			assertTrue(finished, "Test did not finish in time"); // Ensure all tasks complete
		} catch (InterruptedException e) {
			Thread.currentThread().interrupt();
			e.printStackTrace();
		}

		long endTime = System.currentTimeMillis();
		long endMemory = Runtime.getRuntime().totalMemory() - Runtime.getRuntime().freeMemory();

		long totalTime = endTime - startTime;
		long memoryUsed = (endMemory - startMemory) / 1024;

		System.out.println("Total execution time: " + totalTime + " ms");
		System.out.println("Memory used: " + memoryUsed + " KB");

		// Add assertions for acceptable limits
		assertTrue(totalTime < 15000, "Performance test took too long"); // Adjust limit as needed
		assertTrue(memoryUsed < 50000, "Memory usage exceeded acceptable limit"); // Adjust limit as needed (e.g., 20
																					// MB)

	}

	@Test
	public void asyncSupplyReqLoadTest1() throws java.util.concurrent.ExecutionException, InterruptedException {

		final String API_URL = "http://10.63.39.201:8181/RayMedi_HQ/rest/trans/priceupdate/get/cs-items"; // Replace
																											// with your
																											// API
																											// endpoint
		final int NUM_REQUESTS_PER_CONFIG = 3; // Total number of requests

		HttpClient client = HttpClient.newBuilder().connectTimeout(Duration.ofSeconds(10)).build();

		long startTime = System.currentTimeMillis();

		// Create a list to hold CompletableFuture instances and task details
		List<CompletableFuture<String>> futures = new ArrayList<>();

		// Schedule requests asynchronously
		IntStream.rangeClosed(1, NUM_REQUESTS_PER_CONFIG).forEach(requestNumber -> {
			CompletableFuture<String> future = CompletableFuture.supplyAsync(() -> {
				long requestStartTime = System.currentTimeMillis();
				System.out.println("Request " + requestNumber + " Start - Time: " + requestStartTime);

				// Construct the request payload
				JSONObject requestPayload = new JSONObject();
				requestPayload.put("productType", "1");
				requestPayload.put("type", "S");
				requestPayload.put("base", "0");
				requestPayload.put("groupCode", "");
				requestPayload.put("bulkType", "");
				requestPayload.put("bulkCode", "");
				requestPayload.put("bulkSp", "");
				requestPayload.put("spBasedOn", "1");
				requestPayload.put("applyFor", "2");
				requestPayload.put("refOutlet", "");
				requestPayload.put("refArea", "13");
				requestPayload.put("catCode", "");
				requestPayload.put("catValueCode", "");
				requestPayload.put("itemCode", "991803");
				requestPayload.put("isChildItems", "false");
				requestPayload.put("hstock", "false");
				requestPayload.put("catName", "");

				// Print the request payload
				System.out.println("Generated JSON Request for Request " + requestNumber + ":");
				System.out.println(requestPayload.toString(4));

				// Convert the constructed JSON object to a string
				String requestBody = requestPayload.toString(4); // Pretty print

				HttpRequest request = HttpRequest.newBuilder().uri(URI.create(API_URL))
						.header("Content-Type", "application/json").header("Cookie", getAuthCookie()) // Replace with
																										// actual cookie
																										// or
																										// authentication
																										// logic
						.timeout(Duration.ofSeconds(10)).POST(HttpRequest.BodyPublishers.ofString(requestBody)).build();

				String taskDetails = "";
				try {
					HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());
					long requestEndTime = System.currentTimeMillis();
					System.out.println("Request " + requestNumber + " End - Time: " + requestEndTime);
					System.out.println(
							"Request " + requestNumber + " Duration: " + (requestEndTime - requestStartTime) + " ms");

					// Log the results
					if (response.statusCode() == 200) {
						taskDetails = "Request " + requestNumber + " Success - Response Body: " + response.body();
					} else {
						taskDetails = "Request " + requestNumber + " Failed - Status: " + response.statusCode()
								+ " - Response Body: " + response.body();
					}
				} catch (IOException | InterruptedException e) {
					long requestEndTime = System.currentTimeMillis();
					taskDetails = "Request " + requestNumber + " failed: " + e.getMessage();
					System.out.println(
							"Request " + requestNumber + " Duration: " + (requestEndTime - requestStartTime) + " ms");
				}
				return taskDetails;
			});
			futures.add(future);
		});

		// Wait for all requests to complete and gather results
		CompletableFuture<Void> allOf = CompletableFuture.allOf(futures.toArray(new CompletableFuture[0]));
		allOf.get(); // Waits for all futures to complete

		// After all requests complete, print the task details
		futures.forEach(future -> {
			try {
				String taskDetail = future.get(); // Get the result of each request
				System.out.println(taskDetail); // Print the task details (success/failure information)
			} catch (InterruptedException | ExecutionException e) {
				e.printStackTrace();
			}
		});

		long totalEndTime = System.currentTimeMillis();
		long totalDuration = totalEndTime - startTime;
		System.out.println("All requests completed in: " + (totalDuration / 1000) + " seconds and "
				+ (totalDuration % 1000) + " milliseconds");

	}

	private void monitorForDeadlock() {
		while (true) {
			synchronized (lock) {
				if (deadlockDetected) {
					System.out.println("Deadlock already detected. Stopping monitoring.");
					break;
				}
				if (detectDeadlock()) {
					System.out.println("Deadlock detected during execution!");
					deadlockDetected = true; // Set the flag to true
					shutdownExecutorService();
					break;
				}
			}
			try {
				Thread.sleep(1000); // Check every second
			} catch (InterruptedException e) {
				System.out.println("Deadlock monitoring interrupted.");
				break;
			}
		}
	}

	private boolean detectDeadlock() {
		synchronized (lock) {
			ThreadMXBean threadMXBean = ManagementFactory.getThreadMXBean();

			// Check for deadlocked threads
			long[] deadlockedThreadIds = threadMXBean.findDeadlockedThreads();

			if (deadlockedThreadIds != null) {
				System.out.println("Deadlock detected! The following threads are deadlocked:");
				ThreadInfo[] threadInfos = threadMXBean.getThreadInfo(deadlockedThreadIds);
				for (ThreadInfo threadInfo : threadInfos) {
					System.out
							.println("Thread ID: " + threadInfo.getThreadId() + " Name: " + threadInfo.getThreadName());
					System.out.println("State: " + threadInfo.getThreadState());
					System.out.println("Blocked by: " + threadInfo.getLockName());
					System.out.println(
							"Locked: " + threadInfo.getLockOwnerName() + " (ID: " + threadInfo.getLockOwnerId() + ")");
					System.out.println();
				}
				return true; // Deadlock detected
			}
			return false; // No deadlock detected
		}
	}

	private void shutdownExecutorService() {
		synchronized (lock) {
			if (executor != null && !executor.isShutdown()) {
				System.err.println("Shutting down the executor service.");

				executor.shutdown();
				try {
					if (!executor.awaitTermination(60, TimeUnit.SECONDS)) {
						executor.shutdownNow();
						if (!executor.awaitTermination(60, TimeUnit.SECONDS)) {
							System.err.println("Executor service did not terminate.");
						}
					}
				} catch (InterruptedException ie) {
					executor.shutdownNow();
					Thread.currentThread().interrupt(); // Preserve interrupt status
				}

			}
		}
	}

	@Test
	public void loadTestUsingGeneratedPayload() throws InterruptedException, ExecutionException {
		String payload = generatePayload();
		executor = Executors.newFixedThreadPool(50);
		List<Future<Long>> futures = new ArrayList<>();
		Thread deadlockMonitor = new Thread(this::monitorForDeadlock);
		deadlockMonitor.start();

		synchronized (lock) {
			if (deadlockDetected) {
				System.out.println("Deadlock condition detected before task submission!");
				shutdownExecutorService();
				return;
			}
		}

		for (int i = 1; i <= 2; i++) {
			synchronized (lock) {
				if (deadlockDetected) {
					System.err.println("Deadlock detected! No further tasks will be submitted.");
					break;
				}
			}
			Callable<Long> task = new ApiRequestTaskTestImplemnet(payload);
			futures.add(executor.submit(task));
		}

		synchronized (lock) {
			if (deadlockDetected) {
				System.out.println("Deadlock condition detected after task submission!");
				shutdownExecutorService();
				return;
			}
		}

		List<Long> responseTimes = new ArrayList<>();
		for (int i = 0; i < futures.size(); i++) {
			synchronized (lock) {
				if (deadlockDetected) {
					System.err.println("Deadlock detected! Exiting early from task execution.");
					break;
				}
			}
			Long responseTime = futures.get(i).get();
			responseTimes.add(responseTime);
			System.out.println("Request #" + (i + 1) + " completed in " + responseTime + " ms");
		}

		long totalDuration = responseTimes.stream().mapToLong(Long::longValue).sum();
		double averageTime = responseTimes.stream().mapToLong(Long::longValue).average().orElse(0.0);

		System.out.println("\nTotal time for " + futures.size() + " requests: " + totalDuration + " ms");
		System.out.println("Average response time per request: " + averageTime + " ms");

		shutdownExecutorService();
		deadlockMonitor.interrupt();
	}

	private String generatePayload() {
		ObjectMapper mapper = new ObjectMapper();
		ObjectNode payload = mapper.createObjectNode();

		// Add static fields
		payload.put("buttonCaption", "Save and Send");
		payload.put("targetOutletId", 101);
		payload.put("shipToOutletId", 101);
		payload.put("locationId", "1");
		payload.put("expiryDate", "2572-05-31");
		payload.put("poDate", "27/10/2024");
		payload.put("deliveryDate", "2298-08-12");
		payload.put("supplierId", "1N60000011");
		payload.put("poRemarks", "Testing-123");
		payload.put("poType", "All");
		payload.put("categoryId", 0);
		payload.put("freightCharge", 0);
		payload.put("cashDiscPerc", 0);
		payload.put("cashDiscAmount", 0);
		payload.put("cessAmount", 0);
		payload.put("cessPerc", 0);
		payload.put("edCessAmount", 0);
		payload.put("edCessPerc", 0);
		payload.put("addiEdCessAmount", 0);
		payload.put("addiEdCessPerc", 0);
		payload.put("exciseDutyAmount", 0);
		payload.put("exciseDutyPerc", 0);
		payload.put("packAmount", 0);
		payload.put("extraCessAmount", 0);
		payload.put("poNo", "");
		payload.put("poAmount", 2341.2749);

		ArrayNode itemDetailsArray = payload.withArray("itemDetails");

		// Add dummy itemDetails for testing
		for (int i = 0; i < 10; i++) { // Adjust item count as needed
			ObjectNode itemDetails = mapper.createObjectNode();
			itemDetails.put("cp_id", 0);
			itemDetails.put("itemCode", 1000 + i);
			itemDetails.put("costPrice", 100.50 + i);
			itemDetails.put("uomQty", 5 + i);
			itemDetails.put("uomType", "Unit");
			itemDetails.put("convFactor", 1);
			itemDetails.put("purchaseDiscPerc", 10.0);
			itemDetails.put("purchaseDiscAmount", 10.50);
			itemDetails.put("sellingPrice", 120.75 + i);
			itemDetails.put("mrp", 130.00 + i);
			itemDetails.put("freeQty", 0);
			itemDetails.put("tax", 12);
			itemDetails.put("taxAmount", 10.00 + i);
			itemDetails.put("amount", 500.00 + i);
			itemDetailsArray.add(itemDetails);
		}

		try {
			return mapper.writerWithDefaultPrettyPrinter().writeValueAsString(payload);
		} catch (JsonProcessingException e) {
			throw new RuntimeException("Error generating payload", e);
		}
	}

	class ApiRequestTaskTestImplemnet implements Callable<Long> {
		private final String requestPayload;

		public ApiRequestTaskTestImplemnet(String requestPayload) {
			this.requestPayload = requestPayload;

		}

		@Override
		public Long call() {
			long startTime = System.currentTimeMillis();

			try {
				String API_URL = "http://10.63.39.201:8181/RayMedi_HQ/rest/purchase/raisePO";
				URL url = new URL(API_URL);
				HttpURLConnection connection = (HttpURLConnection) url.openConnection();

				connection.addRequestProperty("Cookie", getAuthCookie());

				connection.setRequestProperty("Content-Type", "application/json");
				connection.setRequestMethod("POST");
				connection.setDoOutput(true);

				try (OutputStream os = connection.getOutputStream()) {
					byte[] input = requestPayload.getBytes("utf-8");
					os.write(input, 0, input.length);
				}

				int responseCode = connection.getResponseCode();
				if (responseCode == HttpURLConnection.HTTP_OK) {
					System.out.println("Success: " + responseCode);
					try (BufferedReader in = new BufferedReader(new InputStreamReader(connection.getInputStream()))) {
						String inputLine;
						StringBuilder content = new StringBuilder();
						while ((inputLine = in.readLine()) != null) {
							content.append(inputLine);
						}
						// Do something with the response content if needed
						System.out.println("Response: " + content.toString());
					}
				} else {
					System.out.println("Error: " + responseCode);
				}
			} catch (Exception e) {
				e.printStackTrace();
			}

			// Return the time taken for the request
			return System.currentTimeMillis() - startTime;
		}
	}
}
