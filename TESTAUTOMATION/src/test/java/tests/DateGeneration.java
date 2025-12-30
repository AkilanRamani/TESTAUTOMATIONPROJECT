
package tests;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public class DateGeneration {
	
	 public static void main(String[] args) {
	        // Create a LocalDate object for 2024-02-22
	        LocalDate date = LocalDate.of(2024, 2, 22);

	        // Print the date
	        System.out.println("Date: " + date);

	        // Format the date to a specific pattern
	        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");
	        String formattedDate = date.format(formatter);
	        System.out.println("Formatted Date: " + formattedDate);

}
}