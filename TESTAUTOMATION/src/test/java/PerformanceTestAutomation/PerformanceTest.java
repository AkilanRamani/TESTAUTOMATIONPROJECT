package PerformanceTestAutomation;

import java.io.DataOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;

import org.testng.annotations.Test;

public class PerformanceTest {
	
	 @Test
	    public void testApiPerformance() throws InterruptedException {
	        // Number of concurrent users to simulate
	        final int NUM_THREADS = 2;
	        
	        // Number of requests each user will make
	        final int REQUESTS_PER_USER = 5;
	        
	        // API endpoint to test
	        final String API_URL = "https://example.com/api/endpoint";
	        
	        // Atomic variable to count the total number of completed requests
	        final AtomicInteger totalCompletedRequests = new AtomicInteger(0);
	       // System.out.println(totalCompletedRequests);

	        // Create a thread pool with a fixed number of threads
	        ExecutorService executor = Executors.newFixedThreadPool(NUM_THREADS);

	        // CountDownLatch to synchronize the start and end of all threads
	        CountDownLatch startLatch = new CountDownLatch(1);
	        CountDownLatch endLatch = new CountDownLatch(NUM_THREADS);

	        long startTime = System.currentTimeMillis();

	        // Submit tasks to the thread pool
	        for (int i = 1; i <= NUM_THREADS; i++) {
	            final int userId = i; // Representing the thread/user
	            executor.submit(() -> {
	                try {
	                    startLatch.await(); // Wait for the start signal
	                    for (int j = 1; j <= REQUESTS_PER_USER; j++) {
	                        simulatePostRequest(userId, j, API_URL, totalCompletedRequests);
	                    }
	                } catch (InterruptedException e) {
	                    System.err.println("[THREAD FAILURE] User Thread " + userId + " failed with InterruptedException: " + e.getMessage());
	                    e.printStackTrace();
	                } catch (Exception e) {
	                    System.err.println("[THREAD FAILURE] User Thread " + userId + " encountered unexpected error: " + e.getMessage());
	                    e.printStackTrace();
	                } finally {
	                    endLatch.countDown(); // Signal task completion
	                }
	            });
	        }

	        // Start all threads at the same time
	        startLatch.countDown();

	        // Wait for all threads to finish
	        endLatch.await();

	        long endTime = System.currentTimeMillis();

	        // Shutdown the thread pool
	        executor.shutdown();

	        // Calculate and print performance metrics
	        long totalTime = endTime - startTime;
	        System.out.println("Total time taken: " + totalTime + " ms");
	        System.out.println("Total completed requests: " + totalCompletedRequests.get());
	        System.out.println("Throughput: " + (totalCompletedRequests.get() / (totalTime / 1000.0)) + " requests/second");
	    }

	 private void simulatePostRequest(int userId, int requestId, String apiUrl, AtomicInteger counter) {
		    HttpURLConnection connection = null;
		    try {
		        URL url = new URL(apiUrl);
		        connection = (HttpURLConnection) url.openConnection();

		        connection.setRequestMethod("POST");
		        connection.setRequestProperty("Content-Type", "application/json; utf-8");
		        connection.setRequestProperty("Accept", "application/json");
		        connection.setDoOutput(true);

		        String jsonInputString = String.format("{\"userId\": %d, \"requestId\": %d}", userId, requestId);

		        try (OutputStream os = connection.getOutputStream()) {
		            byte[] input = jsonInputString.getBytes("utf-8");
		            os.write(input, 0, input.length);
		        } catch (Exception e) {
		            System.err.println("[ERROR] Failed to write request body for User " + userId + " - Request " + requestId + ": " + e.getMessage());
		            e.printStackTrace();
		            return; // exit if writing to the output stream fails
		        }

		        int responseCode = connection.getResponseCode();
		        System.out.println("User " + userId + " completed request " + requestId + " with response code: " + responseCode);
		        counter.incrementAndGet(); // count successful request
		    } catch (Exception e) {
		        System.err.println("[ERROR] User " + userId + " - Request " + requestId + " failed: " + e.getMessage());
		        e.printStackTrace();
		    } finally {
		        if (connection != null) { // null!=null 
		            connection.disconnect();
		        }
		    }
		
	 }
	 
