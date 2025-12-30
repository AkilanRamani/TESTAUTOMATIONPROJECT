package tests;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.io.UnsupportedEncodingException;
import java.net.HttpURLConnection;
import java.net.URL;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.security.InvalidKeyException;
import java.security.KeyPair;
import java.security.KeyPairGenerator;

import java.security.NoSuchAlgorithmException;
import java.security.PrivateKey;
import java.security.PublicKey;
import java.security.SecureRandom;
import java.util.Base64;

import javax.crypto.BadPaddingException;
import javax.crypto.Cipher;
import javax.crypto.IllegalBlockSizeException;
import javax.crypto.KeyGenerator;

import javax.crypto.NoSuchPaddingException;
import javax.crypto.SecretKey;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;


import org.apache.http.HttpEntity;
import org.apache.http.client.ClientProtocolException;
import org.apache.http.client.methods.CloseableHttpResponse;
import org.apache.http.client.methods.HttpPost;
import org.apache.http.entity.StringEntity;
import org.apache.http.impl.client.CloseableHttpClient;
import org.apache.http.impl.client.HttpClients;
import org.apache.http.util.EntityUtils;
import org.testng.annotations.Test;

import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.Response;

public class SecurityCodeTest {
	public String getCookieID() {
		return "JSESSIONID=3448C22225E2F12D1D7F36775F17ADEC.jvm1;";

	}

