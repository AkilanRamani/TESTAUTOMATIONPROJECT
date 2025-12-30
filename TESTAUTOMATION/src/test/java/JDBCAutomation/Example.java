package JDBCAutomation;

import java.util.ArrayList;
import java.util.List;

public class Example {
	
	  public static void main(String[] args) {
	
		  List<String> stringList = new ArrayList<>();
	        stringList.add("911245378,3,ACTIVE,1,0,Autosuser,2024-09-17 00:00:00,1N5,-1,CHOCO MILK GRAPES,1,5003,1N60000011,Y,1,1,N,T");
	        stringList.add("911234579,3,ACTIVE,1,0,Autosuser,2024-09-17 00:00:00,1N5,-1,CHOCO MILK GRAPES,1,5003,1N60000011,Y,1,1,N,T");

	        // Convert List<String> to List<String[]>
	        List<String[]> stringArrayList = new ArrayList<>();
	        for (String str : stringList) {
	            // Split the string by commas to create a String[]
	            String[] array = str.split(",");
	            // Add the String[] to the List<String[]>
	            stringArrayList.add(array);
	        }

	        // Print the List<String[]>
	        for (String[] array : stringArrayList) {
	            // Use Arrays.toString() to print the contents of each array
	            System.out.println(String.join(", ", array));
	        }
     }
 }