	 @Test
	    public void testApiPerformance1() throws InterruptedException {
	        final int NUM_THREADS = 2;
	        final int REQUESTS_PER_USER = 5;
	        final String API_URL = "https://example.com/api/endpoint";

	        // Counters
	        final AtomicInteger successCount = new AtomicInteger(0);
	        final AtomicInteger failureCount = new AtomicInteger(0);

	        ExecutorService executor = Executors.newFixedThreadPool(NUM_THREADS);
	        CountDownLatch startLatch = new CountDownLatch(1);
	        CountDownLatch endLatch = new CountDownLatch(NUM_THREADS);

	        long startTime = System.currentTimeMillis();

	        for (int i = 1; i <= NUM_THREADS; i++) {
	            final int userId = i;
	            executor.submit(() -> {
	                try {
	                    startLatch.await(); // Wait for the start signal
	                    for (int j = 1; j <= REQUESTS_PER_USER; j++) {
	                        simulatePostRequestTest(userId, j, API_URL, successCount, failureCount);
	                    }
	                } catch (InterruptedException e) {
	                    System.err.println("Thread for User " + userId + " was interrupted.");
	                    e.printStackTrace();
	                } finally {
	                    endLatch.countDown(); // Signal task completion
	                }
	            });
	        }

	        startLatch.countDown();
	        endLatch.await();
	        executor.shutdown();

	        long endTime = System.currentTimeMillis();
	        long totalTime = endTime - startTime;

	        // Results
	        System.out.println("\n=== TEST SUMMARY ===");
	        System.out.println("Total time taken: " + totalTime + " ms");
	        System.out.println("Total successful requests: " + successCount.get());
	        System.out.println("Total failed requests: " + failureCount.get());
	        System.out.println("Throughput: " + (successCount.get() / (totalTime / 1000.0)) + " requests/second");
	    }

	    private void simulatePostRequestTest(int userId, int requestId, String apiUrl, AtomicInteger successCount, AtomicInteger failureCount) {
	        HttpURLConnection connection = null;
	        try {
	            URL url = new URL(apiUrl);
	            connection = (HttpURLConnection) url.openConnection();

	            connection.setRequestMethod("POST");
	            connection.setRequestProperty("Content-Type", "application/json; utf-8");
	            connection.setRequestProperty("Accept", "application/json");
	            connection.setDoOutput(true);

	            String jsonInputString = String.format("{\"userId\": %d, \"requestId\": %d}", userId, requestId);

	            try (OutputStream os = connection.getOutputStream()) {
	                byte[] input = jsonInputString.getBytes("utf-8");
	                os.write(input, 0, input.length);
	            } catch (Exception e) {
	                System.err.println("User " + userId + " - Request " + requestId + " failed while writing output: " + e.getMessage());
	                failureCount.incrementAndGet();
	                return;
	            }

	            int responseCode = connection.getResponseCode();
	            System.out.println("User " + userId + " completed request " + requestId + " with response code: " + responseCode);

	            successCount.incrementAndGet(); // count successful request

	        } catch (Exception e) {
	            System.err.println("[ERROR] User " + userId + " - Request " + requestId + " failed: " + e.getMessage());
	            failureCount.incrementAndGet();
	        } finally {
	            if (connection != null) {
	                connection.disconnect();
	            }
	        }
	    }
	    
