package PerformanceTestAutomation;

import org.testng.annotations.Test;

import oshi.SystemInfo;
import oshi.hardware.CentralProcessor;
import oshi.hardware.GlobalMemory;
import oshi.software.os.OperatingSystem;

import org.apache.hc.client5.http.async.methods.SimpleHttpRequest;
import org.apache.hc.client5.http.async.methods.SimpleHttpResponse;
import org.apache.hc.client5.http.config.RequestConfig;
import org.apache.hc.client5.http.impl.async.CloseableHttpAsyncClient;
import org.apache.hc.client5.http.impl.async.HttpAsyncClients;

import org.apache.hc.core5.concurrent.FutureCallback;
import org.apache.hc.core5.http.Method;
import org.apache.http.util.EntityUtils;

import java.io.IOException;
import java.lang.management.ManagementFactory;
import java.lang.management.MemoryMXBean;
import java.lang.management.MemoryUsage;
import java.lang.management.OperatingSystemMXBean;
import java.lang.management.ThreadMXBean;
import java.net.URI;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;


public class AsyncRequestLoadTest {

	 @Test
	    public void closeableHTTPClientasyncRequest() {
	        String API_URL = "http://10.63.39.201:8181/RayMedi_HQ/rest/trans/itemconversion/save-hq?selectAll=0"; // Replace with your API endpoint
	        int numRequestsPerConfig = 100; // Total number of requests

	        // Correct RequestConfig setup for HttpClient 5
	        org.apache.hc.client5.http.config.RequestConfig requestConfig = org.apache.hc.client5.http.config.RequestConfig.custom()
	                .setConnectionRequestTimeout(5000, TimeUnit.MILLISECONDS)  // Connection timeout
	                .setResponseTimeout(5000, TimeUnit.MILLISECONDS) // Response timeout
	                .build();

	        // Create and start the async HTTP client using HttpAsyncClients (client5)
	        CloseableHttpAsyncClient asyncClient = HttpAsyncClients.custom()
	                .setDefaultRequestConfig(requestConfig) // Use client5 RequestConfig
	                .build();

	        asyncClient.start();  // Start the async client

	        long startTime = System.currentTimeMillis();  // Total test start time

	        // Create a latch to wait for all requests to complete
	        CountDownLatch latch = new CountDownLatch(numRequestsPerConfig);

	      
	        // Schedule requests asynchronously
	        for (int i = 1; i <= numRequestsPerConfig; i++) {
	            final int requestNumber = i;
	            long requestStartTime = System.currentTimeMillis();  // Start time for each individual request
	            System.out.println("Request " + requestNumber + " Start - Time: " + requestStartTime);

	            // Create a SimpleHttpRequest
	            org.apache.hc.client5.http.async.methods.SimpleHttpRequest request = org.apache.hc.client5.http.async.methods.SimpleHttpRequest.create(Method.GET, URI.create(API_URL));  // Use SimpleHttpRequest instead of HttpGet
	                    
	            FutureCallback<SimpleHttpResponse> callback = new SimpleHttpResponseCallback(latch, requestStartTime);


	            // Send the request asynchronously and pass the callback
	            asyncClient.execute(request, callback);
	        }

	        // Wait for all requests to finish
	        try {
	            latch.await();
	        } catch (InterruptedException e) {
	            System.out.println("Waiting for requests to finish was interrupted.");
	        }

	        // Total time for the test to complete
	        long totalEndTime = System.currentTimeMillis();
	        long totalDuration = totalEndTime - startTime;
	        System.out.println("All requests completed in: " + (totalDuration / 1000) + " seconds and " + (totalDuration % 1000) + " milliseconds");

	        // Close the client after all requests are processed
	        try {
	            asyncClient.close();
	        } catch (IOException e) {
	            System.out.println("Failed to close HTTP client: " + e.getMessage());
	        }
	    }

	    // Custom class that implements FutureCallback<SimpleHttpResponse>
	     class SimpleHttpResponseCallback implements FutureCallback<SimpleHttpResponse> {
	        private final CountDownLatch latch;
	        private final long requestStartTime;

	        public SimpleHttpResponseCallback(CountDownLatch latch, long requestStartTime) {
	            this.latch = latch;
	            this.requestStartTime = requestStartTime; 
	        }

