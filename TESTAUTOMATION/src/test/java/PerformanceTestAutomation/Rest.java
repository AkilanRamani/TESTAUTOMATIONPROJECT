package PerformanceTestAutomation;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;

import org.testng.annotations.Test;


public class Rest {
	 private String API_URL;
	    private AtomicInteger totalCompletedRequests = new AtomicInteger(0);
	    private ExecutorService executor;
	    private int numRequestsPerConfig;
	    private int CONCURRENCY_LEVEL;
		@Test
		public void test89() {
		    totalCompletedRequests.set(0);

		    numRequestsPerConfig = 10;
		    CONCURRENCY_LEVEL = 5;
		    API_URL = "http://10.63.39.201:8181/RayMedi_HQ/rest/trans/priceupdate/get/cs-items";

		    executor = Executors.newFixedThreadPool(CONCURRENCY_LEVEL);
		    long testStartTime = System.currentTimeMillis();

		    final AtomicInteger requestCounter = new AtomicInteger(0);

		    for (int i = 1; i <= CONCURRENCY_LEVEL; i++) {
		        executor.execute(new RequestCallProcess(requestCounter, numRequestsPerConfig));
		    }

		    executor.shutdown();
		    try {
		        executor.awaitTermination(5, TimeUnit.MINUTES);
		    } catch (InterruptedException e) {
		        System.err.println("Main thread interrupted while waiting for executor to finish.");
		        Thread.currentThread().interrupt();
		    }

		    System.out.println("All requests have been processed.");
		    long testEndTime = System.currentTimeMillis();
		    long totalElapsedTime = testEndTime - testStartTime;

		    System.out.println("All requests completed in " + totalElapsedTime + " ms.");
		    System.out.println("Total completed: " + totalCompletedRequests.get());
		}
		}
		// Changed to static nested class to prevent instantiation issues
		class RequestCallProcess implements Runnable {
		    private final AtomicInteger requestCounter;
		    private final int numRequests;

		    public RequestCallProcess(AtomicInteger requestCounter, int numRequests) {
		        this.requestCounter = requestCounter;
		        this.numRequests = numRequests;
		    }

		    @Override
		    public void run() {
		        while (!Thread.currentThread().isInterrupted()) {
		            int currentRequest = requestCounter.getAndIncrement();
		            if (currentRequest >= numRequests) {
		                break;
		            }

		           PostRequestProcess(currentRequest);

		            try {
		                Thread.sleep((long) (Math.random() * 400 + 100));
		            } catch (InterruptedException e) {
		                Thread.currentThread().interrupt();
		                break;
		            }
		        }
		    }
		



		public static void PostRequestProcess(int requestId) {
			try {
				// Create URL connection
				URL url = new URL("http://10.63.39.201:8181/RayMedi_HQ/rest/trans/priceupdate/get/cs-items");
				HttpURLConnection connection = (HttpURLConnection) url.openConnection();
				connection.setRequestMethod("POST");
				connection.setRequestProperty("Content-Type", "application/json");
				connection.setRequestProperty("Cookie", "JSESSIONID=7D2005D569BB00749C285294036103C5.jvm1");
				connection.setDoOutput(true);

				// Create JSON payload
				String jsonPayload = "{\r\n" + "    \"productType\": \"1\",\r\n" + "    \"type\": \"S\",\r\n"
						+ "    \"base\": \"0\",\r\n" + "    \"groupCode\": \"\",\r\n" + "    \"bulkType\": \"\",\r\n"
						+ "    \"bulkCode\": \"\",\r\n" + "    \"bulkSp\": \"\",\r\n" + "    \"spBasedOn\": \"0\",\r\n"
						+ "    \"applyFor\": \"0\",\r\n" + "    \"refOutlet\": \"\",\r\n" + "    \"refArea\": \"\",\r\n"
						+ "    \"catCode\": \"\",\r\n" + "    \"catValueCode\": \"\",\r\n"
						+ "    \"itemCode\": \"891179372\",\r\n" + "    \"isChildItems\": \"false\",\r\n"
						+ "    \"hstock\": \"false\",\r\n" + "    \"catName\": \"\"\r\n" + "}";

				// Write payload to output stream
				try (OutputStream os = connection.getOutputStream()) {
					os.write(jsonPayload.getBytes());
					os.flush();
				}

				String responsemessage;
				try (BufferedReader in = new BufferedReader(new InputStreamReader(connection.getInputStream()))) {
					String line;
					StringBuilder response = new StringBuilder();
					while ((line = in.readLine()) != null) {
						response.append(line);
					}
					responsemessage = response.toString();
				}

				// Check response code
				int responseCode = connection.getResponseCode();
				System.out.println(Thread.currentThread().getName() + " processed " + requestId
						+ " with response code: " + responseCode + " Response Body: " + responsemessage);

				// Close connection
				connection.disconnect();

			} catch (Exception e) {
				System.err.println(Thread.currentThread().getName() + " failed to process " + requestId + " due to: "
						+ e.getMessage());
			}
		}



}
