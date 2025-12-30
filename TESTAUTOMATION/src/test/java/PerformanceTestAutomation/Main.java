package PerformanceTestAutomation;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.stream.Collectors;

public class Main {
	
	 public static void main(String[] args) {
	
	Map<String, AtomicInteger> statusCodeCounts = new HashMap<>();
    statusCodeCounts.put("200", new AtomicInteger(5));
    statusCodeCounts.put("404", new AtomicInteger(2));
    statusCodeCounts.put("500", new AtomicInteger(1));

    // Convert map entries into a "key=value" format and join them with ", "
    String result = statusCodeCounts.entrySet().stream()
            .map(e -> e.getKey() + "=" + e.getValue().get())
            .collect(Collectors.joining(", "));

    System.out.println(result);
    
    List<String> failedMessages = new ArrayList<>();
    failedMessages.add("Failed message 1");
    failedMessages.add("Failed message 2");
    failedMessages.add("Failed message 3");
    failedMessages.add("Failed message 4");
    failedMessages.add("Failed message 5");
    failedMessages.add("Failed message 6");
    failedMessages.add("Failed message 7");

    // Print only the first 5 messages, each with a tab in front
    failedMessages.stream()
            .limit(5)
            .forEach(msg -> System.out.println(msg));

}
}