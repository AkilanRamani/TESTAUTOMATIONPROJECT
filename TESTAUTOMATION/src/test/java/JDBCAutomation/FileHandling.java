package JDBCAutomation;

import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.CharArrayReader;
import java.io.CharArrayWriter;
import java.io.Console;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.File;
import java.io.FileDescriptor;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.FilePermission;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.FilterReader;
import java.io.FilterWriter;
import java.io.IOException;
import java.io.InputStreamReader;

import java.io.OutputStreamWriter;
import java.io.PipedReader;
import java.io.PipedWriter;
import java.io.PrintStream;
import java.io.PrintWriter;
import java.io.PushbackInputStream;
import java.io.PushbackReader;
import java.io.RandomAccessFile;
import java.io.Reader;
import java.io.SequenceInputStream;

import java.io.StringReader;
import java.io.StringWriter;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.security.PermissionCollection;
import java.security.Permissions;

import java.util.Enumeration;
import java.util.Scanner;

import java.util.Vector;
import java.util.zip.ZipEntry;
import java.util.zip.ZipOutputStream;
import java.io.Writer;

import org.apache.commons.lang3.RandomStringUtils;
import org.json.JSONArray;
import org.json.JSONObject;
import org.testng.annotations.Test;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.node.ObjectNode;

import io.restassured.RestAssured;
import io.restassured.response.Response;

public class FileHandling {
	FileInputStream fis = null;
	StringBuilder sb = new StringBuilder();
	String fileContent = null;
	String responsecontent = null;

	public String getAuth() {

		return "JSESSIONID=C51E8FAE9255DD70C1F910DCB48DFED1.jvm1;";
	}

	@Test
	public void writedataAndReadOnToTheFile() {
		try {
			// Create a FileInputStream to read the file
			fis = new FileInputStream("C:\\Users\\akilan-18633\\Desktop\\WorkSpace\\TESTAUTOMATION\\data\\input.json");

			// Create a byte array buffer
			byte[] buffer = new byte[1024];
			int bytesRead;

			// Read the file into the buffer
			while ((bytesRead = fis.read(buffer)) != -1) {
				// Convert the bytes read into a String and append to StringBuilder
				sb.append(new String(buffer, 0, bytesRead));
			}

			// Convert the StringBuilder content to a String
			fileContent = sb.toString();
			System.out.println("File Content:");
			System.out.println(fileContent);

		} catch (IOException e) {
			e.printStackTrace();
		} finally {
			try {
				// Close the FileInputStream
				if (fis != null) {
					fis.close();
				}
			} catch (IOException ex) {
				ex.printStackTrace();
			}
		}

		RestAssured.baseURI = "http://10.63.39.201:8181/RayMedi_HQ";

		// Send POST request
		Response response = RestAssured.given().header("Content-Type", "application/json").header("Cookie", getAuth())
				.body(fileContent).when().post("/rest/markupDown/loadPriceLevelData").then()

				.extract().response();

		// Print response
		System.out.println("Response Body:");
		responsecontent = response.getBody().asString();
		try (FileOutputStream fos = new FileOutputStream(
				"C:\\Users\\akilan-18633\\Desktop\\WorkSpace\\TESTAUTOMATION\\data\\priceleveldataresponse.json")) {
			// Convert the string into bytes and write to the file
			fos.write(responsecontent.getBytes());
			System.out.println("Data has been written to the file.");
		} catch (IOException e) {
			e.printStackTrace();
		}

	}

	@Test
	public void BufferedOutputStreamExample() {

		String filePath = "C:\\Users\\akilan-18633\\Desktop\\WorkSpace\\TESTAUTOMATION\\data\\savepricelevel.json";

		try (FileInputStream fis = new FileInputStream(filePath)) {

			// Determine the file size to create an appropriate byte array
			int fileSize = fis.available();
			System.out.println(fileSize);
			byte[] data = new byte[fileSize];

			// Read the data into the byte array
			int bytesRead = fis.read(data);
			System.out.println(bytesRead);
			// Convert the byte array to a String
			fileContent = new String(data, 0, bytesRead);

			System.out.println("File content:");
			System.out.println(fileContent);

		} catch (IOException e) {
			e.printStackTrace();
		}

		RestAssured.baseURI = "http://10.63.39.201:8181/RayMedi_HQ";

		// Send POST request
		Response response = RestAssured.given().header("Content-Type", "application/json").header("Cookie", getAuth())
				.body(fileContent).when().post("/rest/markupDown/savePriceLevelData").then()

				.extract().response();

		// Print response
		System.out.println("Response Body:");
		responsecontent = response.getBody().asString();
		try (FileOutputStream fos = new FileOutputStream(
				"C:\\Users\\akilan-18633\\Desktop\\WorkSpace\\TESTAUTOMATION\\data\\savepricelevelres.json");
				BufferedOutputStream bos = new BufferedOutputStream(fos)) {

			byte[] bytes = responsecontent.getBytes();

			bos.write(bytes);

			bos.flush();

			System.out.println("Data has been written to the file successfully.");

		} catch (IOException e) {
			e.printStackTrace();
		}

	}

	@Test
	public void FileToStringExample() {
		String filePath = "C:\\Users\\akilan-18633\\Desktop\\WorkSpace\\TESTAUTOMATION\\data\\savepricelevel.json";

		File file = new File(filePath);

		// Convert the file content into a string
		try {
			// Get the file path
			Path filepath = Paths.get(file.getAbsolutePath());

			// Read all bytes from the file and convert them to a string
			String fileContent = Files.readString(filepath);
			System.out.println(fileContent.length());

			// Print the file content
			System.out.println("File content:");
			System.out.println(fileContent);

			int a = fileContent.length();
			System.out.println(a);

			if (a != 0 && fileContent != null) {
				RestAssured.baseURI = "http://10.63.39.201:8181/RayMedi_HQ";

				// Send POST request
				Response response = RestAssured.given().header("Content-Type", "application/json")
						.header("Cookie", getAuth()).body(fileContent).when()
						.post("/rest/markupDown/savePriceLevelData").then()

						.extract().response();

				// Print response
				System.out.println("Response Body:");
				responsecontent = response.getBody().asString();
				try (FileOutputStream fos = new FileOutputStream(
						"C:\\Users\\akilan-18633\\Desktop\\WorkSpace\\TESTAUTOMATION\\data\\savepricedata.json");
						BufferedOutputStream bos = new BufferedOutputStream(fos)) {

					byte[] bytes = responsecontent.getBytes();

					bos.write(bytes);

					bos.flush();

					System.out.println("Data has been written to the file successfully.");

				} catch (IOException e) {
					e.printStackTrace();
				}

			}

			else {

				System.out.println("The Content of the File is Empty and therefore it consists of Null Data");
			}

		} catch (IOException e) {
			e.printStackTrace();
		}

	}

	@Test
	public void BufferedInputStreamExample() {
		String filePath = "C:\\Users\\akilan-18633\\Desktop\\WorkSpace\\TESTAUTOMATION\\data\\csitems.json";

		// Using try-with-resources to ensure the stream is closed automatically
		try (FileInputStream fis = new FileInputStream(filePath);
				BufferedInputStream bis = new BufferedInputStream(fis)) {
			byte[] buffer = new byte[1024]; // Buffer size of 1KB
			int bytesRead;

			while ((bytesRead = bis.read(buffer)) != -1) {
				fileContent = new String(buffer, 0, bytesRead);
				System.out.println(fileContent);

			}

		} catch (IOException e) {
			e.printStackTrace();
		}

		RestAssured.baseURI = "http://10.63.39.201:8181/RayMedi_HQ";

		// Send POST request
		Response response = RestAssured.given().header("Content-Type", "application/json").header("Cookie", getAuth())
				.body(fileContent).when().post("/rest/trans/priceupdate/get/cs-items").then()

				.extract().response();

		// Print response
		System.out.println("Response Body:");
		responsecontent = response.getBody().asString();
		System.out.println(responsecontent);
		try (FileOutputStream fos = new FileOutputStream(
				"C:\\Users\\akilan-18633\\Desktop\\WorkSpace\\TESTAUTOMATION\\data\\sendpriceres.json");
				BufferedOutputStream bos = new BufferedOutputStream(fos)) {

			byte[] bytes = responsecontent.getBytes();

			bos.write(bytes);

			bos.flush();

			System.out.println("Data has been written to the file successfully.");

		} catch (IOException e) {
			e.printStackTrace();
		}

	}

	@Test
	public void SequenceInputStreamExample() throws IOException {

		String[] filePaths = {
				"C:\\Users\\akilan-18633\\Desktop\\WorkSpace\\TESTAUTOMATION\\data\\savechangeselling.json" };
		fileContent = readMultipleFilesToString(filePaths);

		RestAssured.baseURI = "http://10.63.39.201:8181/RayMedi_HQ";

		// Send POST request
		Response response = RestAssured.given().header("Content-Type", "application/json").header("Cookie", getAuth())
				.body(fileContent).when().post("/rest/trans/priceupdate/save").then()

				.extract().response();

		// Print response
		System.out.println("Response Body:");
		responsecontent = response.getBody().asString();
		System.out.println(responsecontent);
		try (FileOutputStream fos = new FileOutputStream(
				"C:\\Users\\akilan-18633\\Desktop\\WorkSpace\\TESTAUTOMATION\\data\\savecsdata.json");
				BufferedOutputStream bos = new BufferedOutputStream(fos)) {

			byte[] bytes = responsecontent.getBytes();

			bos.write(bytes);

			bos.flush();

			System.out.println("Data has been written to the file successfully.");

		}
	}

	@Test
	public void SequenceInputStreamExample1() throws FileNotFoundException, IOException {

		// Create FileInputStreams for each file
		FileInputStream fis1 = new FileInputStream(
				"C:\\Users\\akilan-18633\\Desktop\\WorkSpace\\TESTAUTOMATION\\data\\savechangeselling.json");

		Vector<FileInputStream> streams = new Vector<>();
		streams.add(fis1);

		// Create an Enumeration of the InputStreams
		Enumeration<FileInputStream> e = streams.elements();

		// Use the Enumeration constructor of SequenceInputStream
		try (SequenceInputStream sis = new SequenceInputStream(e)) {
			byte[] buffer = new byte[1024];
			int bytesRead;

			while ((bytesRead = sis.read(buffer)) != -1) {
				fileContent = new String(buffer, 0, bytesRead);

			}
		}

		RestAssured.baseURI = "http://10.63.39.201:8181/RayMedi_HQ";

		// Send POST request
		Response response = RestAssured.given().header("Content-Type", "application/json").header("Cookie", getAuth())
				.body(fileContent).when().post("/rest/trans/priceupdate/save").then()

				.extract().response();

		// Print response
		System.out.println("Response Body:");
		responsecontent = response.getBody().asString();
		System.out.println(responsecontent);
		try (FileOutputStream fos = new FileOutputStream(
				"C:\\Users\\akilan-18633\\Desktop\\WorkSpace\\TESTAUTOMATION\\data\\savedataresponse.json");
				BufferedOutputStream bos = new BufferedOutputStream(fos)) {

			byte[] bytes = responsecontent.getBytes();

			bos.write(bytes);

			bos.flush();

			System.out.println("Data has been written to the file successfully.");

		}

	}

	public static String readMultipleFilesToString(String[] filePaths) throws IOException {
		Vector<FileInputStream> streams = new Vector<>();

		try {
			// Add each FileInputStream to the vector
			for (String filePath : filePaths) {
				streams.add(new FileInputStream(filePath));
			}

			// Create an Enumeration from the vector
			Enumeration<FileInputStream> e = streams.elements();

			// Create a SequenceInputStream from the Enumeration
			try (SequenceInputStream sis = new SequenceInputStream(e)) {
				StringBuilder content = new StringBuilder();
				int data;

				// Read the data from SequenceInputStream and append to StringBuilder
				while ((data = sis.read()) != -1) {
					content.append((char) data);
				}

				// Return the complete string
				return content.toString();
			}
		} finally {
			// Ensure all streams are closed
			for (FileInputStream fis : streams) {
				fis.close();
			}
		}

	}

