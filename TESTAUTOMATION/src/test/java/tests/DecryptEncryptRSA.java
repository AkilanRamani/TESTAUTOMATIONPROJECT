package tests;

import java.security.InvalidKeyException;
import java.security.KeyPair;
import java.security.KeyPairGenerator;
import java.security.NoSuchAlgorithmException;
import java.security.PrivateKey;
import java.security.PublicKey;

import javax.crypto.BadPaddingException;
import javax.crypto.Cipher;
import javax.crypto.IllegalBlockSizeException;
import javax.crypto.KeyGenerator;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.SecretKey;

public class DecryptEncryptRSA {
	
	public static void main(String[] args) throws InvalidKeyException, NoSuchAlgorithmException, NoSuchPaddingException, IllegalBlockSizeException, BadPaddingException {

	 KeyPairGenerator rsaKeyGen = KeyPairGenerator.getInstance("RSA");
     rsaKeyGen.initialize(2048);
     KeyPair rsaKeyPair = rsaKeyGen.generateKeyPair();
     PublicKey publicKey = rsaKeyPair.getPublic();
     PrivateKey privateKey = rsaKeyPair.getPrivate();

     // Generate AES key
     KeyGenerator aesKeyGen = KeyGenerator.getInstance("AES");
     aesKeyGen.init(256);
     SecretKey aesKey = aesKeyGen.generateKey();
    
     
     String a = "{\r\n"
     		+ "    \"productType\": \"K\",\r\n"
     		+ "    \"productName\": \"CHOCOLATE ITEM 153\",\r\n"
     		+ "    \"productQty\": \"1\",\r\n"
     		+ "    \"mappingStatus\": 0,\r\n"
     		+ "    \"basicCost\": \"0\",\r\n"
     		+ "    \"sellingPrice\": \"0\",\r\n"
     		+ "    \"mpCode\": \"1\",\r\n"
     		+ "    \"mpItemCode\": \"56\",\r\n"
     		+ "    \"mainItems\": [\r\n"
     		+ "        {\r\n"
     		+ "            \"itemName\": \"ABC345\",\r\n"
     		+ "            \"itemCode\": \"111\",\r\n"
     		+ "            \"actualItemQty\": 12,\r\n"
     		+ "            \"conversionType\": \"\",\r\n"
     		+ "            \"conversionUnit\": 0,\r\n"
     		+ "            \"itemQty\": 12,\r\n"
     		+ "            \"hqConvCode\": \"\"\r\n"
     		+ "        }\r\n"
     		+ "    ],\r\n"
     		+ "    \"replacementItems\": [],\r\n"
     		+ "    \"addOnItems\": []\r\n"
     		+ "}";

     // Encrypt data with AES
     Cipher aesCipher = Cipher.getInstance("AES");
     aesCipher.init(Cipher.ENCRYPT_MODE, aesKey);
     byte[] dataToEncrypt = a.getBytes();
     byte[] encryptedData = aesCipher.doFinal(dataToEncrypt);

     // Encrypt AES key with RSA
     Cipher rsaCipher = Cipher.getInstance("RSA");
     rsaCipher.init(Cipher.WRAP_MODE, publicKey); //Encrypt 
     byte[] encryptedAesKey = rsaCipher.wrap(aesKey); //Convert the AES key into an Encrypted Form using RSA Algorithm.

     // Decrypt AES key with RSA
     rsaCipher.init(Cipher.UNWRAP_MODE, privateKey);
     SecretKey decryptedAesKey = (SecretKey) rsaCipher.unwrap(encryptedAesKey, "AES", Cipher.SECRET_KEY);
    
     // Decrypt data with AES
     aesCipher.init(Cipher.DECRYPT_MODE, decryptedAesKey);
     byte[] decryptedData = aesCipher.doFinal(encryptedData);

     System.out.println("Decrypted Data: " + new String(decryptedData));
}
}