	    @Test
	    public void testApiPerformance12() throws InterruptedException {
	        final int NUM_THREADS = 2;
	        final int REQUESTS_PER_USER = 5;
	        final String API_URL = "https://example.com/api/endpoint";

	        final AtomicInteger totalCompletedRequests = new AtomicInteger(0);
	        final AtomicInteger failureCount = new AtomicInteger(0);
	        final AtomicInteger failedThreads = new AtomicInteger(0);      // Thread-level failures


	        ExecutorService executor = Executors.newFixedThreadPool(NUM_THREADS);
	        CountDownLatch startLatch = new CountDownLatch(1);
	        CountDownLatch endLatch = new CountDownLatch(NUM_THREADS);

	        long startTime = System.currentTimeMillis();

	        for (int i = 1; i <= NUM_THREADS; i++) {
	            final int userId = i;
	            executor.submit(() -> {
	                try {
	                    startLatch.await(); // Wait for the start signal
	                    for (int j = 1; j <= REQUESTS_PER_USER; j++) {
	                    	simulatePostRequestLoad(userId, j, API_URL, totalCompletedRequests, failureCount);
	                    }
	                } catch (InterruptedException e) {
	                    System.err.println("[THREAD FAILURE] User Thread " + userId + " interrupted: " + e.getMessage());
	                    failedThreads.incrementAndGet();
	                } catch (Exception e) {
	                    System.err.println("[THREAD FAILURE] User Thread " + userId + " unexpected error: " + e.getMessage());
	                    failedThreads.incrementAndGet();
	                } finally {
	                    endLatch.countDown();
	                }
	            });
	        }

	        startLatch.countDown();  // Let all threads proceed
	        endLatch.await();        // Wait for all to finish

	        executor.shutdown();
	        long endTime = System.currentTimeMillis();

	        long totalTime = endTime - startTime;
	        System.out.println("\n===== PERFORMANCE SUMMARY =====");
	        System.out.println("Total time taken: " + totalTime + " ms");
	        System.out.println("Total successful requests: " + totalCompletedRequests.get());
	        System.out.println("Total failed requests: " + failureCount.get());
	        System.out.println("Total failed threads: " + failedThreads.get());

	        System.out.printf("Throughput: %.2f requests/second%n",
	                (totalCompletedRequests.get() / (totalTime / 1000.0)));
	    }