	@Test
	public void ByteArrayOutputStreamToFileExample() {
		try {
			// Create a FileInputStream to read the file
			fis = new FileInputStream(
					"C:\\Users\\akilan-18633\\Desktop\\WorkSpace\\TESTAUTOMATION\\data\\priceItemsData.json");

			// Create a byte array buffer
			byte[] buffer = new byte[1024];
			int bytesRead;

			// Read the file into the buffer
			while ((bytesRead = fis.read(buffer)) != -1) {
				// Convert the bytes read into a String and append to StringBuilder
				sb.append(new String(buffer, 0, bytesRead));
			}

			// Convert the StringBuilder content to a String
			fileContent = sb.toString();
			System.out.println("File Content:");
			System.out.println(fileContent);

		} catch (IOException e) {
			e.printStackTrace();
		} finally {
			try {
				// Close the FileInputStream
				if (fis != null) {
					fis.close();
				}
			} catch (IOException ex) {
				ex.printStackTrace();
			}
		}

		RestAssured.baseURI = "http://10.63.39.201:8181/RayMedi_HQ";

		// Send POST request
		Response response = RestAssured.given().header("Content-Type", "application/json").header("Cookie", getAuth())
				.body(fileContent).when().post("/rest/trans/supplier-price-master/items").then()

				.extract().response();

		// Print response
		System.out.println("Response Body:");
		responsecontent = response.getBody().asString();
		// System.out.println(responsecontent);
		byte[] responseData = response.asByteArray();

		// Step 3: Use ByteArrayOutputStream to write response data
		try (ByteArrayOutputStream baos = new ByteArrayOutputStream()) {
			// Write the response data to ByteArrayOutputStream
			baos.write(responseData);

			// Convert the ByteArrayOutputStream to a byte array (if needed)
			byte[] byteArray = baos.toByteArray();

			String combinedContent = new String(byteArray);
			System.out.println("Combined Content:\n" + combinedContent);

			// Step 4: Write the ByteArrayOutputStream data to a file
			try (FileOutputStream fos = new FileOutputStream(
					"C:\\Users\\akilan-18633\\Desktop\\WorkSpace\\TESTAUTOMATION\\data\\spitemsloading.json")) {
				fos.write(byteArray);
				System.out.println("Response data has been written to spitemsloading json file");
			}

		} catch (IOException e) {
			e.printStackTrace();
		}

	}

	@Test
	public void ByteArrayOutputStreamExample() throws IOException {

		try {
			// Create a FileInputStream to read the file
			fis = new FileInputStream(
					"C:\\Users\\akilan-18633\\Desktop\\WorkSpace\\TESTAUTOMATION\\data\\priceItemsData.json");

			// Create a byte array buffer
			byte[] buffer = new byte[1024];
			int bytesRead;

			// Read the file into the buffer
			while ((bytesRead = fis.read(buffer)) != -1) {
				// Convert the bytes read into a String and append to StringBuilder
				sb.append(new String(buffer, 0, bytesRead));
			}

			// Convert the StringBuilder content to a String
			fileContent = sb.toString();
			System.out.println("File Content:");
			// System.out.println(fileContent);

		} catch (IOException e) {
			e.printStackTrace();
		} finally {
			try {
				// Close the FileInputStream
				if (fis != null) {
					fis.close();
				}
			} catch (IOException ex) {
				ex.printStackTrace();
			}
		}

		RestAssured.baseURI = "http://10.63.39.201:8181/RayMedi_HQ";

		// Send POST request
		Response response = RestAssured.given().header("Content-Type", "application/json").header("Cookie", getAuth())
				.body(fileContent).when().post("/rest/trans/supplier-price-master/items").then()

				.extract().response();

		// Print response
		System.out.println("Response Body:");
		responsecontent = response.getBody().asString();
		// System.out.println(responsecontent);
		FileOutputStream fout1 = new FileOutputStream(
				"C:\\Users\\akilan-18633\\Desktop\\WorkSpace\\TESTAUTOMATION\\data\\filedataresponse1.json");
		FileOutputStream fout2 = new FileOutputStream(
				"C:\\Users\\akilan-18633\\Desktop\\WorkSpace\\TESTAUTOMATION\\data\\filedataresponse2.json");

		ByteArrayOutputStream bout = new ByteArrayOutputStream();

		bout.write(responsecontent.getBytes());

		// Write the contents of ByteArrayOutputStream to both files
		bout.writeTo(fout1);
		bout.writeTo(fout2);

		// Flush the ByteArrayOutputStream
		bout.flush();

		bout.close(); // This has no effect

		// Print success message
		System.out.println("Success...");
	}

	@Test
	public void ByteArrayInputStreamExample() throws IOException {
		String filePath = "C:\\Users\\akilan-18633\\Desktop\\WorkSpace\\TESTAUTOMATION\\data\\offerheader.json";

		// Create a FileInputStream
		FileInputStream fileInputStream = null;
		StringBuffer stringBuffer = new StringBuffer();

		try {
			fileInputStream = new FileInputStream(filePath);
			int content;

			// Read the file content byte by byte
			while ((content = fileInputStream.read()) != -1) {
				// Convert the byte to a character and append it to the StringBuffer
				stringBuffer.append((char) content);
			}

			// Convert StringBuffer to String
			fileContent = stringBuffer.toString();

		} catch (IOException e) {
			e.printStackTrace();
		} finally {
			// Close the FileInputStream
			try {
				if (fileInputStream != null) {
					fileInputStream.close();
				}
			} catch (IOException e) {
				e.printStackTrace();
			}
		}

		// Convert the file content to a byte array
		byte[] data = fileContent.getBytes();

		// Creating a ByteArrayInputStream with the byte array
		ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(data);
		System.out.println("Bytes available in ByteArrayInputStream: " + byteArrayInputStream.available());

		// Reading data from the ByteArrayInputStream
		StringBuilder sb = new StringBuilder();
		int bytesRead;

		// Using a buffer to read data
		byte[] buffer = new byte[1024];

		while ((bytesRead = byteArrayInputStream.read(buffer)) != -1) {
			// Convert the bytes read into a string and append to StringBuilder
			sb.append(new String(buffer, 0, bytesRead));
		}

		fileContent = sb.toString();
		System.out.println("File Content: " + fileContent);

		RestAssured.baseURI = "http://10.63.39.201:8181/RayMedi_HQ";

		// Send POST request
		Response response = RestAssured.given().header("Content-Type", "application/json").header("Cookie", getAuth())
				.body(fileContent).when().post("/rest/offer").then()

				.extract().response();

		// Print response
		System.out.println("Response Body:");
		responsecontent = response.getBody().asString();
		System.out.println(responsecontent);
		try (FileOutputStream fos = new FileOutputStream(
				"C:\\Users\\akilan-18633\\Desktop\\WorkSpace\\TESTAUTOMATION\\data\\offerheadercreation.json");
				BufferedOutputStream bos = new BufferedOutputStream(fos)) {

			byte[] bytes = responsecontent.getBytes();

			bos.write(bytes);

			bos.flush();

			System.out.println("Data has been written to the file successfully.");

		} catch (IOException e) {
			e.printStackTrace();
		}
	}

	@Test
	public void DataInputStreamOutPutStreamExample() throws IOException {

		String filePath = "C:\\Users\\akilan-18633\\Desktop\\WorkSpace\\TESTAUTOMATION\\data\\flatofferrequest.json";

		FileInputStream fis = new FileInputStream(filePath);
		try (DataInputStream dis = new DataInputStream(fis)) {
			int avail = dis.available();
			byte[] ary = new byte[avail];
			dis.read(ary);
			StringBuffer stringBuffer = new StringBuffer();
			for (byte bt : ary) {
				char k = (char) bt;

				stringBuffer.append(k);

			}
			fileContent = stringBuffer.toString();
		}
		System.out.println("File Content:");
		System.out.println(fileContent);

		RestAssured.baseURI = "http://10.63.39.201:8181/RayMedi_HQ";

		// Send POST request
		Response response = RestAssured.given().header("Content-Type", "application/json").header("Cookie", getAuth())
				.body(fileContent).when().post("/rest/hq/filter/flatoffer").then()

				.extract().response();

		// Print response
		System.out.println("Response Body:");
		responsecontent = response.getBody().asString();
		System.out.println(responsecontent);

		try (FileOutputStream fos = new FileOutputStream(
				"C:\\Users\\akilan-18633\\Desktop\\WorkSpace\\TESTAUTOMATION\\data\\flatofferfilterresponse.json");
				DataOutputStream dos = new DataOutputStream(fos)) {

			dos.writeBytes(responsecontent);
			dos.flush();

		} catch (IOException e) {
			e.printStackTrace();
		}

	}

	@Test
	public void FilterExample() throws IOException {

		File inputFile = new File(
				"C:\\Users\\akilan-18633\\Desktop\\WorkSpace\\TESTAUTOMATION\\data\\filterIdData.json");

		// Read the content of the input file
		try (FileInputStream fileInputStream = new FileInputStream(inputFile);
				BufferedInputStream bufferedInputStream = new BufferedInputStream(fileInputStream)) {

			int k;
			while ((k = bufferedInputStream.read()) != -1) {
				sb.append((char) k);
			}
			fileContent = sb.toString();
			System.out.println("File Content Read Successfully.");

		} catch (IOException e) {
			e.printStackTrace();
		}

		// RestAssured configuration
		RestAssured.baseURI = "http://10.63.39.201:8181/RayMedi_HQ";

		// Send POST request
		Response response = RestAssured.given().header("Content-Type", "application/json").header("Cookie", getAuth())
				.body(fileContent).when().post("/rest/offer/125/filter").then().extract().response();

		// Print and write the response to a file
		String responseContent = response.getBody().asString();
		System.out.println("Response Body:");
		System.out.println(responseContent);

		File outputFile = new File(
				"C:\\Users\\akilan-18633\\Desktop\\WorkSpace\\TESTAUTOMATION\\data\\filteridresponse.json");

		try (FileOutputStream fileOutputStream = new FileOutputStream(outputFile);
				BufferedOutputStream bufferedOutputStream = new BufferedOutputStream(fileOutputStream)) {

			byte[] b = responseContent.getBytes();
			bufferedOutputStream.write(b);
			bufferedOutputStream.flush(); // Ensure all data is written to the file
			System.out.println("Response Written to File Successfully.");

		} catch (IOException e) {
			e.printStackTrace();
		}
	}

	@Test
	public void consoleDataRead() {

		String newValue = null;
		ObjectNode objectNode = null;
		Console console = System.console();

		if (console != null) {
			// Use Console if available
			newValue = console.readLine("Enter the value for the JSON field: ");
		} else {
			try (// Fallback to Scanner if Console is not available
					Scanner scanner = new Scanner(System.in)) {
				System.out.print("Enter the value for the JSON field: ");
				newValue = scanner.nextLine();
			}
		}

		File jsonFile = new File("C:\\Users\\akilan-18633\\Desktop\\WorkSpace\\TESTAUTOMATION\\data\\offerheader.json");

		try {
			// Read JSON file
			ObjectMapper objectMapper = new ObjectMapper();
			JsonNode rootNode = objectMapper.readTree(new FileInputStream(jsonFile));

			// Modify JSON field
			if (rootNode.isObject()) {
				objectNode = (ObjectNode) rootNode;
				objectNode.put("offerName", newValue); // Replace "fieldName" with your actual JSON field name
			}

			// Write modified JSON back to the file
			try (FileOutputStream outputStream = new FileOutputStream(jsonFile)) {
				objectMapper.writerWithDefaultPrettyPrinter().writeValue(outputStream, objectNode);
			}

			System.out.println("Updated JSON successfully.");

		} catch (IOException e) {
			e.printStackTrace();
		}

		try {
			// Create a FileInputStream to read the file
			fis = new FileInputStream(
					"C:\\Users\\akilan-18633\\Desktop\\WorkSpace\\TESTAUTOMATION\\data\\offerheader.json");

			// Create a byte array buffer
			byte[] buffer = new byte[1024];
			int bytesRead;

			// Read the file into the buffer
			while ((bytesRead = fis.read(buffer)) != -1) {
				// Convert the bytes read into a String and append to StringBuilder
				sb.append(new String(buffer, 0, bytesRead));
			}

			// Convert the StringBuilder content to a String
			fileContent = sb.toString();
			System.out.println("File Content:");
			System.out.println(fileContent);

		} catch (IOException e) {
			e.printStackTrace();
		} finally {
			try {
				// Close the FileInputStream
				if (fis != null) {
					fis.close();
				}
			} catch (IOException ex) {
				ex.printStackTrace();
			}
		}

		RestAssured.baseURI = "http://10.63.39.201:8181/RayMedi_HQ";

		// Send POST request
		Response response = RestAssured.given().header("Content-Type", "application/json").header("Cookie", getAuth())
				.body(fileContent).when().post("/rest/offer").then()

				.extract().response();

		// Print response
		System.out.println("Response Body:");
		responsecontent = response.getBody().asString();
		try (FileOutputStream fos = new FileOutputStream(
				"C:\\Users\\akilan-18633\\Desktop\\WorkSpace\\TESTAUTOMATION\\data\\offerheadercreatio.json")) {
			// Convert the string into bytes and write to the file
			fos.write(responsecontent.getBytes());
			System.out.println("Data has been written to the file.");
		} catch (IOException e) {
			e.printStackTrace();
		}

	}

