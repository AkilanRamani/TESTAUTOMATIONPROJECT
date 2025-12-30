package tests;

import java.io.IOException;
import java.security.KeyFactory;
import java.security.KeyPair;
import java.security.KeyPairGenerator;
import java.security.NoSuchAlgorithmException;
import java.security.PrivateKey;
import java.security.PublicKey;
import java.security.spec.PKCS8EncodedKeySpec;
import java.security.spec.X509EncodedKeySpec;
import java.util.Base64;

import javax.crypto.Cipher;

import org.testng.annotations.Test;

import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.Response;

public class RSAEncrypt {

	 public static void main(String[] args) throws Exception {
		 String publicKeyBase64 = RSAKeyGenerator();
		
	        byte[] publicKeyBytes = Base64.getDecoder().decode(publicKeyBase64);
	        
	        // Reconstruct PublicKey object
	        KeyFactory keyFactory = KeyFactory.getInstance("RSA");
	        X509EncodedKeySpec keySpec = new X509EncodedKeySpec(publicKeyBytes);
	        PublicKey publicKey = keyFactory.generatePublic(keySpec);
	        
	        // Define the query parameter to encrypt
	        String queryParam = "ajaxid=itemspgroup";
	        
	        // Encrypt the query parameter
	        Cipher cipher = Cipher.getInstance("RSA/ECB/PKCS1Padding");
	        cipher.init(Cipher.ENCRYPT_MODE, publicKey);
	        byte[] encryptedBytes = cipher.doFinal(queryParam.getBytes("UTF-8"));
	        
	        // Encode encrypted data to Base64 for URL-safe transmission
	        String encryptedBase64 = Base64.getUrlEncoder().encodeToString(encryptedBytes);
	        
	        // Print the encrypted string
	        System.out.println("Encrypted Query Parameter: " + encryptedBase64);
	    }
	        
				
			
	 public static String  RSAKeyGenerator() throws NoSuchAlgorithmException {
		  
		        // Generate RSA key pair
		        KeyPairGenerator keyGen = KeyPairGenerator.getInstance("RSA");
		        keyGen.initialize(2048); // Key size
		        KeyPair keyPair = keyGen.generateKeyPair();
		        
		        // Get public and private keys
		        PublicKey publicKey = keyPair.getPublic();
		        PrivateKey privateKey = keyPair.getPrivate();
		        
		        // Serialize keys to base64 for display purposes
		        String publicKeyBase64 = Base64.getEncoder().encodeToString(publicKey.getEncoded());
		        String privateKeyBase64 = Base64.getEncoder().encodeToString(privateKey.getEncoded());
		        
		        //System.out.println("Public Key:\n" + publicKeyBase64);
		        //System.out.println("Private Key:\n" + privateKeyBase64);
				return publicKeyBase64;
		    }
	 public static String  RSAKeyGenerator1() throws NoSuchAlgorithmException {
		  
	        // Generate RSA key pair
	        KeyPairGenerator keyGen = KeyPairGenerator.getInstance("RSA");
	        keyGen.initialize(2048); // Key size
	        KeyPair keyPair = keyGen.generateKeyPair();
	        
	        // Get public and private keys
	        PublicKey publicKey = keyPair.getPublic();
	        PrivateKey privateKey = keyPair.getPrivate();
	        
	        // Serialize keys to base64 for display purposes
	        String publicKeyBase64 = Base64.getEncoder().encodeToString(publicKey.getEncoded());
	        String privateKeyBase64 = Base64.getEncoder().encodeToString(privateKey.getEncoded());
	        
	       // System.out.println("Public Key:\n" + publicKeyBase64);
	        //System.out.println("Private Key:\n" + privateKeyBase64);
			return privateKeyBase64;
	    }
     
	
	
	 }
