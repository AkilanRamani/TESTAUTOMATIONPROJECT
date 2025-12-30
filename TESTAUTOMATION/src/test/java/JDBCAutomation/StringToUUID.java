package JDBCAutomation;


import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.UUID;

public class StringToUUID {

	public static void main(String[] args) {
		 int number = 5;       // Binary: 0000 0101
	        int shiftedLeft = number << 3;  // Binary: 0001 0100 (Decimal: 20)

	        System.out.println("Original Number: " + number);           // Output: 5
	        System.out.println("Number after left shift by 2 positions: " + shiftedLeft); 
		//8 Bits is equivalent to One Byte 8Bits = 1Bytes
		//<< is a bitwise 
		//number * 2 => 5*2 = 10 -> 1 time and number * 2 => 5*2 = 10 -> 2nd time and if Both are added that is 10 + 10 = 20.
	   //Adds zeros on the right and removes bits on the left.
	        //00 010100 => appending the Zeros at the Right side of the binary Digits and binary value on the left hand side will be discarded.
	        //The << operator shifts the bits of the operand to the left by n positions.
	       //8-bit unsigned integer: Ranges from 0 to 255.
	        String filePath = "C:\\Users\\akilan-18633\\Desktop\\WorkSpace\\TESTAUTOMATION\\data\\pexels-photo-1640777.jpeg";

	        try {
	            // Generate SHA-256 hash from the file path
	            MessageDigest md = MessageDigest.getInstance("SHA-256");
	            byte[] hashBytes = md.digest(filePath.getBytes(StandardCharsets.UTF_8));

	            // Convert the hash bytes into a UUID
	            long mostSigBits = 0;
	            long leastSigBits = 0;
	            for (int i = 0; i < 8; i++) {
	                mostSigBits = (mostSigBits << 8) | (hashBytes[i] & 0xff);
	            }
	            for (int i = 8; i < 16; i++) {
	                leastSigBits = (leastSigBits << 8) | (hashBytes[i] & 0xff);
	            }

	            UUID uuid = new UUID(mostSigBits, leastSigBits);
	            System.out.println("Generated UUID: " + uuid.toString());

	        } catch (NoSuchAlgorithmException e) {
	            e.printStackTrace();
	        }
	}
	
		
	}


