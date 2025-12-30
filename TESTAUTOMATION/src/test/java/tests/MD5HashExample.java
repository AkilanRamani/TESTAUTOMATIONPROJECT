package tests;

import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.Base64;

public class MD5HashExample {

	public static void main(String[] args) throws NoSuchAlgorithmException {
		
		int b1 = 125;
		String hexString = String.format("%2x", b1);
		// x - Represents which is used to Convert an integer into the hexadecimal 
		System.out.println(hexString); // Output: "0f"

        String input = "Hello World!";
       
            // Create MD5 hash
            MessageDigest md = MessageDigest.getInstance("MD5"); //MD5 Hashing Algorithm.
            byte[] hashBytes = md.digest(input.getBytes());
            //System.out.println(hashBytes);
            
            // Convert byte array to hexadecimal format
            StringBuilder sb = new StringBuilder();
            for (byte b : hashBytes) {
            	
            	//System.out.println(b);
                sb.append(String.format("%2x", b));
           
        
    }
            System.out.println("MD5 Hash: " + sb.toString());
            byte[] bytesToEncode = sb.toString().getBytes();
            
            // Encode the bytes to Base64
            String encodedString = Base64.getEncoder().encodeToString(bytesToEncode);
            
            // Print the encoded string
            System.out.println("Encoded String: " + encodedString);
            byte[] decodedBytes = Base64.getDecoder().decode(encodedString);
            
            // Convert bytes to original string
            String decodedString = new String(decodedBytes);
            
            // Print the decoded string
            System.out.println("Decoded String: " + decodedString);
            try {
                // Input string
                String inputstr = "hello";

                // Create MD5 digest instance
                MessageDigest md1 = MessageDigest.getInstance("MD5");

                // Perform the hash computation
                byte[] hashBytes1 = md1.digest(inputstr.getBytes());

                // Convert hash bytes to hexadecimal string
                StringBuilder hexString1 = new StringBuilder();
                for (byte b : hashBytes1) {
                    // Convert each byte to a two-digit hexadecimal value
                    String hex = Integer.toHexString(0xff & b);
                    if (hex.length() == 1) {
                        hexString1.append('0');
                    }
                    hexString1.append(hex);
                }

                // Print the MD5 hash as a hexadecimal string
                System.out.println("MD5 Hash: " + hexString1.toString());
                
            } catch (NoSuchAlgorithmException e) {
                e.printStackTrace();
            }
        }
	}