	@Test
	public void base64EncodeAndDecode() throws Exception {

		String pathParam = "trans/priceupdate/get/assembly-auto-update-prop";
		SecretKey secretKey = KeyGenerator.getInstance("AES").generateKey();

		// Encrypt path parameter
		String encryptedPathParam = encrypt(pathParam, secretKey);

		System.out.println("Encrypted path parameter: " + encryptedPathParam);

		// Decrypt path parameter (for verification)
		String decryptedPathParam = decrypt(encryptedPathParam, secretKey);
		System.out.println("Decrypted path parameter: " + decryptedPathParam);
		String baseUrl = "http://10.63.39.201:8181/RayMedi_HQ/rest";

		// StringBuffer buffer = new StringBuffer();
		// String encryptedURL =
		// buffer.append(baseUrl).append("?").append(fullUrl).toString();

		String fullencryptURL = baseUrl + "/" + decryptedPathParam;

		System.out.println(fullencryptURL);

		URL urlForGetReq = new URL(fullencryptURL);
		String read = null;
		HttpURLConnection connection = (HttpURLConnection) urlForGetReq.openConnection();
		connection.setRequestMethod("GET");
		connection.setRequestProperty("Cookie", getCookieID()); // set userId its
																// a sample here
		int codeResponse = connection.getResponseCode();
		System.out.println("The Status code is :" + codeResponse);
		// checking whether the connection has been established or not
		if (codeResponse == HttpURLConnection.HTTP_OK) {
			// reading the response from the server
			InputStreamReader isrObj = new InputStreamReader(connection.getInputStream());
			BufferedReader bf = new BufferedReader(isrObj);
			// to store the response from the servers
			StringBuffer responseStr = new StringBuffer();
			while ((read = bf.readLine()) != null) {
				responseStr.append(read);
			}
			// closing the BufferedReader
			bf.close();
			// disconnecting the connection
			connection.disconnect();
			// print the response
			System.out.println("JSON String Result is: \n" + responseStr.toString());
		} else {
			System.out.println("GET Request did not work");
		}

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

	@Test
	public void base64Decode() throws Exception {

		String pathParam = "spType=%27S%27&itemName=&outlet=&area=&isItemCodeSearch=null&itemType=matrix";
		SecretKey secretKey = KeyGenerator.getInstance("AES").generateKey();

		// Encrypt path parameter
		String encryptedPathParam = encrypt(pathParam, secretKey);

		System.out.println("Encrypted path parameter: " + encryptedPathParam);

		// Decrypt path parameter (for verification)
		String decryptedPathParam = decrypt(encryptedPathParam, secretKey);
		System.out.println("Decrypted path parameter: " + decryptedPathParam);
		String baseUrl = "http://10.63.39.201:8181/RayMedi_HQ/rest/trans/priceupdate/get/item-info";

		StringBuffer buffer = new StringBuffer();
		String encryptedURL = buffer.append(baseUrl).append("?").append(decryptedPathParam).toString();

		// String fullencryptURL = baseUrl + "?" + decryptedPathParam;

		System.out.println(encryptedURL);

		URL urlForGetReq = new URL(encryptedURL);
		String read = null;
		HttpURLConnection connection = (HttpURLConnection) urlForGetReq.openConnection();
		connection.setRequestMethod("GET");
		connection.setRequestProperty("Cookie", getCookieID()); // set userId its
																// a sample here
		int codeResponse = connection.getResponseCode();
		// checking whether the connection has been established or not
		if (codeResponse == HttpURLConnection.HTTP_OK) {
			// reading the response from the server
			InputStreamReader isrObj = new InputStreamReader(connection.getInputStream());
			BufferedReader bf = new BufferedReader(isrObj);
			// to store the response from the servers
			StringBuffer responseStr = new StringBuffer();
			while ((read = bf.readLine()) != null) {
				responseStr.append(read);
			}
			// closing the BufferedReader
			bf.close();
			// disconnecting the connection
			connection.disconnect();
			// print the response
			System.out.println("JSON String Result is: \n" + responseStr.toString());
		} else {
			System.out.println("GET Request did not work");
		}

	}

	@Test
	public void base64Encode() throws Exception {

		String pathParam = "spType=%27S%27&itemName=&outlet=&area=&isItemCodeSearch=null&itemType=matrix";

		String baseUrl = "http://10.63.39.201:8181/RayMedi_HQ/rest/trans/priceupdate/get/item-info";

		String encodedQueryParam = encodeBase64(pathParam);

		// String fullencryptURL = baseUrl + "?" + encodedQueryParam;

		StringBuffer b = new StringBuffer();
		String enForm = b.append(baseUrl).append("?").append(encodedQueryParam).toString();

		System.out.println(enForm);

		URL urlForGetReq = new URL(enForm);
		String read = null;
		HttpURLConnection connection = (HttpURLConnection) urlForGetReq.openConnection();
		connection.setRequestMethod("GET");
		connection.setRequestProperty("Cookie", getCookieID()); // set userId its
																// a sample here
		int codeResponse = connection.getResponseCode();
		// checking whether the connection has been established or not
		if (codeResponse == HttpURLConnection.HTTP_OK) {
			// reading the response from the server
			InputStreamReader isrObj = new InputStreamReader(connection.getInputStream());
			BufferedReader bf = new BufferedReader(isrObj);
			// to store the response from the servers
			StringBuffer responseStr = new StringBuffer();
			while ((read = bf.readLine()) != null) {
				responseStr.append(read);
			}
			// closing the BufferedReader
			bf.close();
			// disconnecting the connection
			connection.disconnect();
			// print the response
			System.out.println("JSON String Result is: \n" + responseStr.toString());
		} else {
			System.out.println("GET Request did not work");
		}

	}

	public static String encodeBase64(String input) {
		return Base64.getEncoder().encodeToString(input.getBytes(StandardCharsets.UTF_8));
	}

	@Test
	public void cipherEncrypt() throws Exception {

		String pathParam = "catId=11&catValue=";

		String baseUrl = "http://10.63.39.201:8181/RayMedi_HQ/rest/trans/priceupdate/get/listValue";
		SecretKey secretKey = KeyGenerator.getInstance("AES").generateKey();

		String encrypted = encrypt(pathParam, secretKey);

		String decrypturl = decrypt(encrypted, secretKey);

		String fullURL1 = baseUrl + "?" + decrypturl;

		System.out.println(fullURL1);

		URL urlForGetReq = new URL(fullURL1);
		String read = null;
		HttpURLConnection connection = (HttpURLConnection) urlForGetReq.openConnection();
		connection.setRequestMethod("GET");
		connection.setRequestProperty("Cookie", getCookieID()); // set userId its
																// a sample here
		int codeResponse = connection.getResponseCode();
		// checking whether the connection has been established or not
		if (codeResponse == HttpURLConnection.HTTP_OK) {
			// reading the response from the server
			InputStreamReader isrObj = new InputStreamReader(connection.getInputStream());
			BufferedReader bf = new BufferedReader(isrObj);
			// to store the response from the servers
			StringBuffer responseStr = new StringBuffer();
			while ((read = bf.readLine()) != null) {
				responseStr.append(read);
			}
			// closing the BufferedReader
			bf.close();
			// disconnecting the connection
			connection.disconnect();
			// print the response
			System.out.println("JSON String Result is: \n" + responseStr.toString());
		} else {
			System.out.println("GET Request did not work");
		}

	}

	@Test
	public void cipherEncryptUsingAESIVKey() throws Exception {

		String pathParam = "groupCode=2";

		SecretKey secretKey = generateAESKey();
		byte[] iv = generateIV();

		String encryptedParams = encryption(pathParam, secretKey, iv);
		String baseUrl = "http://10.63.39.201:8181/RayMedi_HQ/rest/trans/priceupdate/get/group-items";

		// String fullURL1 = baseUrl + "?" + encryptedParams;

		// System.out.println(fullURL1);
		String decryptedParams = decryption(encryptedParams, secretKey, iv);
		System.out.println("Decrypted Parameters: " + decryptedParams);
		String fullURL1 = baseUrl + "?" + decryptedParams;
		URL urlForGetReq = new URL(fullURL1);
		String read = null;
		HttpURLConnection connection = (HttpURLConnection) urlForGetReq.openConnection();
		connection.setRequestMethod("GET");
		connection.setRequestProperty("Cookie", getCookieID()); // set userId its
																// a sample here
		int codeResponse = connection.getResponseCode();
		// checking whether the connection has been established or not
		if (codeResponse == HttpURLConnection.HTTP_OK) {
			// reading the response from the server
			InputStreamReader isrObj = new InputStreamReader(connection.getInputStream());
			BufferedReader bf = new BufferedReader(isrObj);
			// to store the response from the servers
			StringBuffer responseStr = new StringBuffer();
			while ((read = bf.readLine()) != null) {
				responseStr.append(read);
			}
			// closing the BufferedReader
			bf.close();
			// disconnecting the connection
			connection.disconnect();
			// print the response
			System.out.println("JSON String Result is: \n" + responseStr.toString());
		} else {
			System.out.println("GET Request did not work");
		}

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

	@Test
	public void RSAQueryParamsEncryption() throws Exception {

		KeyPair keyPair = generateRSAKeyPair();
		String queryParams = "ajaxid=categoryfilter";

		byte[] encryptedBytes = encryptRSA(queryParams, keyPair.getPublic());

		String encodedEncryptedData = Base64.getEncoder().encodeToString(encryptedBytes);
		byte[] decodedEncryptedData = Base64.getDecoder().decode(encodedEncryptedData);
		String decryptedParams = decryptRSA(decodedEncryptedData, keyPair.getPrivate());

		String read = null;
		String baseURL = "http://10.63.39.201:8181/RayMedi_HQ/commonAjaxJsonServlet.view";
		StringBuffer buffer = new StringBuffer(baseURL.trim());
		String urlstate = buffer.append("?".trim()).append(decryptedParams.trim()).toString();

		System.out.println(urlstate);
		URL url = new URL(urlstate);
		HttpURLConnection connection = (HttpURLConnection) url.openConnection();
		connection.setRequestMethod("GET");
		connection.setRequestProperty("Content-Type", "application/json"); // set userId its a sample here
		connection.addRequestProperty("Cookie", getCookieID());
		int codeResponse = connection.getResponseCode();

		// checking whether the connection has been established or not
		if (codeResponse == HttpURLConnection.HTTP_OK) {
			// reading the response from the server
			InputStreamReader isrObj = new InputStreamReader(connection.getInputStream());
			BufferedReader bf = new BufferedReader(isrObj);
			// to store the response from the servers
			StringBuffer responseStr = new StringBuffer();
			while ((read = bf.readLine()) != null) {
				responseStr.append(read);
			}
			// closing the BufferedReader
			bf.close();
			// disconnecting the connection
			connection.disconnect();
			// print the response
			System.out.println("JSON String Result is: \n" + responseStr.toString());
		} else {
			System.out.println("GET Request did not work");
		}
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

	public static KeyPair generateRSAKeyPair() throws Exception {
		// Generate RSA key pair (2048 bits)
		KeyPairGenerator keyPairGenerator = KeyPairGenerator.getInstance("RSA");
		keyPairGenerator.initialize(8097);
		return keyPairGenerator.generateKeyPair();
	}

	@Test
	public void RSAQueryParamsEncryptionForGetReqQueryParam() throws Exception {

		KeyPair keyPair = generateRSAKeyPair();
		String queryParams = "ajaxid=itemspgroup";

		byte[] encryptedBytes = encryptRSA(queryParams, keyPair.getPublic());

		String encodedEncryptedData = Base64.getEncoder().encodeToString(encryptedBytes);
		byte[] decodedEncryptedData = Base64.getDecoder().decode(encodedEncryptedData);
		String decryptedParams = decryptRSA(decodedEncryptedData, keyPair.getPrivate());

		String read = null;
		String baseURL = "http://10.63.39.201:8181/RayMedi_HQ/commonAjaxJsonServlet.view";
		StringBuffer buffer = new StringBuffer(baseURL.trim());
		String urlstate = buffer.append("?".trim()).append(decryptedParams.trim()).toString();

		System.out.println(urlstate);
		URL url = new URL(urlstate);
		HttpURLConnection connection = (HttpURLConnection) url.openConnection();
		connection.setRequestMethod("GET");
		connection.setRequestProperty("Content-Type", "application/json"); // set userId its a sample here
		connection.addRequestProperty("Cookie", getCookieID());
		int codeResponse = connection.getResponseCode();

		// checking whether the connection has been established or not
		if (codeResponse == HttpURLConnection.HTTP_OK) {
			// reading the response from the server
			InputStreamReader isrObj = new InputStreamReader(connection.getInputStream());
			BufferedReader bf = new BufferedReader(isrObj);
			// to store the response from the servers
			StringBuffer responseStr = new StringBuffer();
			while ((read = bf.readLine()) != null) {
				responseStr.append(read);
			}
			// closing the BufferedReader
			bf.close();
			// disconnecting the connection
			connection.disconnect();
			// print the response
			System.out.println("JSON String Result is: \n" + responseStr.toString());
		} else {
			System.out.println("GET Request did not work");
		}
	}

	@Test
	public void RSAQueryParamsEncryptionForGetReq() throws Exception {

		KeyPair keyPair = generateRSAKeyPair();
		String queryParams = "spType=S&itemName=&outlet=null&area=null&isItemCodeSearch=27";

		byte[] encryptedBytes = encryptRSA(queryParams, keyPair.getPublic());

		String encodedEncryptedData = Base64.getEncoder().encodeToString(encryptedBytes);
		// byte[] decodedEncryptedData =
		// Base64.getDecoder().decode(encodedEncryptedData);
		// String decryptedParams = decryptRSA(decodedEncryptedData,
		// keyPair.getPrivate());

		String read = null;
		String baseURL = "http://10.63.39.201:8181/RayMedi_HQ/rest/trans/priceupdate/get/item-info";

		StringBuffer buffer = new StringBuffer(baseURL.trim());
		buffer.append("?").append(encodedEncryptedData.trim()).toString();

		System.out.println(baseURL);
		URL url = new URL(baseURL);
		HttpURLConnection connection = (HttpURLConnection) url.openConnection();
		connection.setRequestMethod("GET");
		connection.setRequestProperty("Content-Type", "application/json"); // set userId its a sample here
		connection.addRequestProperty("Cookie", getCookieID());
		int codeResponse = connection.getResponseCode();

		// checking whether the connection has been established or not
		if (codeResponse == HttpURLConnection.HTTP_OK) {
			// reading the response from the server
			InputStreamReader isrObj = new InputStreamReader(connection.getInputStream());
			BufferedReader bf = new BufferedReader(isrObj);
			// to store the response from the servers
			StringBuffer responseStr = new StringBuffer();
			while ((read = bf.readLine()) != null) {
				responseStr.append(read);
			}
			// closing the BufferedReader
			bf.close();
			// disconnecting the connection
			connection.disconnect();
			// print the response
			System.out.println("JSON String Result is: \n" + responseStr.toString());
		} else {
			System.out.println("GET Request did not work");
		}
	}

	@Test
	public void RSAQueryParamsEncryptionForGetReq1() throws Exception {

		KeyPair keyPair = generateRSAKeyPair();
		String queryParams = "ajaxid=RetailShopNames";

		byte[] encryptedBytes = encryptRSA(queryParams, keyPair.getPublic());

		String encodedEncryptedData = Base64.getEncoder().encodeToString(encryptedBytes);
		byte[] decodedEncryptedData = Base64.getDecoder().decode(encodedEncryptedData);
		String decryptedParams = decryptRSA(decodedEncryptedData, keyPair.getPrivate());

		String read = null;
		String baseURL = "http://10.63.39.201:8181/RayMedi_HQ/commonAjaxJsonServlet.view";
		StringBuffer buffer = new StringBuffer(baseURL.trim());
		String urlstate = buffer.append("?".trim()).append(decryptedParams.trim()).toString();

		System.out.println(urlstate);
		URL url = new URL(urlstate);
		HttpURLConnection connection = (HttpURLConnection) url.openConnection();
		connection.setRequestMethod("GET");
		connection.setRequestProperty("Content-Type", "application/json"); // set userId its a sample here
		connection.addRequestProperty("Cookie", getCookieID());
		int codeResponse = connection.getResponseCode();

		// checking whether the connection has been established or not
		if (codeResponse == HttpURLConnection.HTTP_OK) {
			// reading the response from the server
			InputStreamReader isrObj = new InputStreamReader(connection.getInputStream());
			BufferedReader bf = new BufferedReader(isrObj);
			// to store the response from the servers
			StringBuffer responseStr = new StringBuffer();
			while ((read = bf.readLine()) != null) {
				responseStr.append(read);
			}
			// closing the BufferedReader
			bf.close();
			// disconnecting the connection
			connection.disconnect();
			// print the response
			System.out.println("JSON String Result is: \n" + responseStr.toString());
		} else {
			System.out.println("GET Request did not work");
		}
	}

	@Test
	public void RSAQueryParamsEncryption1() throws Exception {

		KeyPair keyPair = generateRSAKeyPair();
		String queryParams = "ajaxid=vatarea";

		byte[] encryptedBytes = encryptRSA(queryParams, keyPair.getPublic());

		String encodedEncryptedData = Base64.getEncoder().encodeToString(encryptedBytes);
		byte[] decodedEncryptedData = Base64.getDecoder().decode(encodedEncryptedData);
		String decryptedParams = decryptRSA(decodedEncryptedData, keyPair.getPrivate());

		String read = null;
		String baseURL = "http://10.63.39.201:8181/RayMedi_HQ/commonAjaxJsonServlet.view";
		StringBuffer buffer = new StringBuffer(baseURL.trim());
		String urlstate = buffer.append("?".trim()).append(decryptedParams.trim()).toString();

		System.out.println(urlstate);
		URL url = new URL(urlstate);
		HttpURLConnection connection = (HttpURLConnection) url.openConnection();
		connection.setRequestMethod("GET");
		connection.setRequestProperty("Content-Type", "application/json"); // set userId its a sample here
		connection.addRequestProperty("Cookie", getCookieID());
		int codeResponse = connection.getResponseCode();

		// checking whether the connection has been established or not
		if (codeResponse == HttpURLConnection.HTTP_OK) {
			// reading the response from the server
			InputStreamReader isrObj = new InputStreamReader(connection.getInputStream());
			BufferedReader bf = new BufferedReader(isrObj);
			// to store the response from the servers
			StringBuffer responseStr = new StringBuffer();
			while ((read = bf.readLine()) != null) {
				responseStr.append(read);
			}
			// closing the BufferedReader
			bf.close();
			// disconnecting the connection
			connection.disconnect();
			// print the response
			System.out.println("JSON String Result is: \n" + responseStr.toString());
		} else {
			System.out.println("GET Request did not work");
		}

	}

	@Test
	public void encryptAndDecryptUsingRSAAlgorithm() throws Exception {

		String queryparam = "ajaxid=itemspgroup";
		KeyPair pair = generateRSAKeyPair();
		PublicKey pubkey = pair.getPublic();

		byte[] encryptRSA = encryptRSA(queryparam, pubkey);
		String decryptRSA = decryptRSA(encryptRSA, pair.getPrivate());

		System.out.println(decryptRSA);

		String baseUrl = "http://10.63.39.201:8181/RayMedi_HQ/commonAjaxJsonServlet.view";

		String finalUrl = baseUrl + "?" + decryptRSA;
		System.out.println(finalUrl);
		OkHttpClient client = new OkHttpClient();

		Request request = new Request.Builder().url(finalUrl).addHeader("Cookie", getCookieID()).build();

		// Perform the GET request
		try (Response response = client.newCall(request).execute()) {
			if (response.isSuccessful()) {
				// Print the response body
				String responseBody = response.body().string();
				System.out.println("Response Body: " + responseBody);
			} else {
				System.err.println("Request failed. Response code: " + response.code());
			}
		} catch (IOException e) {
			e.printStackTrace();

		}
	}

	@Test
	public void test() throws UnsupportedEncodingException {

		String encodeval = "%5Bobject%20Object%5D";
		String encodedUrl = Base64.getUrlEncoder().encodeToString(encodeval.getBytes());
		System.out.println(encodedUrl);

		String data = "[Object Object]";

		// Encode the string into Base64
		String encodedData = Base64.getEncoder().encodeToString(data.getBytes());

		String finalUrl = "http://10.63.39.201:8181/RayMedi_HQ/rest/trans/priceupdate/get/listValue?catId=3&catValue="
				+ encodedData;

		OkHttpClient client = new OkHttpClient();

		Request request = new Request.Builder().url(finalUrl).addHeader("Cookie", getCookieID()).build();

		// Perform the GET request
		try (Response response = client.newCall(request).execute()) {
			if (response.isSuccessful()) {
				// Print the response body
				String responseBody = response.body().string();
				System.out.println("Response Body: " + responseBody);
			} else {
				System.err.println("Request failed. Response code: " + response.code());
			}
		} catch (IOException e) {
			e.printStackTrace();

		}

	}

	@Test
	public void saveItemGrouping() throws Exception {

		String filePath = "C:\\Users\\akilan-18633\\Desktop\\WorkSpace\\TESTAUTOMATION\\data\\ItemGrouping.json";

		byte[] fileBytes = Files.readAllBytes(Paths.get(filePath));

		String fileContent = new String(fileBytes, StandardCharsets.UTF_8);

		// Print the content of the file as string
		System.out.println("File content:");
		System.out.println(fileContent);
		KeyPair pair = generateRSAKeyPair();
		PublicKey pubkey = pair.getPublic();

		String reqURL = "http://10.63.39.201:8181/RayMedi_HQ/rest/itemgrouping/saveitemgrouping";
		byte[] encryptRSA = encryptRSA(fileContent, pubkey);
		String decryptRSA = decryptRSA(encryptRSA, pair.getPrivate());

		URL apiUrl = new URL(reqURL);
		HttpURLConnection connection = (HttpURLConnection) apiUrl.openConnection();

		connection.setRequestMethod("POST");
		connection.setRequestProperty("Content-Type", "application/json");
		connection.addRequestProperty("Cookie", getCookieID());

		connection.setDoOutput(true);

		OutputStream osObj = connection.getOutputStream();
		osObj.write(decryptRSA.getBytes());

		osObj.flush();
		osObj.close();
		int respCode = connection.getResponseCode();
		System.out.println("Response from the server is: \n");
		System.out.println("The POST Request Response Code :  " + respCode);
		System.out.println("The POST Request Response Message : " + connection.getResponseMessage());
		if (respCode == HttpURLConnection.HTTP_OK) {

			InputStreamReader irObj = new InputStreamReader(connection.getInputStream());
			BufferedReader br = new BufferedReader(irObj);
			String input = null;
			StringBuffer sb = new StringBuffer();
			while ((input = br.readLine()) != null) {
				sb.append(input);
			}
			br.close();
			connection.disconnect();

			System.out.println(sb.toString());
		} else {
			System.out.println("POST Request did not work.");
		}
	}

	@Test
	public void AESRSAEncryptionAlgorithm() throws NoSuchAlgorithmException, NoSuchPaddingException,
			InvalidKeyException, IllegalBlockSizeException, BadPaddingException {

		KeyPairGenerator rsaKeyGen = KeyPairGenerator.getInstance("RSA");
		rsaKeyGen.initialize(2048);
		KeyPair rsaKeyPair = rsaKeyGen.generateKeyPair();
		PublicKey publicKey = rsaKeyPair.getPublic();
		PrivateKey privateKey = rsaKeyPair.getPrivate();

		// Generate AES key
		KeyGenerator aesKeyGen = KeyGenerator.getInstance("AES");
		aesKeyGen.init(256);
		SecretKey aesKey = aesKeyGen.generateKey();

		String a = "{\r\n" + "    \"productType\": \"K\",\r\n" + "    \"productName\": \"CHOCOLATE ITEM 153\",\r\n"
				+ "    \"productQty\": \"1\",\r\n" + "    \"mappingStatus\": 0,\r\n" + "    \"basicCost\": \"0\",\r\n"
				+ "    \"sellingPrice\": \"0\",\r\n" + "    \"mpCode\": \"1\",\r\n" + "    \"mpItemCode\": \"56\",\r\n"
				+ "    \"mainItems\": [\r\n" + "        {\r\n" + "            \"itemName\": \"ABC345\",\r\n"
				+ "            \"itemCode\": \"111\",\r\n" + "            \"actualItemQty\": 12,\r\n"
				+ "            \"conversionType\": \"\",\r\n" + "            \"conversionUnit\": 0,\r\n"
				+ "            \"itemQty\": 12,\r\n" + "            \"hqConvCode\": \"\"\r\n" + "        }\r\n"
				+ "    ],\r\n" + "    \"replacementItems\": [],\r\n" + "    \"addOnItems\": []\r\n" + "}";

		// Encrypt data with AES
		Cipher aesCipher = Cipher.getInstance("AES");
		aesCipher.init(Cipher.ENCRYPT_MODE, aesKey);
		byte[] dataToEncrypt = a.getBytes();
		byte[] encryptedData = aesCipher.doFinal(dataToEncrypt);

		// Encrypt AES key with RSA
		Cipher rsaCipher = Cipher.getInstance("RSA");
		rsaCipher.init(Cipher.WRAP_MODE, publicKey); // Encrypt
		byte[] encryptedAesKey = rsaCipher.wrap(aesKey); // Convert the AES key into an Encrypted Form using RSA
															// Algorithm.

		// Decrypt AES key with RSA
		rsaCipher.init(Cipher.UNWRAP_MODE, privateKey);
		SecretKey decryptedAesKey = (SecretKey) rsaCipher.unwrap(encryptedAesKey, "AES", Cipher.SECRET_KEY);

		// Decrypt data with AES
		aesCipher.init(Cipher.DECRYPT_MODE, decryptedAesKey);
		byte[] decryptedData = aesCipher.doFinal(encryptedData);

		System.out.println("Decrypted Data: " + new String(decryptedData));
		String url = "http://10.63.39.201:8181/RayMedi_HQ/rest/itemgrouping/saveitemgrouping";

		// Create HTTP client
		try (CloseableHttpClient httpClient = HttpClients.createDefault()) {
			// Create HTTP POST request
			HttpPost httpPost = new HttpPost(url);

			StringEntity stringEntity = new StringEntity(new String(decryptedData));
			stringEntity.setContentType("application/json"); // Set content type if necessary
			httpPost.setEntity(stringEntity);
			httpPost.addHeader("Cookie", getCookieID());

			// Send the request and get the response
			CloseableHttpResponse response = httpClient.execute(httpPost);

			// Get response entity
			HttpEntity responseEntity = response.getEntity();

			if (responseEntity != null) {
				// Convert response entity to string
				String responseString = EntityUtils.toString(responseEntity);

				// Print response
				System.out.println("Response: " + responseString);
			}
		} catch (IOException e) {
			e.printStackTrace();
		}

	}

	@Test
	public void encryptionReqBodyUsingHTTPClient() throws Exception {

		CloseableHttpClient httpClient = HttpClients.createDefault();

		String RequestBody = "{\r\n" + "    \"itemData\": [\r\n" + "        {\r\n"
				+ "            \"itemName\": \"I10\",\r\n" + "            \"itemCode\": \"128\",\r\n"
				+ "            \"isMapped\": \"No\",\r\n" + "            \"itemConvData\": [\r\n"
				+ "                {\r\n" + "                    \"slNo\": \"1\",\r\n"
				+ "                    \"baseQty\": \"12\",\r\n" + "                    \"uomCode\": \"7\",\r\n"
				+ "                    \"convQty\": \"12\",\r\n" + "                    \"convUOM\": \"0\",\r\n"
				+ "                    \"convUnit\": \"1\",\r\n" + "                    \"uomPrice\": \"12\",\r\n"
				+ "                    \"uomTypeCode\": \"5\",\r\n" + "                    \"allowedUom\": \"2\",\r\n"
				+ "                    \"isApplicableOnline\": \"true\",\r\n"
				+ "                    \"symbol\": \"=\",\r\n" + "                    \"convType\": \"UOM\",\r\n"
				+ "                    \"divQty\": \"12\"\r\n" + "                }\r\n" + "            ]\r\n"
				+ "        }\r\n" + "    ],\r\n" + "    \"processtype\": \"Save\",\r\n"
				+ "    \"sender\": \"ItemConversionService\"\r\n" + "}";

		String encodedString = Base64.getEncoder().encodeToString(RequestBody.getBytes());
		// API endpoint URL
		String endpointUrl = "http://10.63.39.201:8181/RayMedi_HQ/rest/trans/itemconversion/save-hq?selectAll=0";

		// Encrypted request body (assume already encrypted)

		byte[] decodedBytes = Base64.getDecoder().decode(encodedString);
		String decodedString = new String(decodedBytes);
		// Create HttpPost request
		HttpPost httpPost = new HttpPost(endpointUrl);

		// Set headers
		httpPost.setHeader("Content-Type", "application/json");
		httpPost.setHeader("Cookie", getCookieID());

		// Set encrypted request body
		StringEntity entity = new StringEntity(decodedString);
		httpPost.setEntity(entity);

		// Execute the request
		org.apache.http.HttpResponse response = httpClient.execute(httpPost);

		// Handle response
		HttpEntity responseEntity = response.getEntity();
		if (responseEntity != null) {
			String responseString = EntityUtils.toString(responseEntity);
			System.out.println("Response from server:");
			System.out.println(responseString);
		}
	}

	@Test
	public void ReqBodyUsingEncryption() throws Exception {

		CloseableHttpClient httpClient = HttpClients.createDefault();

		String RequestBody = "{\r\n" + "    \"ofilter\": \"101\",\r\n" + "    \"itemList\": [\r\n" + "        \"2\"\r\n"
				+ "    ]\r\n" + "}";

		String encodedString = Base64.getEncoder().encodeToString(RequestBody.getBytes());
		// API endpoint URL
		String endpointUrl = "http://10.63.39.201:8181/RayMedi_HQ/rest/trans/itemconversion/get/conv-info-bulk";

		// Encrypted request body (assume already encrypted)

		byte[] decodedBytes = Base64.getDecoder().decode(encodedString);
		String decodedString = new String(decodedBytes);
		// Create HttpPost request
		HttpPost httpPost = new HttpPost(endpointUrl);

		// Set headers
		httpPost.setHeader("Content-Type", "application/json");
		httpPost.setHeader("Cookie", getCookieID());

		// Set encrypted request body
		StringEntity entity = new StringEntity(decodedString);
		httpPost.setEntity(entity);

		// Execute the request
		org.apache.http.HttpResponse response = httpClient.execute(httpPost);

		// Handle response
		HttpEntity responseEntity = response.getEntity();
		if (responseEntity != null) {
			String responseString = EntityUtils.toString(responseEntity);
			System.out.println("Response from server:");
			System.out.println(responseString);
		}
	}

	@Test
	public void getItemListForConvPriceBulkUpdate() throws ClientProtocolException, IOException {

		CloseableHttpClient httpClient = HttpClients.createDefault();

		String RequestBody = "{\r\n" + "    \"searchString\": \"\"\r\n" + "}";

		String encodedString = Base64.getEncoder().encodeToString(RequestBody.getBytes());
		// API endpoint URL
		String endpointUrl = "http://10.63.39.201:8181/RayMedi_HQ/rest/trans/itemconversion/getItemList";

		// Encrypted request body (assume already encrypted)

		byte[] decodedBytes = Base64.getDecoder().decode(encodedString);
		String decodedString = new String(decodedBytes);
		// Create HttpPost request
		HttpPost httpPost = new HttpPost(endpointUrl);

		// Set headers
		httpPost.setHeader("Content-Type", "application/json");
		httpPost.setHeader("Cookie", getCookieID());

		// Set encrypted request body
		StringEntity entity = new StringEntity(decodedString);
		httpPost.setEntity(entity);

		// Execute the request
		org.apache.http.HttpResponse response = httpClient.execute(httpPost);

		// Handle response
		HttpEntity responseEntity = response.getEntity();
		if (responseEntity != null) {
			String responseString = EntityUtils.toString(responseEntity);
			System.out.println("Response from server:");
			System.out.println(responseString);
		}

	}

	@Test
	public void convBulkUpdate() throws Exception {

		SecretKey secretKey = generateAESKey();
		byte[] iv = generateIV();

		String a = "{\r\n" + "    \"ofilter\": \"101\",\r\n" + "    \"itemConvMastBulkModels\": [\r\n" + "        {\r\n"
				+ "            \"outletId\": 101,\r\n" + "            \"referenceOutletId\": 0,\r\n"
				+ "            \"outletName\": \"ARUN SUPERMARKET\",\r\n" + "            \"itemName\": \"HAMAAM\",\r\n"
				+ "            \"itemCode\": \"1\",\r\n" + "            \"convBaseName\": \"KG\",\r\n"
				+ "            \"convCode\": \"1\",\r\n" + "            \"uomPrice\": 123,\r\n"
				+ "            \"uomOnlinePrice\": 234\r\n" + "        }\r\n" + "    ]\r\n" + "}";
		String encryptedParams = encryption(a, secretKey, iv);
		// System.out.println(encryptedParams);
		String baseUrl = "http://10.63.39.201:8181/RayMedi_HQ/rest/trans/itemconversion/post/conv-info-bulk";

		// String fullURL1 = baseUrl + "?" + encryptedParams;

		// System.out.println(fullURL1);
		String decryptedParams = decryption(encryptedParams, secretKey, iv);
		System.out.println("Decrypted Parameters: " + decryptedParams);
		// String fullURL1 = baseUrl + "?" + decryptedParams;
		URL urlForGetReq = new URL(baseUrl);

		HttpURLConnection connection = (HttpURLConnection) urlForGetReq.openConnection();
		connection.setRequestMethod("POST");
		connection.setRequestProperty("Cookie", getCookieID()); // set userId its
		connection.setDoOutput(true); // a sample here
		connection.addRequestProperty("Content-Type", "application/json");
		OutputStream osObj = connection.getOutputStream();
		osObj.write(decryptedParams.getBytes());

		// closing the output stream
		osObj.flush();
		osObj.close();
		int respCode = connection.getResponseCode();
		System.out.println("Response from the server is: \n");
		System.out.println("The POST Request Response Code :  " + respCode);
		System.out.println("The POST Request Response Message : " + connection.getResponseMessage());
		if (respCode == HttpURLConnection.HTTP_OK) {

			InputStreamReader irObj = new InputStreamReader(connection.getInputStream());
			BufferedReader br = new BufferedReader(irObj);
			String input = null;
			StringBuffer sb = new StringBuffer();
			while ((input = br.readLine()) != null) {
				sb.append(input);
			}
			br.close();
			connection.disconnect();
			// printing the response
			System.out.println(sb.toString());
		} else {
			// connection was not successful
			System.out.println("POST Request did not work.");
		}
	}

	@Test
	public void convDetailsOutletProcessing() throws Exception {

		SecretKey secretKey = generateAESKey();
		byte[] iv = generateIV();

		String a = "";

		String encryptedParams = encryption(a, secretKey, iv);
		String BASEURL = "http://10.63.39.201:8181/RayMedi_HQ/rest/fl/syncitemconv";
		String decryptedParams = decryption(encryptedParams, secretKey, iv);
		System.out.println("Decrypted Parameters: " + decryptedParams);
		// String fullURL1 = baseUrl + "?" + decryptedParams;

		URL apiUrl = new URL(BASEURL);
		HttpURLConnection connection = (HttpURLConnection) apiUrl.openConnection();
		String read = null;
		// Set request method and headers
		connection.setRequestMethod("POST");
		connection.setRequestProperty("Content-Type", "application/json");
		connection.addRequestProperty("Cookie", getCookieID());

		// Enable output and send key in request body
		connection.setDoOutput(true);
		try (OutputStream os = connection.getOutputStream()) {
			byte[] input = decryptedParams.getBytes("utf-8");
			os.write(input, 0, input.length);
		}

		// Get response
		int responseCode = connection.getResponseCode();
		System.out.println("Response Code: " + responseCode);
		if (responseCode == HttpURLConnection.HTTP_OK) {
			// reading the response from the server
			InputStreamReader isrObj = new InputStreamReader(connection.getInputStream());
			BufferedReader bf = new BufferedReader(isrObj);
			// to store the response from the servers
			StringBuffer responseStr = new StringBuffer();
			while ((read = bf.readLine()) != null) {
				responseStr.append(read);
			}
			// closing the BufferedReader
			bf.close();
			// disconnecting the connection
			connection.disconnect();
			// print the response
			System.out.println("JSON String Result is: \n" + responseStr.toString());
		} else {
			System.out.println("GET Request did not work");
		}

	}
	
	
	}


