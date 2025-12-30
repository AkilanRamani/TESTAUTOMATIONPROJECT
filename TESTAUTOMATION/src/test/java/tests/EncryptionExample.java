package tests;

import java.util.Base64;

import javax.crypto.Cipher;
import javax.crypto.KeyGenerator;
import javax.crypto.SecretKey;
import javax.crypto.spec.IvParameterSpec;

public class EncryptionExample {
	public static void main(String[] args) throws Exception {
        // Generate AES key
        SecretKey secretKey = generateAESKey();

        // Example data to encrypt
        String requestData = "{\r\n"
        		+ "    \"productType\": \"1\",\r\n"
        		+ "    \"type\": \"S\",\r\n"
        		+ "    \"base\": \"0\",\r\n"
        		+ "    \"groupCode\": \"\",\r\n"
        		+ "    \"bulkType\": \"\",\r\n"
        		+ "    \"spBasedOn\": \"0\",\r\n"
        		+ "    \"applyFor\": \"0\",\r\n"
        		+ "    \"refOutlet\": \"\",\r\n"
        		+ "    \"refArea\": \"\",\r\n"
        		+ "    \"catCode\": \"\",\r\n"
        		+ "    \"catValueCode\": \"\",\r\n"
        		+ "    \"itemCode\": \"6\",\r\n"
        		+ "    \"isChildItems\": \"false\",\r\n"
        		+ "    \"hstock\": \"false\",\r\n"
        		+ "    \"catName\": \"\"\r\n"
        		+ "}";
        // Encrypt data
        String encryptedData = encryptData(requestData, secretKey);
        System.out.println("Encrypted Data: " + encryptedData);

        // Simulate sending encrypted data in API request
        // ExampleAPI.sendEncryptedRequest(encryptedData);
    }

    public static SecretKey generateAESKey() throws Exception {
        KeyGenerator keyGen = KeyGenerator.getInstance("AES");
        keyGen.init(256); // AES key size can be 128, 192, or 256 bits
        return keyGen.generateKey();
    }

    public static String encryptData(String data, SecretKey secretKey) throws Exception {
        Cipher cipher = Cipher.getInstance("AES/CBC/PKCS5Padding");
        cipher.init(Cipher.ENCRYPT_MODE, secretKey);

        // Generate Initialization Vector (IV)
        byte[] iv = cipher.getIV();
        IvParameterSpec ivParams = new IvParameterSpec(iv);

        // Encrypt data
        byte[] encryptedBytes = cipher.doFinal(data.getBytes("UTF-8"));

        // Combine IV and encrypted data
        byte[] combined = new byte[iv.length + encryptedBytes.length];
        System.arraycopy(iv, 0, combined, 0, iv.length);
        System.arraycopy(encryptedBytes, 0, combined, iv.length, encryptedBytes.length);

        // Base64 encode the combined byte array
        return Base64.getEncoder().encodeToString(combined);
    }
}


