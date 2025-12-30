package tests;

import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;


public class StudentTest {
	
	
		
	 private static final SecureRandom RANDOM = new SecureRandom();

	    public static String generateSecureRandomString(int length) {
	        byte[] bytes = new byte[length]; // bytes of 20 length.
	        RANDOM.nextBytes(bytes);

	        try {
	            MessageDigest digest = MessageDigest.getInstance("SHA-256");
	            byte[] hash = digest.digest(bytes);
	            System.out.println("The length is :" + hash);
	            StringBuilder sb = new StringBuilder();
	            for (byte b : hash) {
	            	
	                sb.append(String.format("%02x", b));
	            }
	            return sb.toString().substring(0, length);
	        } catch (NoSuchAlgorithmException e) {
	            throw new RuntimeException("SHA-256 algorithm not found", e);
	        }
	    }

	    public static void main(String[] args) {
	        String secureRandomString = generateSecureRandomString(20);
	        System.out.println("Secure Random String: " + secureRandomString);
	        System.out.println("Secure Random String: " + secureRandomString.length());
	    }
	}
   