	        @Override
	        public void completed(SimpleHttpResponse response) {
	            long requestEndTime = System.currentTimeMillis();  // End time for each individual request
	            System.out.println("Request completed at: " + requestEndTime);
	            System.out.println("Request duration: " + (requestEndTime - requestStartTime) + " ms");

	            if (response != null) {
	                String responseBody = response.getBodyText(); // Get the response body as a string
	                System.out.println("Request completed with status code: " + response.getCode());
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
	     @Test
	     public void closeableHTTPClientasyncRequest1() {
	    	String API_URL = "http://10.63.39.201:8181/RayMedi_HQ/rest/trans/priceupdate/get/csa-info";
	    	int numRequestsPerConfig = 100;
	    	 RequestConfig requestConfig = RequestConfig.custom()
	                 .setConnectionRequestTimeout(5000, TimeUnit.MILLISECONDS)
	                 .setResponseTimeout(5000, TimeUnit.MILLISECONDS)
	                 .build();

	         // Initialize and start the asynchronous HTTP client
	         CloseableHttpAsyncClient asyncClient = HttpAsyncClients.custom()
	                 .setDefaultRequestConfig(requestConfig)
	                 .build();

	         asyncClient.start();

	         // Start timing the entire operation
	         long startTime = System.currentTimeMillis();

	         // Create a latch to wait for all requests to complete
	         CountDownLatch latch = new CountDownLatch(numRequestsPerConfig);

	         // Loop to initiate the 100 asynchronous requests
	         for (int i = 1; i <= numRequestsPerConfig; i++) {
	             final int requestNumber = i;
	             long requestStartTime = System.currentTimeMillis();
	             System.out.println("Request " + requestNumber + " Start - Time: " + requestStartTime);

	             SimpleHttpRequest request = SimpleHttpRequest.create(Method.GET, URI.create(API_URL));
     		    
                 request.addHeader("Content-Type", "application/json");
                 request.addHeader("Cookie" ,"JSESSIONID=2976648FFA4C713909A85BDDCB0DF0A6.jvm1");

	             // Execute the request asynchronously
	             asyncClient.execute(request, new FutureCallback<SimpleHttpResponse>() {
	                 @Override
	                 public void completed(SimpleHttpResponse response) {
	                     long requestEndTime = System.currentTimeMillis();
	                     System.out.println("Request " + requestNumber + " completed at: " + requestEndTime);
	                     System.out.println("Request " + requestNumber + " duration: " + (requestEndTime - requestStartTime) + " ms");

	                     if (response != null) {
	                    	 try {
	                         String responseBody = response.getBodyText();
	                         System.out.println("Request completed with status code: " + response.getCode());
	                         System.out.println("Response Body: " + responseBody);
	                     }catch (Exception e) {
	                            System.out.println("Error reading response for Request " + requestNumber);
	                        }
	                     }
	                     latch.countDown();
	                 }

	                 @Override
	                 public void failed(Exception ex) {
	                     System.out.println("Request " + requestNumber + " failed with exception: " + ex.getMessage());
	                     latch.countDown();
	                 }

	                 @Override
	                 public void cancelled() {
	                     System.out.println("Request " + requestNumber + " was cancelled.");
	                     latch.countDown();
	                 }

					
	             });
	         }

	         // Wait for all requests to finish
	         try {
	             latch.await();
	         } catch (InterruptedException e) {
	             System.out.println("Waiting for requests to finish was interrupted.");
	         }

	         long totalEndTime = System.currentTimeMillis();
	         long totalDuration = totalEndTime - startTime;
	         System.out.println("All requests completed in: " + (totalDuration / 1000) + " seconds and " + (totalDuration % 1000) + " milliseconds");

	         // Close the client after all requests are processed
	         try {
	             asyncClient.close();
	         } catch (IOException e) {
	             System.out.println("Failed to close HTTP client: " + e.getMessage());
	         }
	     }
	     
	     @Test
	     public void SystemResourceMonitor() {
	    	 
	    	 SystemInfo systemInfo = new SystemInfo();

	         // Get CPU and memory information
	         CentralProcessor processor = systemInfo.getHardware().getProcessor();
	         GlobalMemory memory = systemInfo.getHardware().getMemory();
	      

	         // Get system CPU load (OSHI provides per-core and overall load averages)
	         double systemCpuLoad = processor.getSystemCpuLoad(0) * 100;
	         System.out.printf("System CPU Load: %.2f%%%n", systemCpuLoad);

	         // Get total and available physical memory
	         long totalMemory = memory.getTotal();
	         long availableMemory = memory.getAvailable();
	         long usedMemory = totalMemory - availableMemory;

	         System.out.printf("Total Physical Memory: %.2f MB%n", totalMemory / (1024.0 * 1024.0));
	         System.out.printf("Used Physical Memory: %.2f MB%n", usedMemory / (1024.0 * 1024.0));
	         System.out.printf("Free Physical Memory: %.2f MB%n", availableMemory / (1024.0 * 1024.0));
	    	 
	     }
       
	   
}
