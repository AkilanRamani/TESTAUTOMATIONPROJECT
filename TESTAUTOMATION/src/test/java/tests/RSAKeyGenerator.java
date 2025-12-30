package tests;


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


public class RSAKeyGenerator {
	public static String encrypt(String data, String publicKeyBase64) throws Exception {
        byte[] publicKeyBytes = Base64.getDecoder().decode(publicKeyBase64);
        KeyFactory keyFactory = KeyFactory.getInstance("RSA");
        X509EncodedKeySpec keySpec = new X509EncodedKeySpec(publicKeyBytes);
        PublicKey publicKey = keyFactory.generatePublic(keySpec);
        
        Cipher cipher = Cipher.getInstance("RSA/ECB/PKCS1Padding");
        cipher.init(Cipher.ENCRYPT_MODE, publicKey);
        byte[] encryptedBytes = cipher.doFinal(data.getBytes("UTF-8"));
        
        return Base64.getUrlEncoder().encodeToString(encryptedBytes);
    }

    // Method to decrypt data
    public static String decrypt(String encryptedData, String privateKeyBase64) throws Exception {
        byte[] privateKeyBytes = Base64.getDecoder().decode(privateKeyBase64);
        KeyFactory keyFactory = KeyFactory.getInstance("RSA");
        PKCS8EncodedKeySpec keySpec = new PKCS8EncodedKeySpec(privateKeyBytes);
        PrivateKey privateKey = keyFactory.generatePrivate(keySpec);
        
        byte[] encryptedBytes = Base64.getUrlDecoder().decode(encryptedData);
        
        Cipher cipher = Cipher.getInstance("RSA/ECB/PKCS1Padding");
        cipher.init(Cipher.DECRYPT_MODE, privateKey);
        byte[] decryptedBytes = cipher.doFinal(encryptedBytes);
        
        return new String(decryptedBytes, "UTF-8");
    }

    public static void main(String[] args) {
        try {
            // Example Base64 encoded public/private keys
            String publicKeyBase64 = RSAKeyGeneratorq();
            String privateKeyBase64 =   RSAKeyGenerator1();
            
            // Data to encrypt
            String data = "itemspgroup";
            
            // Encrypt the data
            String encryptedData = encrypt(data, publicKeyBase64);
            System.out.println("Encrypted Data: " + encryptedData);
            
            // Decrypt the data
            String decryptedData = decrypt(encryptedData, privateKeyBase64);
            System.out.println("Decrypted Data: " + decryptedData);
            
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
  
	
 public static String  RSAKeyGeneratorq() throws NoSuchAlgorithmException {
	  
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
      //  String publicKeyBase64 = Base64.getEncoder().encodeToString(publicKey.getEncoded());
        String privateKeyBase64 = Base64.getEncoder().encodeToString(privateKey.getEncoded());
        
       // System.out.println("Public Key:\n" + publicKeyBase64);
        //System.out.println("Private Key:\n" + privateKeyBase64);
		return privateKeyBase64;
    }
 
	

}