	@Test
	public void FileReaderExample() {

		String filePath = "C:\\Users\\akilan-18633\\Desktop\\WorkSpace\\TESTAUTOMATION\\data\\saveOfferReqBody.json"; // Replace

		try (FileReader reader = new FileReader(filePath)) {
			int character;

			// Read characters one by one until the end of the file
			while ((character = reader.read()) != -1) {
				char ch = (char) character;
				sb.append(ch);
			}
			fileContent = sb.toString();
			System.out.println(fileContent);
		} catch (IOException e) {
			e.printStackTrace();
		}
		RestAssured.baseURI = "http://10.63.39.201:8181/RayMedi_HQ";

		// Send POST request
		Response response = RestAssured.given().header("Content-Type", "application/json").header("Cookie", getAuth())
				.body(fileContent).when().post("/rest/offer/save").then()

				.extract().response();

		// Print response
		System.out.println("Response Body:");
		responsecontent = response.getBody().asString();
		System.out.println(responsecontent);
		try {
			Writer w = new FileWriter(
					"C:\\Users\\akilan-18633\\Desktop\\WorkSpace\\TESTAUTOMATION\\data\\offersaveResponseBody.json");

			w.write(responsecontent);
			w.close();
			System.out.println("Done");
		} catch (IOException e) {
			e.printStackTrace();
		}
	}

	@Test
	public void fileWriterAndReader() {

		String filePath = "C:\\Users\\akilan-18633\\Desktop\\WorkSpace\\TESTAUTOMATION\\data\\recallofferrequest.json"; // Replace

		try (FileReader reader = new FileReader(filePath)) {
			int character;

			// Read characters one by one until the end of the file
			while ((character = reader.read()) != -1) {
				char ch = (char) character;
				sb.append(ch);
			}
			fileContent = sb.toString();
		} catch (IOException e) {
			e.printStackTrace();
		}
		RestAssured.baseURI = "http://10.63.39.201:8181/RayMedi_HQ";

		// Send POST request
		Response response = RestAssured.given().header("Content-Type", "application/json").header("Cookie", getAuth())
				.body(fileContent).when().post("/rest/offer/64/saveasnewoffer").then()

				.extract().response();

		// Print response
		System.out.println("Response Body:");
		responsecontent = response.getBody().asString();
		System.out.println(responsecontent);

		try {
			FileWriter fw = new FileWriter(
					"C:\\Users\\akilan-18633\\Desktop\\WorkSpace\\TESTAUTOMATION\\data\\recallofferresponse.json");
			fw.write(responsecontent);
			fw.close();
		} catch (Exception e) {
			System.out.println(e);
		}
		System.out.println("Success...");
	}

	@Test
	public void BufferedReaderAndWriterExample() {

		String filePath = "C:\\Users\\akilan-18633\\Desktop\\WorkSpace\\TESTAUTOMATION\\data\\offerbulkupdaterequest.json"; // Path
																															// to
																															// your
																															// file

		try (BufferedReader reader = new BufferedReader(new FileReader(filePath))) {
			String line;
			StringBuilder contentBuilder = new StringBuilder();
			// Reading lines until the end of the file
			while ((line = reader.readLine()) != null) {
				contentBuilder.append(line).append(System.lineSeparator());
			}
			fileContent = contentBuilder.toString();
		} catch (IOException e) {
			e.printStackTrace();
		}

		RestAssured.baseURI = "http://10.63.39.201:8181/RayMedi_HQ";

		Response response = RestAssured.given().header("Content-Type", "application/json").header("Cookie", getAuth()) // Assuming
																														// getAuth()
																														// returns
																														// a
																														// valid
																														// cookie
																														// string
				.body(fileContent).when().post("/rest/bulkofferupdate/bulkofferupdatepost").then().extract().response();

		// Printing the response body
		System.out.println("Response Body:");
		String responsecontent = response.getBody().asString();
		System.out.println(responsecontent);

		try {
			// Creates a FileWriter and BufferedWriter
			FileWriter file = new FileWriter(
					"C:\\Users\\akilan-18633\\Desktop\\WorkSpace\\TESTAUTOMATION\\data\\offerbulkupdateresponse.json");
			BufferedWriter output = new BufferedWriter(file);

			// Writing the response content to the file
			output.write(responsecontent);

			// Flushes the data to the file
			output.flush();
			System.out.println("Data is flushed to the file.");

			output.close();
		} catch (Exception e) {
			e.printStackTrace();
		}

	}

	@Test
	public void charArrayAndWrite() {

		String filePath = "C:\\Users\\akilan-18633\\Desktop\\WorkSpace\\TESTAUTOMATION\\data\\purchaseorderitems.json"; // Specify
																														// your
																														// file
																														// path
																														// here
		StringBuilder strbld = new StringBuilder();

		try (BufferedReader reader = new BufferedReader(new FileReader(filePath))) {
			String line;
			while ((line = reader.readLine()) != null) {
				strbld.append(line).append(System.lineSeparator()); // Add the line and a newline character
			}
		} catch (IOException e) {
			e.printStackTrace();
		}

		// Convert StringBuilder to String
		fileContent = strbld.toString();

		char[] charArray = fileContent.toCharArray();

		// Creating a CharArrayReader
		try (CharArrayReader reader = new CharArrayReader(charArray)) {
			int character;

			// Reading characters one by one
			while ((character = reader.read()) != -1) {
				char c = (char) character;
				sb.append(c);
			}
			fileContent = sb.toString();
			System.out.println(fileContent);
		} catch (IOException e) {
			e.printStackTrace();
		}

		RestAssured.baseURI = "http://10.63.39.201:8181/RayMedi_HQ";

		Response response = RestAssured.given().header("Content-Type", "application/json").header("Cookie", getAuth()) // Assuming

				.body(fileContent).when().post("/rest/purchaseEntry/items").then().extract().response();

		// Printing the response body
		System.out.println("Response Body:");
		responsecontent = response.getBody().asString();
		System.out.println(responsecontent);

		CharArrayWriter charArrayWriter = new CharArrayWriter();

		try {
			// Write some data to the CharArrayWriter
			charArrayWriter.write(responsecontent);

			// Convert to character array
			char[] charArr = charArrayWriter.toCharArray();

			// Print the character array
			System.out.println("Content written to CharArrayWriter:");
			System.out.println(charArr);

			// Write the content to a file
			try (FileWriter fileWriter = new FileWriter(
					"C:\\Users\\akilan-18633\\Desktop\\WorkSpace\\TESTAUTOMATION\\data\\purchaseorderresponseitems.json")) {
				charArrayWriter.writeTo(fileWriter);
			}

			System.out.println("Content successfully written to the file successfully");

		} catch (IOException e) {
			e.printStackTrace();
		} finally {
			// Close the CharArrayWriter
			charArrayWriter.close();
		}

	}

	@Test
	public void PrintStreamExample() {
		try {
			// Step 1: Read the JSON file content
			fis = new FileInputStream(
					"C:\\Users\\akilan-18633\\Desktop\\WorkSpace\\TESTAUTOMATION\\data\\ponewitemsreqbody.json");

			byte[] buffer = new byte[1024];
			int bytesRead;

			while ((bytesRead = fis.read(buffer)) != -1) {
				sb.append(new String(buffer, 0, bytesRead));
			}

			fileContent = sb.toString();
			System.out.println("File Content:");
			System.out.println(fileContent);

		} catch (IOException e) {
			e.printStackTrace();
		} finally {
			try {
				if (fis != null) {
					fis.close();
				}
			} catch (IOException ex) {
				ex.printStackTrace();
			}
		}

		// Step 2: Send POST request
		RestAssured.baseURI = "http://10.63.39.201:8181/RayMedi_HQ";

		Response response = RestAssured.given().header("Content-Type", "application/json").header("Cookie", getAuth()) // Assuming

				.body(fileContent).when().post("/rest/purchaseEntry/newItems").then().extract().response();

		responsecontent = response.getBody().asString();
		System.out.println("Response Body:");
		// System.out.println(responsecontent);

		// Step 3: Write the response to a file
		try {
			FileOutputStream fos = new FileOutputStream(
					"C:\\Users\\akilan-18633\\Desktop\\WorkSpace\\TESTAUTOMATION\\data\\ponewitemsresponse.json");
			PrintStream ps = new PrintStream(fos);

			ps.println(responsecontent);
			ps.flush();

			if (ps.checkError()) {
				System.out.println("An error occurred during writing to the file.");
			}

			ps.close();
			System.out.println("Data successfully written to ponewitemsresponse.json");

		} catch (IOException e) {
			e.printStackTrace();
		}

	}

	@Test
	public void PrintWriterExample() {

		try {
			// Step 1: Read the JSON file content
			fis = new FileInputStream(
					"C:\\Users\\akilan-18633\\Desktop\\WorkSpace\\TESTAUTOMATION\\data\\savepurchaseorderitem.json");

			byte[] buffer = new byte[1024];
			int bytesRead;

			while ((bytesRead = fis.read(buffer)) != -1) {
				sb.append(new String(buffer, 0, bytesRead));
			}

			fileContent = sb.toString();
			System.out.println("File Content:");
			System.out.println(fileContent);

		} catch (IOException e) {
			e.printStackTrace();
		} finally {
			try {
				if (fis != null) {
					fis.close();
				}
			} catch (IOException ex) {
				ex.printStackTrace();
			}
		}

		// Step 2: Send POST request
		RestAssured.baseURI = "http://10.63.39.201:8181/RayMedi_HQ";

		Response response = RestAssured.given().header("Content-Type", "application/json").header("Cookie", getAuth()) // Assuming

				.body(fileContent).when().post("/rest/purchase/raisePO").then().extract().response();

		responsecontent = response.getBody().asString();
		System.out.println("Response Body:");
		// System.out.println(responsecontent);

		// Step 3: Write the response to a file
		String filePath = "C:\\Users\\akilan-18633\\Desktop\\WorkSpace\\TESTAUTOMATION\\data\\savePOresponse.json";

		// Use try-with-resources to ensure the PrintWriter is closed automatically
		try (PrintWriter writer = new PrintWriter(new FileWriter(filePath))) {
			// Writing different types of data to the file
			writer.println(responsecontent);
			writer.flush();

			// Automatically flushes and closes the PrintWriter
			System.out.println("Data successfully written to " + filePath);
		} catch (IOException e) {
			e.printStackTrace();
		}

	}