	    private void simulatePostRequestLoad(int userId, int requestId, String apiUrl,
	                                     AtomicInteger successCounter, AtomicInteger failureCounter) {
	        HttpURLConnection connection = null;
	        try {
	            URL url = new URL(apiUrl);
	            connection = (HttpURLConnection) url.openConnection();

	            connection.setRequestMethod("POST");
	            connection.setRequestProperty("Content-Type", "application/json; utf-8");
	            connection.setRequestProperty("Accept", "application/json");
	            connection.setDoOutput(true);

	            String jsonInputString = String.format("{\"userId\": %d, \"requestId\": %d}", userId, requestId);

	            try (OutputStream os = connection.getOutputStream()) {
	                byte[] input = jsonInputString.getBytes("utf-8");
	                os.write(input, 0, input.length);
	            } catch (Exception e) {
	                System.err.println("[ERROR] OutputStream failed for User " + userId + " - Request " + requestId + ": " + e.getMessage());
	                failureCounter.incrementAndGet();
	                return;
	            }

	            int responseCode = connection.getResponseCode();

	            // Read the response body
	            String responseBody;
	            try (InputStream is = responseCode >= 200 && responseCode < 300
	                    ? connection.getInputStream()
	                    : connection.getErrorStream();
	                 Scanner scanner = new Scanner(is, "UTF-8")) {
	                scanner.useDelimiter("\\A");
	                responseBody = scanner.hasNext() ? scanner.next() : "";
	            }

	            System.out.println("User " + userId + " completed request " + requestId +
	                    " with response code: " + responseCode);
	            System.out.println("Response Body: " + responseBody);

	            if (responseCode >= 200 && responseCode < 300) {
	                successCounter.incrementAndGet();
	            } else {
	                failureCounter.incrementAndGet();
	            }

	        } catch (Exception e) {
	            System.err.println("[ERROR] Request failed for User " + userId + " - Request " + requestId + ": " + e.getMessage());
	            failureCounter.incrementAndGet();
	        } finally {
	            if (connection != null) {
	                connection.disconnect();
	            }
	        }
	    }
	    @Test
	    public void testApiPerformance456() throws InterruptedException {
	        // Number of concurrent users to simulate
	        final int NUM_THREADS = 2;
	        
	        // Number of requests each user will make
	        final int REQUESTS_PER_USER = 5;
	        
	        // API endpoint to test
	        final String API_URL = "https://example.com/api/endpoint"; // Fixed URL format (removed extra /)
	        
	        // Atomic variables to track successful and failed requests
	        final AtomicInteger totalCompletedRequests = new AtomicInteger(0);
	        final AtomicInteger failedRequests = new AtomicInteger(0);

	        // Create a thread pool with a fixed number of threads
	        ExecutorService executor = Executors.newFixedThreadPool(NUM_THREADS);

	        // CountDownLatch to synchronize the start and end of all threads
	        CountDownLatch startLatch = new CountDownLatch(1);
	        CountDownLatch endLatch = new CountDownLatch(NUM_THREADS);

	        long startTime = System.currentTimeMillis();

	        // Submit tasks to the thread pool
	        for (int i = 1; i <= NUM_THREADS; i++) {
	            final int userId = i;
	            executor.submit(() -> {
	                try {
	                    startLatch.await(); // Wait for the start signal
	                    for (int j = 1; j <= REQUESTS_PER_USER && !Thread.currentThread().isInterrupted(); j++) {
	                        try {
	                        	simulatePostRequest345(userId, j, API_URL, totalCompletedRequests);
	                        } catch (Exception e) {
	                            failedRequests.incrementAndGet();
	                            System.err.println("[THREAD FAILURE] User Thread " + userId + 
	                                             " request " + j + " failed: " + e.getMessage());
	                        }
	                    }
	                } catch (InterruptedException e) {
	                    System.err.println("[THREAD FAILURE] User Thread " + userId + 
	                                     " was interrupted: " + e.getMessage());
	                    Thread.currentThread().interrupt(); // Restore interrupt status
	                } finally {
	                    endLatch.countDown(); // Signal task completion
	                }
	            });
	        }

	        // Start all threads at the same time
	        startLatch.countDown();

	        // Wait for all threads to finish
	        endLatch.await();

	        long endTime = System.currentTimeMillis();

	        // Shutdown the thread pool properly
	        executor.shutdown();
	        try {
	            if (!executor.awaitTermination(60, TimeUnit.SECONDS)) { 
	                executor.shutdownNow();
	            }
	        } catch (InterruptedException e) {
	            executor.shutdownNow();
	            Thread.currentThread().interrupt();
	        }

	        // Calculate and print performance metrics
	        long totalTime = endTime - startTime;
	        int totalRequests = NUM_THREADS * REQUESTS_PER_USER;
	        System.out.println("\n=== Performance Test Results ===");
	        System.out.println("Total time taken: " + totalTime + " ms");
	        System.out.println("Total requests attempted: " + totalRequests);
	        System.out.println("Total completed requests: " + totalCompletedRequests.get());
	        System.out.println("Failed requests: " + failedRequests.get());
	        System.out.printf("Success rate: %.2f%%\n", 
	                         (totalCompletedRequests.get() * 100.0 / totalRequests));
	        System.out.printf("Throughput: %.2f requests/second\n", 
	                         (totalCompletedRequests.get() / (totalTime / 1000.0)));
	    }

