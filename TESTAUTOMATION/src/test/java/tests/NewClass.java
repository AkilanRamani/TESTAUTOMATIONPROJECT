package tests;

import java.util.Properties;

public class NewClass {

	public static void main(String[] args) {
		 System.out.println("Following are the JVM information of your OS :");
	        System.out.println("");
	         
	        // Property Object
	        Properties jvm = System.getProperties();
	     System.out.println(jvm);

	}

}