	@Test
	public void InputStreamReaderExample() {
		String inputFilePath = "C:\\Users\\akilan-18633\\Desktop\\WorkSpace\\TESTAUTOMATION\\data\\raisesorequest.json";
		String outputFilePath = "C:\\Users\\akilan-18633\\Desktop\\WorkSpace\\TESTAUTOMATION\\data\\salesorderresponse.json";

		// Read the file content
		try (FileInputStream fis = new FileInputStream(inputFilePath);
				InputStreamReader isr = new InputStreamReader(fis);
				BufferedReader reader = new BufferedReader(isr)) {

			String line;

			// Read lines from the file and append them to StringBuilder
			while ((line = reader.readLine()) != null) {
				sb.append(line);
			}
			fileContent = sb.toString();
			System.out.println(fileContent);

		} catch (IOException e) {
			System.err.println("Error reading the file: " + e.getMessage());
			e.printStackTrace();
		}

		// Send POST request
		RestAssured.baseURI = "http://10.63.39.201:8181/RayMedi_HQ";

		Response response = RestAssured.given().header("Content-Type", "application/json").header("Cookie", getAuth()) // Assuming

				.body(fileContent).when().post("/rest/clusterportal/raiseso").then().extract().response();

		responsecontent = response.getBody().asString();
		System.out.println("Response Body:");
		System.out.println(responsecontent);

		// Write the response content to a file
		try (FileOutputStream fos = new FileOutputStream(outputFilePath);
				OutputStreamWriter osw = new OutputStreamWriter(fos, "UTF-8");
				BufferedWriter writer = new BufferedWriter(osw)) {

			writer.write(responsecontent);
			System.out.println("Data successfully written to " + outputFilePath);

		} catch (IOException e) {
			System.err.println("Error writing to the file: " + e.getMessage());
			e.printStackTrace();
		}
	}

	@Test
	public void PushbackInputStreamExample() throws IOException {

		String filePath = "C:\\Users\\akilan-18633\\Desktop\\WorkSpace\\TESTAUTOMATION\\data\\conversionTypes.json";

		// Use try-with-resources to ensure resources are closed
		try (FileInputStream fis = new FileInputStream(filePath);
				InputStreamReader isr = new InputStreamReader(fis);
				BufferedReader reader = new BufferedReader(isr)) {

			StringBuilder b = new StringBuilder();
			String line;

			// Read lines from the file
			while ((line = reader.readLine()) != null) {
				b.append(line);
			}
			fileContent = b.toString();

		} catch (IOException e) {
			e.printStackTrace();
		}

		PrintWriter pw = new PrintWriter(System.out, true);
		byte[] b = fileContent.getBytes(); // Converting the string into a byte array

		ByteArrayInputStream bout = new ByteArrayInputStream(b);

		PushbackInputStream push = new PushbackInputStream(bout, b.length);

		int c;
		StringBuilder content = new StringBuilder();
		while ((c = push.read()) != -1) {
			content.append((char) c);
		}
		fileContent = content.toString();

		// Unread the bytes to push them back into the stream
		push.unread(b);

		// Reading the pushed-back content again
		while ((c = push.read()) != -1) {
			sb.append((char) c);
		}

		fileContent = sb.toString();

		pw.print(fileContent);
		pw.println(); // Moving to the next line

		pw.close(); // Closing the PrintWriter

		// Step 2: Send POST request
		RestAssured.baseURI = "http://10.63.39.201:8181/RayMedi_HQ";

		Response response = RestAssured.given().header("Content-Type", "application/json").header("Cookie", getAuth()) // Assuming

				.body(fileContent).when().post("/rest/trans/itemconversion/conversionTypes").then().extract()
				.response();

		responsecontent = response.getBody().asString();
		System.out.println("Response Body:");
		System.out.println(responsecontent);

		// Use try-with-resources to ensure resources are closed
		try (FileOutputStream fos = new FileOutputStream(
				"C:\\Users\\akilan-18633\\Desktop\\WorkSpace\\TESTAUTOMATION\\data\\convtyperesponse.json");
				OutputStreamWriter osw = new OutputStreamWriter(fos, "UTF-8");
				BufferedWriter writer = new BufferedWriter(osw)) {

			// Write content to the file
			writer.write(responsecontent);

			System.out.println("Data successfully written to convtyperesponse.json");

		} catch (IOException e) {
			e.printStackTrace();
		}
	}

	@Test
	public void PushbackReaderExample() throws IOException {

		String filePath = "C:\\Users\\akilan-18633\\Desktop\\WorkSpace\\TESTAUTOMATION\\data\\convsavereq.json";

		try (FileReader fr = new FileReader(filePath);
				BufferedReader br = new BufferedReader(fr);
				PushbackReader pushbackReader = new PushbackReader(br)) {

			int data;
			while ((data = pushbackReader.read()) != -1) {
				char ch = (char) data;
				sb.append(ch);
			}
			fileContent = sb.toString();
		}

		RestAssured.baseURI = "http://10.63.39.201:8181/RayMedi_HQ";

		Response response = RestAssured.given().header("Content-Type", "application/json").header("Cookie", getAuth()) // Assuming

				.body(fileContent).when().post("rest/trans/itemconversion/save-hq?selectAll=0").then().extract()
				.response();

		responsecontent = response.getBody().asString();
		System.out.println("Response Body:");
		System.out.println(responsecontent);

		// Use try-with-resources to ensure resources are closed
		try (FileOutputStream fos = new FileOutputStream(
				"C:\\Users\\akilan-18633\\Desktop\\WorkSpace\\TESTAUTOMATION\\data\\convsaveresponse.json");
				OutputStreamWriter osw = new OutputStreamWriter(fos, "UTF-8");
				BufferedWriter writer = new BufferedWriter(osw)) {

			// Write content to the file
			writer.write(responsecontent);

			System.out.println("Data successfully written to convtyperesponse.json");

		} catch (IOException e) {
			e.printStackTrace();
		}
	}

