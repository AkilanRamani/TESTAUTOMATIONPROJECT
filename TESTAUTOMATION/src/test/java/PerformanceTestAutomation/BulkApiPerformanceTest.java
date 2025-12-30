package PerformanceTestAutomation;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.util.concurrent.*;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.ArrayList;
import java.util.List;

public class BulkApiPerformanceTest {

	private static final String API_URL = "https://reqres.in/api/register";
	private static final int CONCURRENT_REQUESTS = 5;
	private static final int TOTAL_REQUESTS = 50;
	private static final AtomicInteger successfulRequests = new AtomicInteger(0);
	private static final AtomicInteger failedRequests = new AtomicInteger(0);

	public static void main(String[] args) throws InterruptedException {
		HttpClient client = HttpClient.newHttpClient();
		ExecutorService executor = Executors.newFixedThreadPool(CONCURRENT_REQUESTS);
		List<Future<Long>> futures = new ArrayList<>();

		long start = System.currentTimeMillis();

		for (int i =1; i <=TOTAL_REQUESTS; i++) {
			Future<Long> future = executor.submit(() -> {
				try {
					HttpRequest request = HttpRequest.newBuilder().uri(URI.create(API_URL))
							.header("Content-Type", "application/json")
							.POST(HttpRequest.BodyPublishers.ofString(generateBulkPayload())).build();

					long reqStart = System.currentTimeMillis();
					HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());
					long reqEnd = System.currentTimeMillis();

					int status = response.statusCode();
					if (status == 200 || status == 201) {
						// Success: only 200 (OK) or 201 (Created)
						successfulRequests.incrementAndGet();
						System.out.println("Success: HTTP status " + status + ", Body: " + response.body());
					} else {
						// Any other status code is considered a failure
						failedRequests.incrementAndGet();
						System.out.println("Failure: HTTP status " + status + ", Body: " + response.body());
					}

					return reqEnd - reqStart;
				} catch (Exception e) {
					// Exception means failure
					failedRequests.incrementAndGet();
					System.err.println("Failure: Exception - " + e.getMessage());
					return 0L;
				}
			});
			futures.add(future);
		}

		executor.shutdown();
		try {
			if (!executor.awaitTermination(10, TimeUnit.SECONDS)) {
				executor.shutdownNow();
			}
		} catch (InterruptedException e) {

			executor.shutdownNow();

		}

		long end = System.currentTimeMillis();
		long totalTime = end - start;

		long totalRequestTime = 0;
		int completed = 0;
		for (Future<Long> f : futures) {
			try {
				long reqTime = f.get();
				if (reqTime > 0) {
					totalRequestTime =totalRequestTime+ reqTime;
					completed++;
				}
			} catch (Exception e) {
				// Ignore for computation
			}
		}

		System.out.println("Total Requests: " + TOTAL_REQUESTS);
		System.out.println("Completed Requests: " + completed);
		System.out.println("Successful Requests (200 or 201): " + successfulRequests.get());
		System.out.println("Failed Requests: " + failedRequests.get());
		System.out.println("Total Test Duration (ms): " + totalTime);
		System.out.println("Average Request Time (ms): " + (completed == 0 ? 0 : totalRequestTime / completed));
		System.out.println("Requests per second: " + (completed / (totalTime / 1000.0)));
	}
	

	private static String generateBulkPayload() {
		String a = "{\r\n" + "    \"email\": \"eve.holt@reqres.in\",\r\n" + "    \"password\": \"pistol\"\r\n" + "}";
		return a;
	}
}