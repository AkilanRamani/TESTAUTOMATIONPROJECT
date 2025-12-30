package PerformanceTestAutomation;

import java.util.Arrays;
import java.util.List;

public class ResponseTimeExample {
	public static void main(String[] args) {
        // Sample list of response times in milliseconds
        List<Long> responseTimes = Arrays.asList(120L, 250L, 320L, 150L, 200L, 180L);

        // Calculate the total response time using the Stream API
        long totalResponseTime = responseTimes.stream()
                                              .mapToLong(Long::longValue)  // Convert Long objects to primitive long
                                              .sum();  // Sum all the long values

        // Output the total response time
        System.out.println("Total Response Time: " + totalResponseTime + " ms");

}

}