	@Test
	public void StringReaderAndWriterExample() {
		String filePath = "C:\\Users\\akilan-18633\\Desktop\\WorkSpace\\TESTAUTOMATION\\data\\uomtypereqload.json"; // Replace

		// Step 1: Read the file content into a String
		try (BufferedReader bufferedReader = new BufferedReader(new FileReader(filePath))) {
			String line;
			while ((line = bufferedReader.readLine()) != null) {
				sb.append(line).append(System.lineSeparator());
			}
		} catch (IOException e) {
			e.printStackTrace();
		}

		// Convert StringBuilder to String
		fileContent = sb.toString();

		// Step 2: Create a StringReader with the file content
		try (StringReader stringReader = new StringReader(fileContent)) {
			int character;
			// Step 3: Read and process the content using StringReader
			while ((character = stringReader.read()) != -1) {
				System.out.print((char) character);
			}
		} catch (IOException e) {
			e.printStackTrace();
		}

		RestAssured.baseURI = "http://10.63.39.201:8181/RayMedi_HQ";

		Response response = RestAssured.given().header("Content-Type", "application/json").header("Cookie", getAuth()) // Assuming

				.body(fileContent).when().post("/rest/trans/itemconversion/uomType").then().extract().response();

		responsecontent = response.getBody().asString();
		System.out.println("Response Body:");
		System.out.println(responsecontent);
		StringWriter stringWriter = new StringWriter();

		// Use PrintWriter to write data to StringWriter
		PrintWriter printWriter = new PrintWriter(stringWriter);

		// Write different types of data
		printWriter.println(responsecontent);

		printWriter.flush();
		printWriter.close();

		// Convert StringWriter content to a String
		String result = stringWriter.toString();

		// Output the result
		System.out.println("Data written to StringWriter:");
		System.out.println(result);

		// Optionally close the StringWriter
		try {
			stringWriter.close();
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	@Test
	public void StringReaderAndWriter() {
		String filePath = "C:\\Users\\akilan-18633\\Desktop\\WorkSpace\\TESTAUTOMATION\\data\\uomtypereqload.json";

		StringWriter writer = new StringWriter();

		try (FileInputStream input = new FileInputStream(filePath);
				BufferedReader buffer = new BufferedReader(new InputStreamReader(input, "UTF-8"))) {

			char[] ary = new char[50000]; // Buffer size
			int x;
			while ((x = buffer.read(ary)) != -1) {
				writer.write(ary, 0, x); // Write the data to StringWriter
			}

			// Print the contents of StringWriter
			fileContent = writer.toString();

		} catch (IOException e) {
			e.printStackTrace(); // Handle exceptions
		}

		RestAssured.baseURI = "http://10.63.39.201:8181/RayMedi_HQ";

		Response response = RestAssured.given().header("Content-Type", "application/json").header("Cookie", getAuth()) // Assuming

				.body(fileContent).when().post("/rest/trans/itemconversion/uomType").then().extract().response();

		responsecontent = response.getBody().asString();
		System.out.println("Response Body:");
		System.out.println(responsecontent);
		StringWriter stringWriter = new StringWriter();
		stringWriter.write(responsecontent);
		String fileContent = stringWriter.toString();

		// Define the path of the file where data will be written
		String filePath1 = "C:\\Users\\akilan-18633\\Desktop\\WorkSpace\\TESTAUTOMATION\\data\\uomresponsedataposting.json";

		// Write the String content to the external file
		try (FileWriter fileWriter = new FileWriter(filePath1)) {
			fileWriter.write(fileContent);
			System.out.println("Data successfully written to " + filePath1);
		} catch (IOException e) {
			e.printStackTrace();
		} finally {
			// Close the StringWriter
			try {
				stringWriter.close();
			} catch (IOException e) {
				e.printStackTrace();
			}
		}

	}

	@Test
	public void CustomizedFilterWriterExample() {

		String filePath = "C:\\Users\\akilan-18633\\Desktop\\WorkSpace\\TESTAUTOMATION\\data\\conversionbulkupdate.json";

		// Use try-with-resources to ensure resources are closed
		try (FileInputStream fis = new FileInputStream(filePath);
				InputStreamReader isr = new InputStreamReader(fis);
				BufferedReader reader = new BufferedReader(isr)) {

			StringBuilder b = new StringBuilder();
			String line;

			// Read lines from the file
			while ((line = reader.readLine()) != null) {
				b.append(line);
			}
			fileContent = b.toString();

		} catch (IOException e) {
			e.printStackTrace();
		}

		class CustomFilterWriter extends FilterWriter {
			CustomFilterWriter(Writer out) {
				super(out);
			}

			public void write(String str) throws IOException {
				super.write(str.toLowerCase());

			}

			@Override
			public void write(char[] cbuf, int off, int len) throws IOException {
				// Example filter: Convert all characters to uppercase before writing
				for (int i = off; i < off + len; i++) {
					cbuf[i] = Character.toUpperCase(cbuf[i]);
				}
				super.write(cbuf, off, len);
			}

		}

		RestAssured.baseURI = "http://10.63.39.201:8181/RayMedi_HQ";

		Response response = RestAssured.given().header("Content-Type", "application/json").header("Cookie", getAuth()) // Assuming

				.body(fileContent).when().post("/rest/item-conv-bulk-update/update").then().extract().response();

		responsecontent = response.getBody().asString();

		try {
			String filePath1 = "C:\\Users\\akilan-18633\\Desktop\\WorkSpace\\TESTAUTOMATION\\data\\convbulkupdateResponse.json";
			Writer fw = new FileWriter(filePath1);
			CustomFilterWriter filterWriter = new CustomFilterWriter(fw);
			// passing the child class FileWriter reference fw in place of Writer Parent
			// Class - inheritance property.
			filterWriter.write(responsecontent);
			filterWriter.close();
			FileReader fr = new FileReader(filePath1);
			BufferedReader bufferedReader = new BufferedReader(fr);
			int k;
			while ((k = bufferedReader.read()) != -1) {
				System.out.print((char) k);
			}
			bufferedReader.close();
		} catch (IOException e) {
			e.printStackTrace();
		}

	}

	@Test
	public void CustomizedFilterReaderExample() throws IOException {
		class UpperCaseFilterReader extends FilterReader {

			// Constructor that passes the Reader object to the superclass
			protected UpperCaseFilterReader(Reader in) {
				super(in);
			}

			// Override the read() method to filter the input
			@Override
			public int read() throws IOException {
				int c = super.read();
				return (c == -1 ? c : (char) c);
			}

			@Override
			public int read(char[] cbuf, int off, int len) throws IOException {
				int result = super.read(cbuf, off, len);
				if (result != -1) {
					for (int i = off; i < off + result; i++) {
						cbuf[i] = Character.toUpperCase(cbuf[i]);
					}
				}
				return result;
			}

		}
		String input = "C:\\Users\\akilan-18633\\Desktop\\WorkSpace\\TESTAUTOMATION\\data\\convpricebulkupdate.json";
		try (FileReader stringReader = new FileReader(input);
				UpperCaseFilterReader upperCaseFilterReader = new UpperCaseFilterReader(stringReader)) {

			int ch;
			while ((ch = upperCaseFilterReader.read()) != -1) {
				sb.append((char) ch);
			}
			fileContent = sb.toString();
		}

		RestAssured.baseURI = "http://10.63.39.201:8181/RayMedi_HQ";

		Response response = RestAssured.given().header("Content-Type", "application/json").header("Cookie", getAuth()) // Assuming

				.body(fileContent).when().post("/rest/trans/itemconversion/post/conv-info-bulk").then().extract()
				.response();

		responsecontent = response.getBody().asString();

		StringWriter stringWriter = new StringWriter();
		stringWriter.write(responsecontent);
		String fileContent = stringWriter.toString();

		// Define the path of the file where data will be written
		String filePath1 = "C:\\Users\\akilan-18633\\Desktop\\WorkSpace\\TESTAUTOMATION\\data\\priceconvbulkresponse.json";

		// Write the String content to the external file
		try (FileWriter fileWriter = new FileWriter(filePath1)) {
			fileWriter.write(fileContent);
			System.out.println("Data successfully written to " + filePath1);
		} catch (IOException e) {
			e.printStackTrace();
		} finally {
			// Close the StringWriter
			try {
				stringWriter.close();
			} catch (IOException e) {
				e.printStackTrace();
			}
		}

	}

	@Test
	public void createNewFile() throws IOException {
		JSONObject mainObject = new JSONObject();

		// Add the "ofilter" key-value pair
		mainObject.put("ofilter", "101");

		// Create the "itemConvMastBulkModels" JSONArray
		JSONArray itemConvMastBulkModelsArray = new JSONArray();

		// Create a JSONObject to represent the item in the array
		JSONObject itemObject = new JSONObject();
		itemObject.put("outletId", 101);
		itemObject.put("referenceOutletId", 0);
		itemObject.put("outletName", "ARUN SUPERMARKET");
		itemObject.put("itemName", "HAMAAM");
		itemObject.put("itemCode", "1");
		itemObject.put("convBaseName", "KG");
		itemObject.put("convCode", "1");
		itemObject.put("uomPrice", 123);
		itemObject.put("uomOnlinePrice", 234);

		// Add the item JSONObject to the JSONArray
		itemConvMastBulkModelsArray.put(itemObject);

		// Add the JSONArray to the main JSONObject
		mainObject.put("itemConvMastBulkModels", itemConvMastBulkModelsArray);

		// Convert the JSONObject to a string
		String jsonString = mainObject.toString(4); // 4 is the indentation level for pretty-printing

		// Specify the file path
		String filePath = "C:\\Users\\akilan-18633\\Desktop\\WorkSpace\\TESTAUTOMATION\\data\\convpriceRequestdata.json";
		File file = new File(filePath);

		// Write JSON string to file
		if (writeToFile(file, jsonString)) {
			StringBuilder sb = new StringBuilder();

			// Read the file content
			try (FileInputStream fis = new FileInputStream(file);
					InputStreamReader isr = new InputStreamReader(fis);
					BufferedReader reader = new BufferedReader(isr)) {

				String line;
				while ((line = reader.readLine()) != null) {
					sb.append(line);
				}

				fileContent = sb.toString();
				System.out.println(fileContent);

				// Make HTTP POST Request
				RestAssured.baseURI = "http://10.63.39.201:8181/RayMedi_HQ";
				Response response = RestAssured.given().header("Content-Type", "application/json")
						.header("Cookie", getAuth()).body(fileContent).when()
						.post("/rest/trans/itemconversion/post/conv-info-bulk").then().extract().response();

				responsecontent = response.getBody().asString();

				// Write the response to a new file
				String responseFilePath = "C:\\Users\\akilan-18633\\Desktop\\WorkSpace\\TESTAUTOMATION\\data\\datapriceresponse.json";
				if (writeToFile(new File(responseFilePath), responsecontent)) {
					System.out.println("Data is Written on to the File");
				} else {
					System.out.println("Data is Not Written on to the File");
				}
			} catch (IOException e) {
				System.err.println("Error reading the file: " + e.getMessage());
				e.printStackTrace();
			}
		}
	}

	private static boolean writeToFile(File file, String content) {
		try {
			if (file.exists() || file.createNewFile()) {
				try (FileWriter fileWriter = new FileWriter(file);
						BufferedWriter bufferedWriter = new BufferedWriter(fileWriter)) {

					bufferedWriter.write(content);
					System.out.println("Data successfully written to " + file.getAbsolutePath());
				}
				return true;
			} else {
				System.out.println("Failed to create file: " + file.getAbsolutePath());
				return false;
			}
		} catch (IOException e) {
			System.err.println("Error writing to file: " + e.getMessage());
			e.printStackTrace();
			return false;
		}
	}

	@Test
	public void writeReadUsingFileDescriptorExample() {

		JSONObject mainObject = new JSONObject();
		mainObject.put("productType", "K");
		mainObject.put("productName", "CHOCOLATE ITEM 153");
		mainObject.put("productQty", "1");
		mainObject.put("mappingStatus", 0);
		mainObject.put("basicCost", "0");
		mainObject.put("sellingPrice", "0");
		mainObject.put("mpCode", "1");
		mainObject.put("mpItemCode", "56");

		JSONArray mainItemsArray = new JSONArray();
		JSONObject mainItem = new JSONObject();
		mainItem.put("itemName", "ABC345");
		mainItem.put("itemCode", "111");
		mainItem.put("actualItemQty", "12");
		mainItem.put("conversionUnit", "0");
		mainItem.put("itemQty", "12");
		mainItem.put("hqConvCode", "0");
		mainItemsArray.put(mainItem);

		mainObject.put("mainItems", mainItemsArray);
		mainObject.put("replacementItems", new JSONArray());
		mainObject.put("addOnItems", new JSONArray());

		String jsonString = mainObject.toString(4);
		FileDescriptor fd = null;

		File file = new File(
				"C:\\Users\\akilan-18633\\Desktop\\WorkSpace\\TESTAUTOMATION\\data\\productDetailsgrouping.json");

		try {
			if (file.createNewFile()) {
				System.out.println("File created: " + file.getName());
			} else {
				System.out.println("File already exists.");
			}

			try (FileOutputStream fos = new FileOutputStream(file); PrintStream ps = new PrintStream(fos)) {
				fd = fos.getFD();
				ps.println(jsonString);
				fd.sync();

				if (fd.valid()) {
					System.out.println("FileDescriptor is valid.");
				} else {
					System.out.println("FileDescriptor is not valid.");
				}
			}

			try (FileInputStream fis = new FileInputStream(file)) {
				fd = fis.getFD();
				byte[] buffer = new byte[1024];
				int bytesRead;

				while ((bytesRead = fis.read(buffer)) != -1) {
					sb.append(new String(buffer, 0, bytesRead));
				}

				fileContent = sb.toString();

				if (fd.valid()) {
					System.out.println("\nFileDescriptor is valid.");
				} else {
					System.out.println("FileDescriptor is not valid.");
				}

				RestAssured.baseURI = "http://10.63.39.201:8181/RayMedi_HQ";

				Response response = RestAssured.given().header("Content-Type", "application/json")
						.header("Cookie", getAuth()) // Assuming getAuth() is implemented elsewhere
						.body(fileContent).when().post("/rest/itemgrouping/saveitemgrouping").then().extract()
						.response();

				responsecontent = response.getBody().asString();

				File responseFile = new File(
						"C:\\Users\\akilan-18633\\Desktop\\WorkSpace\\TESTAUTOMATION\\data\\productDetailsoutresponse.json");

				if (responseFile.createNewFile()) {
					System.out.println("File created: " + responseFile.getName());
				} else {
					System.out.println("File already exists.");
				}

				try (FileOutputStream fos = new FileOutputStream(responseFile); PrintStream ps = new PrintStream(fos)) {
					fd = fos.getFD();
					ps.println(responsecontent);
					fd.sync();

					if (fd.valid()) {
						System.out.println("FileDescriptor is valid.");
					} else {
						System.out.println("FileDescriptor is not valid.");
					}
				}
			}
		} catch (IOException e) {
			e.printStackTrace();
		}
	}

	@Test
	public void randomAccessFile() {
		try {
			// Open the file in read-write mode
			RandomAccessFile file = new RandomAccessFile(
					"C:\\Users\\akilan-18633\\Desktop\\WorkSpace\\TESTAUTOMATION\\data\\indentportalrequest.json", "r");

			// Move the file pointer to the beginning and read the data
			file.seek(0);
			// String line;
			int bytesRead;

			byte[] bytes = new byte[(int) file.length()];
			/*
			 * while ((line = file.readLine()) != null) { System.out.println(line); }
			 */

			while ((bytesRead = file.read(bytes)) != -1) {

				// Write the number of bytes actually read to the output file
				fileContent = new String(bytes, 0, bytesRead);

			}

			file.close();

		} catch (IOException e) {
			e.printStackTrace();
		}

		RestAssured.baseURI = "http://10.63.39.201:8181/RayMedi_HQ";

		Response response = RestAssured.given().header("Content-Type", "application/json").header("Cookie", getAuth()) // Assuming

				.body(fileContent).when().post("/rest/indentportal/saveindent").then().extract().response();

		responsecontent = response.getBody().asString();

		try {
			// Open the file in read-write mode
			RandomAccessFile file = new RandomAccessFile(
					"C:\\Users\\akilan-18633\\Desktop\\WorkSpace\\TESTAUTOMATION\\data\\indentportalsave.json", "rw");

			// Move the file pointer to the beginning
			file.seek(0);

			file.write(responsecontent.getBytes());
			// Close the file
			file.close();

		} catch (IOException e) {
			e.printStackTrace();
		}

	}

	@Test
	public void RandomAccessFileExample() {

		String readfilepath = "C:\\Users\\akilan-18633\\Desktop\\WorkSpace\\TESTAUTOMATION\\data\\indentportalrequest.json";
		String writefilepath = "C:\\Users\\akilan-18633\\Desktop\\WorkSpace\\TESTAUTOMATION\\data\\portaldataresponse.json";
		File f = new File(readfilepath);

		try {
			fileContent = new String(readFromFile(readfilepath, 0, f.length()));
			RestAssured.baseURI = "http://10.63.39.201:8181/RayMedi_HQ";

			Response response = RestAssured.given().header("Content-Type", "application/json")
					.header("Cookie", getAuth()) // Assuming

					.body(fileContent).when().post("/rest/indentportal/saveindent").then().extract().response();

			responsecontent = response.getBody().asString();
			writeToFile(writefilepath, responsecontent, 0);

			// writeToFile(filepath, "I love my country and my people", 31);
		} catch (IOException e) {
			e.printStackTrace();
		}
	}

	private byte[] readFromFile(String filePath, int position, long size) throws IOException {
		RandomAccessFile file = new RandomAccessFile(filePath, "r");
		file.seek(position);
		byte[] bytes = new byte[(int) size];
		file.read(bytes);
		file.close();
		return bytes;
	}

	private void writeToFile(String filePath, String data, int position) throws IOException {
		RandomAccessFile file = new RandomAccessFile(filePath, "rw");
		file.seek(position);
		file.write(data.getBytes());
		file.close();
	}

	@Test
	public void fileaccesspermissions() {
		String readPath = "C:\\Users\\akilan-18633\\Desktop\\WorkSpace\\TESTAUTOMATION\\data\\indentportalrequest.json";
		String writePath = "C:\\Users\\akilan-18633\\Desktop\\WorkSpace\\TESTAUTOMATION\\data\\indentDataWrite.json";

		File readFile = new File(readPath);
		File writeFile = new File(writePath);

		// Case 1: Try to read the file with read permission only
		if (readFile.canRead() && readFile.canWrite()) { // true && true
			System.out.println("Read permission granted. Attempting to read the file...");

			try (RandomAccessFile file = new RandomAccessFile(readFile, "r")) {
				byte[] bytes = new byte[(int) file.length()];
				file.readFully(bytes);
				fileContent = new String(bytes);
				System.out.println("File content read successfully: ");
				System.out.println(fileContent);

				// Make a web request using the read content
				RestAssured.baseURI = "http://10.63.39.201:8181/RayMedi_HQ";
				Response response = RestAssured.given().header("Content-Type", "application/json")
						.header("Cookie", getAuth()) // Assuming getAuth() provides valid auth token
						.body(fileContent).when().post("/rest/indentportal/saveindent").then().extract().response();
				responsecontent = response.getBody().asString();

				System.out.println("Attempting to write with only read permission (should fail)");

				file.seek(0);
				file.write(responsecontent.getBytes());
				System.out.println("Write operation successful with read permission (should not be possible).");
			} catch (IOException e) {
				System.out.println("Expected error: Cannot write to the file with read permission only.");
			}
		} else {
			System.out.println("Read permission not granted or write permission exists.");
		}

		// Case 2: Try to write to the file with write permission only
		if (writeFile.canWrite() && writeFile.canRead()) {
			System.out.println("Write permission granted. Attempting to write to the file...");

			try (RandomAccessFile file = new RandomAccessFile(writeFile, "rw")) {
				file.seek(0);
				file.write(responsecontent.getBytes());
				System.out.println(responsecontent);
				System.out.println("Write operation successful.");
				System.out.println("Attempting to read a File with write permission (should fail)");

				byte[] bytes = new byte[(int) file.length()];
				file.readFully(bytes);
				String fileContent = new String(bytes);
				System.out.println("File content read successfully: ");
				System.out.println(fileContent);
			} catch (IOException e) {
				System.out.println("Expected error: Cannot read from the file with write permission only.");
			}
		} else {
			System.out.println("Write permission not granted or read permission exists.");
		}
	}

	@Test
	public void scannerReadAndWriteExample() {
		String filePath = "C:\\Users\\akilan-18633\\Desktop\\WorkSpace\\TESTAUTOMATION\\data\\customerRequestData.json";

		// Create a File object for the specified file path
		File file = new File(filePath);

		// Use try-with-resources to ensure the Scanner is closed after use
		try (Scanner scanner = new Scanner(file)) {
			StringBuilder fileContentBuilder = new StringBuilder();
			// Read the file line by line
			while (scanner.hasNextLine()) {
				fileContentBuilder.append(scanner.nextLine()).append("\n");
			}
			fileContent = fileContentBuilder.toString();
			// Print the line to the console
			System.out.println(fileContent);
		} catch (IOException e) {
			// Handle the exception if the file does not exist or cannot be read
			System.out.println("Error reading from file: " + e.getMessage());
		}
		RestAssured.baseURI = "http://10.63.39.201:8181/RayMedi_HQ";
		Response response = RestAssured.given().header("Content-Type", "application/json").header("Cookie", getAuth()) // Assuming
																														// getAuth()
																														// provides
																														// valid
																														// auth
																														// token
				.body(fileContent).when().post("/rest/customer-price-master/save").then().extract().response();
		responsecontent = response.getBody().asString();
		System.out.println(responsecontent);

		try {
			// Use Scanner to read the response string
			Scanner scanner = new Scanner(responsecontent);

			// Create a file and a PrintWriter to write the response to
			File outputFile = new File(
					"C:\\Users\\akilan-18633\\Desktop\\WorkSpace\\TESTAUTOMATION\\data\\custpricedataresponse.json");
			PrintWriter writer = new PrintWriter(outputFile);

			// Write the response to the file line by line
			while (scanner.hasNextLine()) {
				String line = scanner.nextLine();
				writer.println(line);
			}

			// Close resources
			writer.close();
			scanner.close();

			System.out.println("API response written to file successfully.");

		} catch (IOException e) {
			System.out.println("An error occurred: " + e.getMessage());
		}
	}

	@Test
	public void PipedReaderWriterExample() {

		try {
			// Create PipedReader and PipedWriter
			PipedReader reader = new PipedReader();
			PipedWriter writer = new PipedWriter(reader);

			// Create a new thread to write data to the pipe
			Thread writerThread = new Thread(() -> {
				try {
					JSONObject jsonObject = new JSONObject();

					// Put key-value pairs into the JSONObject
					jsonObject.put("groupId", 0);
					jsonObject.put("distCode", "60000011");

					// Convert JSONObject to a string if needed
					String jsonString = jsonObject.toString();

					writer.write(jsonString);
					writer.close(); // Close the writer when done
				} catch (IOException e) {
					e.printStackTrace();
				}
			});

			// Create a new thread to read data from the pipe
			Thread readerThread = new Thread(() -> {
				try {
					int data;
					while ((data = reader.read()) != -1) {
						sb.append((char) data); // Read and print each character
					}
					fileContent = sb.toString();
					RestAssured.baseURI = "http://10.63.39.201:8181/RayMedi_HQ";
					Response response = RestAssured.given().header("Content-Type", "application/json")
							.header("Cookie", getAuth()) // Assuming getAuth() provides valid auth token
							.body(fileContent).when().post("/rest/supplier-formula-config/supplierMapping/save").then()
							.extract().response();
					responsecontent = response.getBody().asString();
					System.out.println(responsecontent);

					reader.close(); // Close the reader when done
				} catch (IOException e) {
					e.printStackTrace();
				}
			});

			// Start both threads
			writerThread.start();
			readerThread.start();

			// Wait for both threads to complete
			writerThread.join();
			readerThread.join();

		} catch (IOException | InterruptedException e) {
			e.printStackTrace();
		}

	}

	@Test
	public void pipeReaderWriterExample() {
		class WriterThread extends Thread {
			private PipedWriter pipedWriter;

			public WriterThread(PipedWriter pipedWriter) {
				this.pipedWriter = pipedWriter;
			}

			public void run() {
				try {
					// Constructing JSON Object
					JSONObject jsonObject = new JSONObject();
					jsonObject.put("productType", "1");
					jsonObject.put("type", "S");
					jsonObject.put("base", "0");
					jsonObject.put("groupCode", "");
					jsonObject.put("bulkType", "");
					jsonObject.put("spBasedOn", "0");
					jsonObject.put("applyFor", "0");
					jsonObject.put("refOutlet", "");
					jsonObject.put("refArea", "");
					jsonObject.put("catCode", "");
					jsonObject.put("catValueCode", "");
					jsonObject.put("itemCode", "4");
					jsonObject.put("isChildItems", "false");
					jsonObject.put("hstock", "false");
					jsonObject.put("catName", "");

					// Convert JSONObject to JSON string
					String jsonString = jsonObject.toString();
					System.out.println("Constructed JSON String: " + jsonString);

					// Write JSON string to the PipedWriter
					pipedWriter.write(jsonString);

				} catch (IOException e) {
					e.printStackTrace();
				} finally {
					try {
						pipedWriter.close(); // Close the PipedWriter
					} catch (IOException e) {
						e.printStackTrace();
					}
				}
			}
		}

		class ReaderThread extends Thread {
			private PipedReader pipedReader;
			private File outputFile;
			private File dataWriteFile;

			public ReaderThread(PipedReader pipedReader, File outputFile, File dataWriteFile) {
				this.pipedReader = pipedReader;
				this.outputFile = outputFile;
				this.dataWriteFile = dataWriteFile;
			}

			public void run() {
				try (BufferedWriter fileWriter = new BufferedWriter(new FileWriter(outputFile))) {
					int data;
					StringBuilder sb = new StringBuilder();

					// Reading data from the PipedReader and writing it to the file
					while ((data = pipedReader.read()) != -1) {
						fileWriter.write(data);
						sb.append((char) data);
					}
					System.out.println("Data written to file: " + outputFile.getAbsolutePath());

					// Reading the content from the StringBuilder
					fileContent = sb.toString();
					System.out.println("File content read: " + fileContent);

				} catch (IOException e) {
					e.printStackTrace();
				} finally {
					try {
						pipedReader.close(); // Close the PipedReader
					} catch (IOException e) {
						e.printStackTrace();
					}
				}

				// Make the API call with the file content
				RestAssured.baseURI = "http://10.63.39.201:8181/RayMedi_HQ";
				Response response = RestAssured.given().header("Content-Type", "application/json")
						.header("Cookie", getAuth()) // Assuming getAuth() provides a valid auth token
						.body(fileContent).when().post("/rest/trans/priceupdate/get/cs-items").then().extract()
						.response();

				int statusCode = response.getStatusCode();
				responsecontent = response.getBody().asString();
				System.out.println("Response Status Code: " + statusCode);
				System.out.println("Response Content: " + responsecontent);

				if (statusCode == 200) {
					// Write the response content to the file
					try (FileOutputStream fos = new FileOutputStream(dataWriteFile)) {
						fos.write(responsecontent.getBytes());
						System.out.println("Response written to file successfully.");
					} catch (IOException e) {
						System.out.println("Error writing response to the file: " + e.getMessage());
					}
				} else {
					System.out.println("API request failed with status code: " + statusCode);
				}
			}
		}

		try {
			// Create a PipedWriter and PipedReader
			PipedWriter writer = new PipedWriter();
			PipedReader reader = new PipedReader(writer);

			// Create an output file and a response file
			File outputFile = new File(
					"C:\\Users\\akilan-18633\\Desktop\\WorkSpace\\TESTAUTOMATION\\data\\changesellingrequest.json");
			File dataWriteFile = new File(
					"C:\\Users\\akilan-18633\\Desktop\\WorkSpace\\TESTAUTOMATION\\data\\datawritecsresponse.json");

			// Create and start writer and reader threads
			WriterThread writerThread = new WriterThread(writer);
			ReaderThread readerThread = new ReaderThread(reader, outputFile, dataWriteFile);

			writerThread.start();
			readerThread.start();

			// Wait for threads to complete
			writerThread.join();
			readerThread.join();

		} catch (IOException | InterruptedException e) {
			e.printStackTrace();
		}
	}

	@Test
	public void readTheReqUsingRandomFileAccess() {
		String filePath = "C:\\Users\\akilan-18633\\Desktop\\WorkSpace\\TESTAUTOMATION\\data\\outputfiledata.txt";

		int lineCount = 0;

		try (RandomAccessFile raf = new RandomAccessFile(new File(filePath), "r")) {
			// Count lines
			while (raf.readLine() != null) {
				lineCount++;
			}
			System.out.println("Total number of lines: " + lineCount);

			// Reset file pointer to the beginning of the file
			raf.seek(0);

			// Read the file content (assuming it's a single JSON object or request payload)

			for (int i = 0; i < lineCount; i++) {
				String line = raf.readLine();
				if (line == null) {
					break; // End of file reached
				}
				sb.append(line).append("\n"); // Append each line to StringBuilder
			}
			fileContent = sb.toString();
			System.out.println("File content:\n" + fileContent);

		} catch (IOException e) {
			e.printStackTrace();
		}

		// Send the POST request using Rest Assured
		RestAssured.baseURI = "http://10.63.39.201:8181/RayMedi_HQ";
		Response response = RestAssured.given().header("Content-Type", "application/json").header("Cookie", getAuth()) // Assuming
																														// getAuth()
																														// provides
																														// valid
																														// auth
																														// token
				.body(fileContent) // Send file content as the request body
				.when().post("/rest/prepaid-card-recharge/savePrepaidRecharge?cardType=1").then().extract().response();

		responsecontent = response.getBody().asString();
		System.out.println("API Response:\n" + responsecontent);

		// Write the API response to a file
		String outputFilePath = "C:\\Users\\akilan-18633\\Desktop\\WorkSpace\\TESTAUTOMATION\\data\\saveprepaidcard.json";
		try (PrintWriter writer = new PrintWriter(new File(outputFilePath))) {
			writer.println(responsecontent);
			System.out.println("API response written to file successfully.");
		} catch (IOException e) {
			System.out.println("An error occurred while writing to the file: " + e.getMessage());
		}
	}

	@Test
	public void fileReadingUsingRandomAccess() {

		String filePath = "C:\\Users\\akilan-18633\\Desktop\\WorkSpace\\TESTAUTOMATION\\data\\reqdata.txt";
		try (RandomAccessFile raf = new RandomAccessFile(new File(filePath), "r")) {
			long fileLength = raf.length(); // Get the length of the file

			long currentPosition = 0; // Initialize the position to the start of the file

			// Loop until we have read the entire file
			while (currentPosition < fileLength) {
				raf.seek(currentPosition); // Move to the current position
				String line = raf.readLine(); // Read the next line

				if (line == null) {
					break; // End of file reached
				}
				sb.append(line).append("\n");
				fileContent = sb.toString();

				System.out.println(line); // Print the line

				// Move the position to the next line
				currentPosition = raf.getFilePointer();

			}
		} catch (IOException e) {
			e.printStackTrace();
		}

		RestAssured.baseURI = "http://10.63.39.201:8181/RayMedi_HQ";
		Response response = RestAssured.given().header("Content-Type", "application/json").header("Cookie", getAuth())

				.body(fileContent) // Send file content as the request body
				.when().post("/rest/contactmaster/get-corporate-customer-list").then().extract().response();

		responsecontent = response.getBody().asString();
		System.out.println("API Response:\n" + responsecontent);

		// Write the API response to a file
		String outputFilePath = "C:\\Users\\akilan-18633\\Desktop\\WorkSpace\\TESTAUTOMATION\\data\\prepaidapprovalresponse.json";
		try (PrintWriter writer = new PrintWriter(new File(outputFilePath))) {
			writer.println(responsecontent);
			System.out.println("API response written to file successfully.");
		} catch (IOException e) {
			System.out.println("An error occurred while writing to the file: " + e.getMessage());
		}
	}

	@Test
	public void filePermissionsAccess() {
		String filePathWriteOnly = "C:\\Users\\akilan-18633\\Desktop\\WorkSpace\\TESTAUTOMATION\\data\\prepaidrechargeapprovalresponse.json";
		String filePathReadOnly = "C:\\Users\\akilan-18633\\Desktop\\WorkSpace\\TESTAUTOMATION\\data\\prepaidapprovalrecharge.json";

		createFile(filePathReadOnly);
		createFile(filePathWriteOnly);

		testFilePermissions(filePathReadOnly, false, true); // Read-only access
		testFilePermissions(filePathWriteOnly, true, false); // Write-only access

	}

	private static void createFile(String filePath) {
		File file = new File(filePath);
		try {
			if (file.createNewFile()) {
				System.out.println("File created: " + filePath);
			} else {
				System.out.println("File already exists: " + filePath);
			}
		} catch (IOException e) {
			System.out.println("Error creating file: " + e.getMessage());
		}
	}

	private void testFilePermissions(String filePath, boolean canWrite, boolean canRead) {
		// Create permissions based on access type
		PermissionCollection permissions = new Permissions();
		if (canWrite) {
			permissions.add(new FilePermission(filePath, "write"));
		}
		if (canRead) {
			permissions.add(new FilePermission(filePath, "read"));
		}

		System.out.println("Testing file at: " + filePath);

		// Perform read operation if allowed
		if (canRead) {

			try (FileInputStream fis = new FileInputStream(filePath)) {
				int content;
				System.out.print("File content: ");
				while ((content = fis.read()) != -1) {
					sb.append((char) content);
				}
				fileContent = sb.toString();
				System.out.println("\nRead operation successful.");
				RestAssured.baseURI = "http://10.63.39.201:8181/RayMedi_HQ";
				Response response = RestAssured.given().header("Content-Type", "application/json")
						.header("Cookie", getAuth())

						.body(fileContent) // Send file content as the request body
						.when().post("/rest/prepaid-card-approval/save").then().extract().response();

				responsecontent = response.getBody().asString();
				System.out.println("API Response:\n" + responsecontent);

			} catch (IOException e) {
				System.out.println("Error reading from file: " + e.getMessage());
			}
		} else {
			System.out.println("Read access not allowed.");
		}

		if (canWrite) {
			try (FileOutputStream fos = new FileOutputStream(filePath)) {

				fos.write(responsecontent.getBytes());
				System.out.println("Write operation successful.");
			} catch (IOException e) {
				System.out.println("Error writing to file: " + e.getMessage());
			}
		} else {
			System.out.println("Write access not allowed.");
		}

	}

	@Test
	public void fileAccessPermissions() {

		String readPath = "C:\\Users\\akilan-18633\\Desktop\\WorkSpace\\TESTAUTOMATION\\data\\prepaidapprovalrecharge.json";
		String writePath = "C:\\Users\\akilan-18633\\Desktop\\WorkSpace\\TESTAUTOMATION\\data\\prepaidrechargeapprovalresponse.json";

		File readFile = new File(readPath);
		File writeFile = new File(writePath);

		if (readFile.canRead()) {
			System.out.println("Read permission granted. Attempting to read the file...");

			try (RandomAccessFile file = new RandomAccessFile(readFile, "r")) {
				byte[] bytes = new byte[(int) file.length()];
				file.readFully(bytes);
				fileContent = new String(bytes);
				System.out.println("File content read successfully:");
				System.out.println(fileContent);

				// Make a web request using the read content
				RestAssured.baseURI = "http://10.63.39.201:8181/RayMedi_HQ";
				Response response = RestAssured.given().header("Content-Type", "application/json")
						.header("Cookie", getAuth()) // Assuming getAuth() provides valid auth token
						.body(fileContent).when().post("/rest/prepaid-card-approval/save").then().extract().response();

				responsecontent = response.getBody().asString();
				System.out.println("Web request successful. Response content:");

				// Attempting to write to a read-only file
				System.out.println("Attempting to write with only read permission (should fail)");
				try {
					file.seek(0);
					file.write(responsecontent.getBytes());
					System.out.println("Write operation successful (should not be possible).");
				} catch (IOException e) {
					System.out.println("Expected error: Cannot write to the file with read-only permission.");
				}
			} catch (IOException e) {
				System.out.println("Error reading the file: " + e.getMessage());
			}
		} else {
			System.out.println("Read permission not granted or write permission exists.");
		}

		if (writeFile.canWrite()) {
			System.out.println("Write permission granted. Attempting to write to the file...");

			try (RandomAccessFile file = new RandomAccessFile(writeFile, "rw")) {

				file.seek(0);
				System.out.println(responsecontent);
				file.write(responsecontent.getBytes());
				System.out.println("Write operation successful.");

				// Attempting to read from a write-only file
				System.out.println("Attempting to read a file with write permission (should fail)");
				try {
					byte[] bytes = new byte[(int) file.length()];
					file.readFully(bytes);
					System.out.println("Read operation successful (should not be possible).");
				} catch (IOException e) {
					System.out.println("Expected error: Cannot read from the file with write-only permission.");
				}
			} catch (IOException e) {
				System.out.println("Error writing to the file: " + e.getMessage());
			}
		} else {
			System.out.println("Write permission not granted or read permission exists.");
		}
	}

	@Test
	public void filePermissionAccess() {
		String writePath = "C:\\Users\\akilan-18633\\Desktop\\WorkSpace\\TESTAUTOMATION\\data\\writeacess.txt";
		String readFilePath = "C:\\Users\\akilan-18633\\Desktop\\WorkSpace\\TESTAUTOMATION\\data\\readonlyfile.txt";

		FilePermission readPermission = new FilePermission(readFilePath, "read");
		FilePermission writePermission = new FilePermission(writePath, "write");

		PermissionCollection readPermissionCollection = readPermission.newPermissionCollection();
		PermissionCollection writePermissionCollection = writePermission.newPermissionCollection();

		readPermissionCollection.add(readPermission);
		writePermissionCollection.add(writePermission);

		// Case 1: Check if read permission is implied
		if (readPermissionCollection.implies(new FilePermission(readFilePath, "read"))) {
			System.out.println("Read permission granted. Attempting to read the file...");

			try (RandomAccessFile file = new RandomAccessFile(readFilePath, "r")) {
				byte[] bytes = new byte[(int) file.length()];
				file.readFully(bytes);
				fileContent = new String(bytes);
				System.out.println("File content read successfully:");
				System.out.println(fileContent);

				// Make a web request using the read content
				RestAssured.baseURI = "http://10.63.39.201:8181/RayMedi_HQ";
				Response response = RestAssured.given().header("Content-Type", "application/json")
						.header("Cookie", getAuth()) // Assuming getAuth() provides valid auth token
						.body(fileContent).when().post("/rest/prepaid-card-approval/save").then().extract().response();

				// Check if the response is successful
				if (response.getStatusCode() == 200) {
					responsecontent = response.getBody().asString();
					System.out.println("Web request successful. Response content:");
					System.out.println(responsecontent);
				} else {
					System.out.println("Web request failed with status code: " + response.getStatusCode());
				}

				// Attempting to write to a read-only file (this should fail)
				if (responsecontent != null) {
					System.out.println("Attempting to write with only read permission (should fail)");
					try {
						file.seek(0);
						file.write(responsecontent.getBytes());
						System.out.println("Write operation successful (should not be possible).");
					} catch (IOException e) {
						System.out.println("Expected error: Cannot write to the file with read-only permission.");
					}
				}
			} catch (IOException e) {
				System.out.println("Error reading the file: " + e.getMessage());
			}
		} else {
			System.out.println("Read permission not granted.");

		}

		// Case 2: Check if write permission is implied
		if (writePermissionCollection.implies(new FilePermission(writePath, "write"))) {
			System.out.println("Write permission granted. Attempting to write to the file...");

			if (responsecontent != null) {
				try (RandomAccessFile file = new RandomAccessFile(writePath, "rw")) {
					file.seek(0);
					file.write(responsecontent.getBytes());
					System.out.println("Write operation successful.");

					// Attempting to read from a write-only file (this should fail)
					System.out.println("Attempting to read a file with write permission (should fail)");
					try {
						byte[] bytes = new byte[(int) file.length()];
						file.readFully(bytes);
						System.out.println("Read operation successful (should not be possible).");
					} catch (IOException e) {
						System.out.println("Expected error: Cannot read from the file with write-only permission.");
					}
				} catch (IOException e) {
					System.out.println("Error writing to the file: " + e.getMessage());
				}
			} else {
				System.out.println("No response content to write.");
			}
		} else {
			System.out.println("Write permission not granted.");
		}
	}

	@Test
	public void fileSizeValidation() {
		try {
			// Create a FileInputStream to read the file
			fis = new FileInputStream(
					"C:\\Users\\akilan-18633\\Desktop\\WorkSpace\\TESTAUTOMATION\\data\\salesorderrequestbody.json");

			// Create a byte array buffer
			byte[] buffer = new byte[1024];
			int bytesRead;

			// Read the file into the buffer
			while ((bytesRead = fis.read(buffer)) != -1) {
				// Convert the bytes read into a String and append to StringBuilder
				sb.append(new String(buffer, 0, bytesRead));
			}

			// Convert the StringBuilder content to a String
			fileContent = sb.toString();
			System.out.println("File Content:");
			System.out.println(fileContent);

		} catch (IOException e) {
			e.printStackTrace();
		} finally {
			try {
				// Close the FileInputStream
				if (fis != null) {
					fis.close();
				}
			} catch (IOException ex) {
				ex.printStackTrace();
			}
		}

		RestAssured.baseURI = "http://10.63.39.201:8181/RayMedi_HQ";

		// Send POST request
		Response response = RestAssured.given().header("Content-Type", "application/json").header("Cookie", getAuth())
				.body(fileContent).when().post("/rest/salesorder/saveSalesOrder").then()

				.extract().response();

		// Print response
		System.out.println("Response Body:");
		responsecontent = response.getBody().asString();
		try (FileOutputStream fos = new FileOutputStream(
				"C:\\Users\\akilan-18633\\Desktop\\WorkSpace\\TESTAUTOMATION\\data\\savesalesorderresponse.json")) {
			// Convert the string into bytes and write to the file
			fos.write(responsecontent.getBytes());
			System.out.println("Data has been written to the file.");
		} catch (IOException e) {
			e.printStackTrace();
		}

		Path filePath = Paths
				.get("C:\\Users\\akilan-18633\\Desktop\\WorkSpace\\TESTAUTOMATION\\data\\savesalesorderresponse.json");

		try {
			// Get the size of the file in bytes
			long fileSize = Files.size(filePath);
			System.out.println("File size: " + fileSize + " bytes");

			// Check if the file is empty
			if (fileSize == 0) {
				System.out.println("The file is empty.");
			} else {
				System.out.println("File size: " + fileSize + " bytes");
			}
		} catch (IOException e) {
			e.printStackTrace();
		}

	}

	@Test
	public void fileCopy() {

		String filePath = "C:\\Users\\akilan-18633\\Desktop\\WorkSpace\\TESTAUTOMATION\\data\\couponmasterreqbody.json";

		try (FileInputStream fis = new FileInputStream(filePath)) {

			// Determine the file size to create an appropriate byte array
			int fileSize = fis.available();
			System.out.println(fileSize);
			byte[] data = new byte[fileSize];

			// Read the data into the byte array
			int bytesRead = fis.read(data);
			System.out.println(bytesRead);
			// Convert the byte array to a String
			fileContent = new String(data, 0, bytesRead);

			System.out.println("File content:");
			System.out.println(fileContent);

		} catch (IOException e) {
			e.printStackTrace();
		}

		RestAssured.baseURI = "http://10.63.39.201:8181/RayMedi_HQ";

		// Send POST request
		Response response = RestAssured.given().header("Content-Type", "application/json").header("Cookie", getAuth())
				.body(fileContent).when().post("/rest/coupon-master/save-coupon").then()

				.extract().response();

		// Print response
		System.out.println("Response Body:");
		responsecontent = response.getBody().asString();
		try (FileOutputStream fos = new FileOutputStream(
				"C:\\Users\\akilan-18633\\Desktop\\WorkSpace\\TESTAUTOMATION\\data\\updatedcouponresbody.json");
				BufferedOutputStream bos = new BufferedOutputStream(fos)) {

			byte[] bytes = responsecontent.getBytes();

			bos.write(bytes);

			bos.flush();
			System.out.println("Data has been written to the file successfully.");
			Path sourcePath = Paths.get(
					"C:\\Users\\akilan-18633\\Desktop\\WorkSpace\\TESTAUTOMATION\\data\\updatedcouponresbody.json");
			Path targetPath = Paths.get(
					"C:\\Users\\akilan-18633\\Desktop\\WorkSpace\\TESTAUTOMATION\\data\\updatedcopycouponresbody.json");

			try {
				// Check if the target file exists
				if (!Files.exists(targetPath)) {
					// Create an empty file at the target path
					Files.createFile(targetPath);
					System.out.println("Target file was not present and has been created.");
				} else {
					System.out.println("Target file already exists.");
				}

				try (FileInputStream in = new FileInputStream(sourcePath.toFile().toString())) {
					Files.copy(in, targetPath, StandardCopyOption.REPLACE_EXISTING);
					System.out.println("Stream copied to file successfully!");
				} catch (IOException e) {
					e.printStackTrace();
				}
				System.out.println("File copied to OutputStream successfully!");
			} catch (IOException e) {
				e.printStackTrace();
			}
			System.out.println("Data has been copied from the source file to the target file.");

			// Verify if the data was copied successfully by comparing file sizes
			long sourceSize = Files.size(sourcePath);
			long targetSize = Files.size(targetPath);

			if (sourceSize == targetSize) {
				System.out.println("File sizes match. Data copied successfully.");
			} else {
				System.out.println("File sizes do not match. Data copy might have failed.");
			}

		} catch (IOException e) {
			System.out.println("An error occurred: " + e.getMessage());
			e.printStackTrace();
		}

		System.out.println("Data has been copied to the Target file successfully.");

	}

	@Test
	public void fileCopyFromSourceToTarget() {
		String filePath = "C:\\Users\\akilan-18633\\Desktop\\WorkSpace\\TESTAUTOMATION\\data\\couponmasterreqbody.json";
		String targetPath = "C:\\Users\\akilan-18633\\Desktop\\WorkSpace\\TESTAUTOMATION\\data\\copycouponresbody.json";
		String responseFilePath = "C:\\Users\\akilan-18633\\Desktop\\WorkSpace\\TESTAUTOMATION\\data\\couponmasterresponsebody.json";

		try {
			// Read the content of the source file
			fileContent = new String(Files.readAllBytes(Paths.get(filePath)));
			System.out.println("File content read successfully.");

			// Send REST API request
			RestAssured.baseURI = "http://10.63.39.201:8181/RayMedi_HQ";
			Response response = RestAssured.given().header("Content-Type", "application/json")
					.header("Cookie", getAuth()).body(fileContent).when().post("/rest/coupon-master/save-coupon").then()
					.extract().response();

			// Process the response
			responsecontent = response.getBody().asString();
			Files.write(Paths.get(responseFilePath), responsecontent.getBytes());
			System.out.println("Response has been written to the file successfully.");

			// Copy the response file to a new location
			copyFileWithVerification(responseFilePath, targetPath);
		} catch (IOException e) {
			e.printStackTrace();
		}
	}

	private void copyFileWithVerification(String sourcePathStr, String targetPathStr) {
		Path sourcePath = Paths.get(sourcePathStr);
		Path targetPath = Paths.get(targetPathStr);

		try {
			// Check if the target file exists, if not create it
			if (!Files.exists(targetPath)) {
				Files.createFile(targetPath);
				System.out.println("Target file was not present and has been created.");
			} else {
				System.out.println("Target file already exists.");
			}

			// Copy data from the source file to the target file
			Files.copy(sourcePath, targetPath, StandardCopyOption.REPLACE_EXISTING);
			System.out.println("Data has been copied from the source file to the target file.");

			// Verify if the data was copied successfully by comparing file sizes
			long sourceSize = Files.size(sourcePath);
			long targetSize = Files.size(targetPath);

			if (sourceSize == targetSize) {
				System.out.println("File sizes match. Data copied successfully.");
			} else {
				System.out.println("File sizes do not match. Data copy might have failed.");
			}
		} catch (IOException e) {
			System.out.println("An error occurred during file copy: " + e.getMessage());
			e.printStackTrace();
		}

	}

	@Test
	public void fileCopyFromSrcToDest() {

		String inputFilePath = "C:\\Users\\akilan-18633\\Desktop\\WorkSpace\\TESTAUTOMATION\\data\\employeereqdata.json";
		String outputFilePath = "C:\\Users\\akilan-18633\\Desktop\\WorkSpace\\TESTAUTOMATION\\data\\employeeresbody.json";
		String copyFilePath = "C:\\Users\\akilan-18633\\Desktop\\WorkSpace\\TESTAUTOMATION\\data\\copyemproleresbody.json";

		try {
			// Read the file content
			fileContent = readFileContent(inputFilePath);

			// Modify JSON data by updating the "roleName" field with a random string
			String updatedContent = updateJsonField(fileContent, "roleName", randomStringGeneration());

			// Write the updated content back to the input file (optional)
			writeToFile(updatedContent, inputFilePath);

			// Send POST request and get the response
			responsecontent = sendPostRequest(updatedContent);

			// Write the response to a file
			writeToFile(responsecontent, outputFilePath);

			// Copy the response file to another location
			copyFile(outputFilePath, copyFilePath);

		} catch (IOException e) {
			e.printStackTrace();
		}
	}

	private String readFileContent(String filePath) throws IOException {
		byte[] data = Files.readAllBytes(Paths.get(filePath));
		fileContent = new String(data);
		System.out.println("File content read successfully:\n" + fileContent);
		return fileContent;
	}

	private String updateJsonField(String jsonContent, String key, String newValue) {
		JSONObject jsonObject = new JSONObject(jsonContent);
		jsonObject.put(key, newValue);
		return jsonObject.toString(4); // Pretty print with indentation
	}

	private String sendPostRequest(String fileContent) {
		RestAssured.baseURI = "http://10.63.39.201:8181/RayMedi_HQ";

		Response response = RestAssured.given().header("Content-Type", "application/json").header("Cookie", getAuth())
				.body(fileContent).when().post("/rest/employee-role/hq/add").then().extract().response();

		responsecontent = response.getBody().asString();
		System.out.println("Response Body:\n" + responsecontent);
		return responsecontent;
	}

	private void writeToFile(String content, String filePath) throws IOException {
		try (BufferedOutputStream bos = new BufferedOutputStream(new FileOutputStream(filePath))) {
			bos.write(content.getBytes());
			bos.flush();
			System.out.println("Data has been written to the file successfully: " + filePath);
		}
	}

	private void copyFile(String sourceFilePath, String targetFilePath) throws IOException {
		Path sourcePath = Paths.get(sourceFilePath);
		Path targetPath = Paths.get(targetFilePath);

		// Create the target file if it doesn't exist
		if (!Files.exists(targetPath)) {
			Files.createFile(targetPath);
			System.out.println("Target file created: " + targetFilePath);
		} else {
			System.out.println("Target file already exists: " + targetFilePath);
		}

		// Copy the content from source to target file
		Files.copy(sourcePath, targetPath, StandardCopyOption.REPLACE_EXISTING);
		System.out.println("Data has been copied to the target file successfully.");

		// Verify the file sizes to ensure the copy was successful
		verifyFileSize(sourcePath, targetPath);
	}

	public static String randomStringGeneration() {
		String randomString = RandomStringUtils.randomAlphanumeric(10); // Generate a random string of length 10
		System.out.println("Generated Random String: " + randomString);
		return randomString;
	}

	private void verifyFileSize(Path sourcePath, Path targetPath) throws IOException {
		long sourceSize = Files.size(sourcePath);
		long targetSize = Files.size(targetPath);

		if (sourceSize == targetSize) {
			System.out.println("File sizes match. Data copied successfully.");
		} else {
			System.out.println("File sizes do not match. Data copy might have failed.");
		}

	}

	@Test
	public void fileCompression() {

		try {
			// Create a FileInputStream to read the file
			fis = new FileInputStream(
					"C:\\Users\\akilan-18633\\Desktop\\WorkSpace\\TESTAUTOMATION\\data\\poreqbody.json");

			// Create a byte array buffer
			byte[] buffer = new byte[5054];
			int bytesRead;

			// Read the file into the buffer
			while ((bytesRead = fis.read(buffer)) != -1) {
				// Convert the bytes read into a String and append to StringBuilder
				sb.append(new String(buffer, 0, bytesRead));
			}

			// Convert the StringBuilder content to a String
			fileContent = sb.toString();
			System.out.println("File Content:");
			System.out.println(fileContent);

		} catch (IOException e) {
			e.printStackTrace();
		} finally {
			try {
				// Close the FileInputStream
				if (fis != null) {
					fis.close();
				}
			} catch (IOException ex) {
				ex.printStackTrace();
			}
		}

		RestAssured.baseURI = "http://10.63.39.201:8181/RayMedi_HQ";

		// Send POST request
		Response response = RestAssured.given().header("Content-Type", "application/json").header("Cookie", getAuth())
				.body(fileContent).when().post("/rest/purchase/raisePO").then()

				.extract().response();

		// Print response
		System.out.println("Response Body:");
		responsecontent = response.getBody().asString();
		try (FileOutputStream fos = new FileOutputStream(
				"C:\\Users\\akilan-18633\\Desktop\\WorkSpace\\TESTAUTOMATION\\data\\poresbody.json")) {
			// Convert the string into bytes and write to the file
			fos.write(responsecontent.getBytes());
			System.out.println("Data has been written to the file.");
		} catch (IOException e) {
			e.printStackTrace();
		}
		String zipFilePath = "C:\\Users\\akilan-18633\\Desktop\\WorkSpace\\TESTAUTOMATION\\data\\poresbody.zip";
		Path sourcePath = Paths
				.get("C:\\Users\\akilan-18633\\Desktop\\WorkSpace\\TESTAUTOMATION\\data\\poresbody.json");
		try (FileOutputStream fos = new FileOutputStream(zipFilePath);
				ZipOutputStream zos = new ZipOutputStream(fos);
				FileInputStream fis = new FileInputStream(sourcePath.toFile().toString())) {

			// Create a ZipEntry for the file to be zipped
			ZipEntry zipEntry = new ZipEntry(sourcePath.getFileName().toString());
			zos.putNextEntry(zipEntry);

			// Buffer for reading the file
			byte[] buffer = new byte[4045];
			int length;

			// Read the file and write its content to the zip output stream
			while ((length = fis.read(buffer)) > 0) {
				zos.write(buffer, 0, length);
			}

			// Close the current zip entry
			zos.closeEntry();
			System.out.println("File zipped successfully: " + zipFilePath);

		} catch (IOException e) {
			e.printStackTrace();
		}
	}

}
