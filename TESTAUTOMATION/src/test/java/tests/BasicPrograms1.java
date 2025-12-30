package tests;


import java.nio.charset.StandardCharsets;
import java.security.KeyPair;
import java.security.KeyPairGenerator;
import java.security.PrivateKey;
import java.security.PublicKey;
import java.security.SecureRandom;
import java.util.Base64;

import javax.crypto.Cipher;

import javax.crypto.SecretKey;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;


public class BasicPrograms1 {


	public static KeyPair generateRSAKeyPair() throws Exception {
		// Generate RSA key pair (2048 bits)
		KeyPairGenerator keyPairGenerator = KeyPairGenerator.getInstance("RSA");
		keyPairGenerator.initialize(4096);
		return keyPairGenerator.generateKeyPair();
	}

	public static byte[] encryptRSA(String data, PublicKey publicKey) throws Exception {
		// Encrypt with RSA
		Cipher cipher = Cipher.getInstance("RSA/ECB/PKCS1Padding");
		cipher.init(Cipher.ENCRYPT_MODE, publicKey);
		return cipher.doFinal(data.getBytes());
	}

	public static String decryptRSA(byte[] encryptedData, PrivateKey privateKey) throws Exception {
		// Decrypt with RSA
		Cipher cipher = Cipher.getInstance("RSA/ECB/PKCS1Padding");
		cipher.init(Cipher.DECRYPT_MODE, privateKey);
		byte[] decryptedBytes = cipher.doFinal(encryptedData);
		return new String(decryptedBytes);
	}

	public static SecretKey generateAESKey() throws Exception {
		// Generate AES key (256-bit key)
		SecureRandom random = new SecureRandom();
		byte[] keyData = new byte[32]; // 256 bits
		random.nextBytes(keyData);
		return new SecretKeySpec(keyData, "AES");
	}

	public static byte[] generateIV() {
		// Generate IV (Initialization Vector) for AES (16 bytes)
		byte[] iv = new byte[16]; 
		new SecureRandom().nextBytes(iv);
		return iv;
	}

	public static String encryption(String data, SecretKey secretKey, byte[] iv) throws Exception {
		// Create Cipher instance for AES/CBC/PKCS5Padding
		Cipher cipher = Cipher.getInstance("AES/CBC/PKCS5Padding");
		IvParameterSpec ivSpec = new IvParameterSpec(iv);
		cipher.init(Cipher.ENCRYPT_MODE, secretKey, ivSpec);

		// Encrypt data
		byte[] encryptedBytes = cipher.doFinal(data.getBytes());

		// Encode to Base64
		return Base64.getEncoder().encodeToString(encryptedBytes);
	}

	public static String decryption(String encryptedData, SecretKey secretKey, byte[] iv) throws Exception {
		// Decode from Base64
		byte[] encryptedBytes = Base64.getDecoder().decode(encryptedData);

		// Create Cipher instance for AES/CBC/PKCS5Padding
		Cipher cipher = Cipher.getInstance("AES/CBC/PKCS5Padding");
		IvParameterSpec ivSpec = new IvParameterSpec(iv);
		cipher.init(Cipher.DECRYPT_MODE, secretKey, ivSpec);

		// Decrypt data
		byte[] decryptedBytes = cipher.doFinal(encryptedBytes);
		return new String(decryptedBytes);
	}

	public static String encodeBase64(String input) {
		return Base64.getEncoder().encodeToString(input.getBytes(StandardCharsets.UTF_8));
	}

	public static String encrypt(String plainText, SecretKey secretKey) throws Exception {
		Cipher cipher = Cipher.getInstance("AES");
		cipher.init(Cipher.ENCRYPT_MODE, secretKey);
		byte[] encryptedBytes = cipher.doFinal(plainText.getBytes());
		return Base64.getEncoder().encodeToString(encryptedBytes);
	}

	public static String decrypt(String encryptedText, SecretKey secretKey) throws Exception {
		Cipher cipher = Cipher.getInstance("AES");
		cipher.init(Cipher.DECRYPT_MODE, secretKey);
		byte[] decryptedBytes = cipher.doFinal(Base64.getDecoder().decode(encryptedText));
		return new String(decryptedBytes);
	}
	
	public String getCookieID() {
		return "JSESSIONID=17538DE6F731AAD4E16F803ED70562DB.jvm1;";
	}
}
