package PerformanceTestAutomation;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.time.Duration;
import java.util.*;
import java.util.concurrent.*;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.stream.Collectors;

public class BulkApiPerformanceTestAdvanced {

	private static final String API_URL = "http://10.63.39.133:8181/RayMedi_HQ/rest/purchaseEntry/newItems";
	private static final int CONCURRENT_REQUESTS = 1;
	private static final int TOTAL_REQUESTS = 1;

	// Metrics containers
	private static final AtomicInteger successfulRequests = new AtomicInteger(0);
	private static final AtomicInteger failedRequests = new AtomicInteger(0);
	private static final ConcurrentMap<Integer, AtomicInteger> statusCodeCounts = new ConcurrentHashMap<>();
	private static final List<Long> responseTimes = Collections.synchronizedList(new ArrayList<>());
	private static final List<String> failedMessages = Collections.synchronizedList(new ArrayList<>());
	private static final List<String> successMessages = Collections.synchronizedList(new ArrayList<>());

	public static void main(String[] args) throws InterruptedException {
		HttpClient client = HttpClient.newBuilder().connectTimeout(Duration.ofSeconds(10)).build();
		ExecutorService executor = Executors.newFixedThreadPool(CONCURRENT_REQUESTS);
		CountDownLatch latch = new CountDownLatch(TOTAL_REQUESTS); // for waiting all tasks

		long start = System.currentTimeMillis();

		List<CompletableFuture<Void>> futures = new ArrayList<>();
		for (int i = 1; i <= TOTAL_REQUESTS; i++) {
			final int requestNo = i; // request number

			CompletableFuture<Void> future = CompletableFuture.supplyAsync(() -> {
				long reqStart = System.currentTimeMillis();
				String payload = generateBulkPayload();
				try {
					HttpRequest request = HttpRequest.newBuilder().uri(URI.create(API_URL))
							.header("Content-Type", "application/json")
							.header("Cookie",  "JSESSIONID=0E9822EAE2988C0E8488408884937E8D.jvm1;")
							.POST(HttpRequest.BodyPublishers.ofString(payload)).build();

					HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());
					long reqEnd = System.currentTimeMillis();

					int status = response.statusCode();
					long timeTaken = reqEnd - reqStart;
					responseTimes.add(timeTaken);

					statusCodeCounts.computeIfAbsent(status, k -> new AtomicInteger(0)).incrementAndGet();

					if (status == 200 || status == 201) {
						successfulRequests.incrementAndGet();
						successMessages.add("Request#" + requestNo + " | Status: " + status + " | Body: " + payload
								+ " | Response: " + response.body());
					} else {
						failedRequests.incrementAndGet();
						failedMessages.add("Request#" + requestNo + " | Status: " + status + " | Body: " + payload
								+ " | Response: " + response.body());
					}
				} catch (Exception e) {
					failedRequests.incrementAndGet();
					long reqEnd = System.currentTimeMillis();
					responseTimes.add(reqEnd - reqStart);
					failedMessages.add("Request#" + requestNo + " | Status: EXCEPTION" + " | Body: " + payload
							+ " | Error: " + e.getMessage());
				} finally {
					latch.countDown(); // ✅ ensure latch decreases no matter success/fail
				}
				return null;
			}, executor);
			futures.add(future);
		}

		// Wait for all async tasks to finish
		CompletableFuture.allOf(futures.toArray(new CompletableFuture[0])).join();
		if (!latch.await(60, TimeUnit.SECONDS)) {
			System.out.println("Timeout reached before all requests finished.");
		}

		executor.shutdown();
		if (!executor.awaitTermination(10, TimeUnit.SECONDS)) {
			executor.shutdownNow();
		}

		long end = System.currentTimeMillis();
		long totalTime = end - start;

		printAllResponses();

		printSummary(totalTime);
	}

	private static String generateBulkPayload() {

		return "{\r\n"
				+ "    \"itemSelection\": \"NewItems\",\r\n"
				+ "    \"poNo\": 0,\r\n"
				+ "    \"distCode\": \"7878N201\",\r\n"
				+ "    \"isDC\": \"\",\r\n"
				+ "    \"isCST\": \"\",\r\n"
				+ "    \"purType\": \"VAT\",\r\n"
				+ "    \"cstTax\": \"0\",\r\n"
				+ "    \"category\": \"0\",\r\n"
				+ "    \"outletId\": 7878,\r\n"
				+ "    \"itemType\": 0,\r\n"
				+ "    \"supplierGstRegistrationType\": 0,\r\n"
				+ "    \"supplierPoPricePolicy\": 2\r\n"
				+ "}";
	}

	private static void printSummary(long totalTime) {
		int totalProcessed = successfulRequests.get() + failedRequests.get();
		System.out.println("Total Requests: " + TOTAL_REQUESTS);
		System.out.println("Processed Requests: " + totalProcessed);
		System.out.println("Successful Requests (200/201): " + successfulRequests.get());
		System.out.println("Failed Requests: " + failedRequests.get());
		System.out.println("Total Test Duration (ms): " + totalTime);
		System.out.println("Average Request Time (ms): " + average(responseTimes));
		System.out.println("P95 Request Time (ms): " + percentile(responseTimes, 95));
		System.out.println("Requests per second: " + (totalProcessed / (totalTime / 1000.0)));
		System.out.println("HTTP Status Distribution: " + statusCodeCounts.entrySet().stream()
				.map(e -> e.getKey() + "=" + e.getValue().get()).collect(Collectors.joining(", ")));

	}

	private static void printAllResponses() {

		if (!successMessages.isEmpty()) {
			System.out.println("\nSample Success Messages:");
			successMessages.stream().forEach(msg -> System.out.println(msg));
		}

		if (!failedMessages.isEmpty()) {
			System.out.println("Sample Failure Messages:");
			failedMessages.stream().forEach(msg -> System.out.println("\t" + msg));
		}
	}

	private static double average(List<Long> times) {
		if (times.isEmpty())
			return 0;
		return times.stream().mapToLong(Long::longValue).average().orElse(0);
	}

	private static long percentile(List<Long> times, int percentile) {
		if (times.isEmpty())
			return 0;
		List<Long> sorted = new ArrayList<>(times);
		Collections.sort(sorted);
		int index = (int) Math.ceil((percentile / 100.0) * sorted.size()) - 1;
		return sorted.get(Math.max(0, Math.min(index, sorted.size() - 1)));
	}
}