	    private void simulatePostRequest345(int userId, int requestId, String apiUrl, 
	                                   AtomicInteger counter) throws IOException {
	        HttpURLConnection connection = null;
	        try {
	            // Fixed URL format (removed extra /)
	            URL url = new URL(apiUrl.replace("https://", "https://")); 
	            connection = (HttpURLConnection) url.openConnection();

	            // Configure connection
	            connection.setRequestMethod("POST");
	            connection.setRequestProperty("Content-Type", "application/json; utf-8");
	            connection.setRequestProperty("Accept", "application/json");
	            connection.setDoOutput(true);
	            connection.setConnectTimeout(5000); // 5 seconds timeout
	            connection.setReadTimeout(5000);    // 5 seconds timeout

	            // Create request body
	            String jsonInputString = String.format("{\"userId\": %d, \"requestId\": %d}", 
	                                                  userId, requestId);

	            // Write request body
	            try (OutputStream os = connection.getOutputStream()) {
	                byte[] input = jsonInputString.getBytes(StandardCharsets.UTF_8);
	                os.write(input, 0, input.length);
	            }

	            // Get response
	            int responseCode = connection.getResponseCode();
	            if (responseCode >= 200 && responseCode < 300) {
	                System.out.println("User " + userId + " completed request " + requestId + 
	                                 " with response code: " + responseCode);
	                counter.incrementAndGet();
	            } else {
	                throw new IOException("Uneected HTTP response: " + responseCode);
	            }
	        } finally {
	            if (connection != null) {
	                connection.disconnect();
	            }
	        }
	    } 
	    
	    @Test
	    public void testApiPerformanceusingfuture() throws InterruptedException {
	        final int NUM_THREADS = 2;
	        final int REQUESTS_PER_USER = 5;
	        final String API_URL = "https://example.com/api/endpoint";
	        
	        final AtomicInteger totalCompletedRequests = new AtomicInteger(0);
	        final AtomicInteger failedRequests = new AtomicInteger(0);

	        ExecutorService executor = Executors.newFixedThreadPool(NUM_THREADS);
	        CountDownLatch startLatch = new CountDownLatch(1);
	        CountDownLatch endLatch = new CountDownLatch(NUM_THREADS);

	        // Store all Futures
	        List<Future<?>> futures = new ArrayList<>(NUM_THREADS);

	        long startTime = System.currentTimeMillis();

	        // Submit tasks and store Futures
	        for (int i = 1; i <= NUM_THREADS; i++) {
	            final int userId = i;
	            Future<?> future = executor.submit(() -> {
	                try {
	                    startLatch.await(); // Wait for the start signal
	                    for (int j = 1; j <= REQUESTS_PER_USER && !Thread.currentThread().isInterrupted(); j++) {
	                        try {
	                            simulatePostRequest345(userId, j, API_URL, totalCompletedRequests);
	                        } catch (Exception e) {
	                            failedRequests.incrementAndGet();
	                            System.err.println("[THREAD FAILURE] User Thread " + userId + 
	                                             " request " + j + " failed: " + e.getMessage());
	                        }
	                    }
	                } catch (InterruptedException e) {
	                    System.err.println("[THREAD FAILURE] User Thread " + userId + 
	                                     " was interrupted: " + e.getMessage());
	                    Thread.currentThread().interrupt();
	                } finally {
	                    endLatch.countDown();
	                }
	            });
	            futures.add(future);
	        }

	        // Release all threads simultaneously
	        startLatch.countDown();

	        // Wait for all threads to finish
	        endLatch.await();
	        long endTime = System.currentTimeMillis();


	        // Optional: Check futures for completion/exceptions
	        for (Future<?> future : futures) {
	            try {
	                future.get(); // Will return null or throw if task failed
	            } catch (ExecutionException e) {
	                System.err.println("Task failed: " + e.getCause());
	            }
	        }

	        // Shutdown and metrics collection (unchanged)
	        executor.shutdown();
	        try {
	            if (!executor.awaitTermination(60, TimeUnit.SECONDS)) {
	                executor.shutdownNow();
	            }
	        } catch (InterruptedException e) {
	            executor.shutdownNow();
	            Thread.currentThread().interrupt();
	        }

	        long totalTime = endTime - startTime;
	        int totalRequests = NUM_THREADS * REQUESTS_PER_USER;
	        System.out.println("\n=== Performance Test Results ===");
	        System.out.println("Total time taken: " + totalTime + " ms");
	        System.out.println("Total requests attempted: " + totalRequests);
	        System.out.println("Total completed requests: " + totalCompletedRequests.get());
	        System.out.println("Failed requests: " + failedRequests.get());
	        System.out.printf("Success rate: %.2f%%\n", 
	                         (totalCompletedRequests.get() * 100.0 / totalRequests));
	        System.out.printf("Throughput: %.2f requests/second\n", 
	                         (totalCompletedRequests.get() / (totalTime / 1000.0)));
	    }
	    
