package JDBCAutomation;

public class TestString {

	public static void main(String[] args) {
		
		        // Sample byte array
		        byte[] byteArray = {15};

		        // Convert byte array to hexadecimal string
		        StringBuilder hexString = new StringBuilder();
		        for (byte b : byteArray) {
		        	System.out.println(b);
		            // Format each byte as a two-digit hexadecimal number
		            hexString.append(String.format("%02x", b)); // Use b & 0xFF to handle negative bytes
		        } 

		        // Print the resulting hexadecimal string
		        System.out.println("Hexadecimal Representation: " + hexString.toString().toUpperCase());
		    }
	
	
	}