	    @Test
	    public void testApiConcurrentRequests() throws InterruptedException {
	        final int NUM_THREADS = 2;
	        final int REQUESTS_PER_USER = 10;
	        final String API_URL = "http://10.63.39.202:8181/RayMedi_HQ/rest/trans/priceupdate/get/cs-items";
	        final AtomicInteger totalCompletedRequests = new AtomicInteger(0);
	        
	        ExecutorService executor = Executors.newFixedThreadPool(NUM_THREADS);
	        CountDownLatch endLatch = new CountDownLatch(NUM_THREADS);
	        long startTime = System.currentTimeMillis();

	        // Submit tasks
	        for (int i = 1; i <= NUM_THREADS; i++) {
	            final int userId = i;
	            executor.submit(() -> {
	                try {
	                    for (int j = 1; j <= REQUESTS_PER_USER; j++) {
	                    	simulatePostRequestTest(userId, j, API_URL, totalCompletedRequests);
	                    }
	                } finally {
	                    endLatch.countDown();
	                }
	            });
	        }

	        endLatch.await();
	        long endTime = System.currentTimeMillis();
	        executor.shutdown();

	        // Assertions/Reporting
	        System.out.println("Total time: " + (endTime - startTime) + " ms");
	        System.out.println("Completed requests: " + totalCompletedRequests.get());
	        System.out.println("Throughput: " + 
	            (totalCompletedRequests.get() / ((endTime - startTime) / 1000.0)) + " req/s");
	    }

	    private void simulatePostRequestTest(int userId, int requestId, String apiUrl, AtomicInteger counter) {
	        try {
	            URL url = new URL(apiUrl);
	            HttpURLConnection connection = (HttpURLConnection) url.openConnection();
	            
	            connection.setRequestMethod("POST");
	            connection.setRequestProperty("Content-Type", "application/json");
	            connection.setRequestProperty("Accept", "application/json");
	            connection.setRequestProperty("Cookie", "JSESSIONID=1E9AA53A7B1A5CA515CE88487FFC645E.jvm1");
	            connection.setDoOutput(true);

	            String jsonInputString = "{\r\n"
	                + "    \"productType\": \"1\",\r\n"
	                + "    \"type\": \"S\",\r\n"
	                + "    \"base\": \"0\",\r\n"
	                + "    \"groupCode\": \"\",\r\n"
	                + "    \"bulkType\": \"\",\r\n"
	                + "    \"spBasedOn\": \"0\",\r\n"
	                + "    \"applyFor\": \"0\",\r\n"
	                + "    \"refOutlet\": \"\",\r\n"
	                + "    \"refArea\": \"\",\r\n"
	                + "    \"catCode\": \"\",\r\n"
	                + "    \"catValueCode\": \"\",\r\n"
	                + "    \"itemCode\": \"1225\",\r\n"
	                + "    \"isChildItems\": \"true\",\r\n"
	                + "    \"hstock\": \"true\",\r\n"
	                + "    \"catName\": \"\"\r\n"
	                + "}";

	            try (DataOutputStream os = new DataOutputStream(connection.getOutputStream())) {
	                os.writeBytes(jsonInputString);
	                os.flush();
	            }

	            int responseCode = connection.getResponseCode();
	            System.out.println("User " + userId + " completed request " + requestId + " with response code: " + responseCode);
	            counter.incrementAndGet();
	            connection.disconnect();
	        } catch (Exception e) {
	            e.printStackTrace();
	        }
	    }
	    

}
