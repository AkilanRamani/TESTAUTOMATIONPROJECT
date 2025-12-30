package JDBCAutomation;

import java.awt.BorderLayout;
import java.awt.Dimension;
import java.awt.image.BufferedImage;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.FileWriter;
import java.io.IOException;
import java.io.InputStream;
import java.io.Reader;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.sql.Timestamp;
import java.sql.Types;
import java.util.UUID;

import javax.imageio.ImageIO;
import javax.swing.ImageIcon;
import javax.swing.JFrame;
import javax.swing.JLabel;

import org.testng.annotations.Test;

import com.mysql.cj.jdbc.Clob;

public class ImageTest {
	
	@Test
	public void writeImageData() {

		String url = "jdbc:mysql://localhost:3306/sqlshackmergedemo";
		String user = "root";
		String password = "Akilan@12345";

		Connection connection = null;
		PreparedStatement pstmt = null;
		ResultSet rs = null;

		try {
			// Load the JDBC driver (not needed for JDBC 4.0 and later)
			Class.forName("com.mysql.cj.jdbc.Driver");

			// Establish the connection
			connection = DriverManager.getConnection(url, user, password);

			// SQL query to retrieve an image
			String sql = "SELECT image_data FROM images WHERE name = ?";

			// Prepare the statement
			pstmt = connection.prepareStatement(sql);
			pstmt.setString(1, "samplepicture");

			// Execute the query
			rs = pstmt.executeQuery();

			if (rs.next()) {
				// Retrieve the image data
				InputStream is = rs.getBinaryStream("image_data");

				// Write the image to a file
				FileOutputStream fos = new FileOutputStream(
						"C:\\Users\\akilan-18633\\Desktop\\WorkSpace\\TESTAUTOMATION\\data\\sampleimagedata.jpg");

				byte[] buffer = new byte[1024];
				int bytesRead;

				while ((bytesRead = is.read(buffer)) != -1) {
					fos.write(buffer, 0, bytesRead);
				}

				fos.close();
				System.out.println("Image retrieved and saved successfully!");
			} else {
				System.out.println("Image not found.");
			}

		} catch (ClassNotFoundException e) {
			e.printStackTrace();
			System.out.println("JDBC Driver not found.");
		} catch (SQLException e) {
			e.printStackTrace();
		} catch (IOException e) {
			e.printStackTrace();
		} finally {
			// Close resources
			try {
				if (rs != null)
					rs.close();
				if (pstmt != null)
					pstmt.close();
				if (connection != null)
					connection.close();
			} catch (SQLException e) {
				e.printStackTrace();
			}

		}
	}

	@Test
	public void imageStorageinDB() {

		String url = "jdbc:mysql://localhost:3306/sqlshackmergedemo";
		String user = "root";
		String password = "Akilan@12345";

		Connection connection = null;
		PreparedStatement pstmt = null;

		try {
			// Load the JDBC driver (not needed for JDBC 4.0 and later)
			Class.forName("com.mysql.cj.jdbc.Driver");

			// Establish the connection
			connection = DriverManager.getConnection(url, user, password);

			// SQL query to insert an image
			String sql = "INSERT INTO images (name, image_data) VALUES (?, ?)";

			// Prepare the statement
			pstmt = connection.prepareStatement(sql);

			// Set the name of the image
			pstmt.setString(1, "samplepicture");

			// Read the image file
			FileInputStream fis = new FileInputStream(
					"C:\\Users\\akilan-18633\\Desktop\\WorkSpace\\TESTAUTOMATION\\data\\SamplePicture.jpg");

			// Set the image data as a BLOB
			pstmt.setBinaryStream(2, fis,
					(int) new java.io.File(
							"C:\\Users\\akilan-18633\\Desktop\\WorkSpace\\TESTAUTOMATION\\data\\SamplePicture.jpg")
							.length());

			// Execute the update
			pstmt.executeUpdate();

			System.out.println("Image stored successfully!");

		} catch (ClassNotFoundException e) {
			e.printStackTrace();
			System.out.println("JDBC Driver not found.");
		} catch (SQLException e) {
			e.printStackTrace();
		} catch (IOException e) {
			e.printStackTrace();
		} finally {
			// Close resources
			try {
				if (pstmt != null)
					pstmt.close();
				if (connection != null)
					connection.close();
			} catch (SQLException e) {
				e.printStackTrace();
			}
		}

	}

	@Test
	public void imageSizeTypeExtension() {

		String url = "jdbc:mysql://localhost:3306/sqlshackmergedemo";
		String user = "root";
		String password = "Akilan@12345";

		String alterTableSQL = "ALTER TABLE images MODIFY COLUMN image_data LONGBLOB";

		try {
			// Establishing the connection
			Connection conn = DriverManager.getConnection(url, user, password);

			// Creating a statement object
			Statement stmt = conn.createStatement();

			// Executing the SQL statement
			stmt.executeUpdate(alterTableSQL);

			System.out.println("Column altered successfully.");

			// Closing the connection
			conn.close();
		} catch (SQLException e) {
			e.printStackTrace();
		}
	}

	public InputStream imageFetcher(String imageName) {

		String url = "jdbc:mysql://localhost:3306/sqlshackmergedemo";
		String user = "root";
		String password = "Akilan@12345";

		Connection connection = null;
		PreparedStatement pstmt = null;
		ResultSet rs = null;
		InputStream imageStream = null;

		try {
			// Load the JDBC driver (not needed for JDBC 4.0 and later)
			Class.forName("com.mysql.cj.jdbc.Driver");

			// Establish the connection
			connection = DriverManager.getConnection(url, user, password);

			// SQL query to retrieve an image
			String sql = "SELECT image_data FROM images WHERE name = ?";

			// Prepare the statement
			pstmt = connection.prepareStatement(sql);
			// Creates a PreparedStatement object for sendingparameterized SQL statements to
			// the database.
			pstmt.setString(1, imageName);

			// Execute the query
			rs = pstmt.executeQuery();

			if (rs.next()) {
				// Retrieve the image data
				imageStream = rs.getBinaryStream("image_data");
			}

		} catch (ClassNotFoundException e) {
			e.printStackTrace();
			System.out.println("JDBC Driver not found.");
		} catch (SQLException e) {
			e.printStackTrace();
		} finally {
			// Close resources
			try {
				if (rs != null)
					rs.close();
				if (pstmt != null)
					pstmt.close();
				if (connection != null)
					connection.close();
			} catch (SQLException e) {
				e.printStackTrace();
			}
		}

		return imageStream;
	}

	@Test
	public void imageViewer() {

		InputStream imageStream = imageFetcher("samplepicture");

		if (imageStream != null) {
			try {
				// Read the image from the InputStream
				BufferedImage image = ImageIO.read(imageStream);

				// Create a JFrame to display the image
				JFrame frame = new JFrame("Image Viewer");
				frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
				Dimension d = new Dimension(image.getWidth(), image.getHeight());

				frame.setSize(d);

				// Create a JLabel to hold the image
				JLabel label = new JLabel(new ImageIcon(image));
				frame.getContentPane().add(label, BorderLayout.CENTER);

				// Display the frame
				frame.setVisible(true);

			} catch (IOException e) {
				e.printStackTrace();
				System.out.println("Error reading image from stream.");
			}
		} else {
			System.out.println("Image not found.");
		}
	}
	@Test
	public void imageStorage() {
		String url = "jdbc:mysql://localhost:3306/sqlshackmergedemo";
		String user = "root";
		String password = "Akilan@12345";
		
		 Connection connection = null;
	        PreparedStatement pstmt = null;

	        try {
	            // Establish the connection
	          connection = DriverManager.getConnection(url, user, password);
	            
	            // File path (this path is not used in this example)
	            String filePath = "C:\\Users\\akilan-18633\\Desktop\\WorkSpace\\TESTAUTOMATION\\data\\pexels-photo-1640777.jpeg";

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
	            System.out.println("Generated UUID: " + uuid);

	            // SQL query to insert data
	            String sql = "INSERT INTO HQ_ITEM_IMAGE_MAPPING (HQ_ITEM_CODE, GSS_FILE_ID, GSS_FILE_NAME, CRT_BY, CRT_DT_TIME, UPD_BY, UPD_DT_TIME, STATUS, A_ID, LIST_ID) "
	                       + "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";

	            // Prepare and execute the SQL statement
	            pstmt = connection.prepareStatement(sql); {
	                pstmt.setInt(1, 31); // Replace with actual value
	                pstmt.setString(2, uuid.toString()); // Set the UUID as GSS_FILE_ID
	                pstmt.setString(3, uuid.toString() + ".jpeg"); // Set the file name
	                pstmt.setString(4, "Autouser"); // CRT_BY
	                pstmt.setTimestamp(5, new Timestamp(System.currentTimeMillis())); // CRT_DT_TIME
	                pstmt.setString(6, "Autouser"); // UPD_BY
	                pstmt.setTimestamp(7, new Timestamp(System.currentTimeMillis())); // UPD_DT_TIME
	                pstmt.setInt(8, 1); // STATUS
	                pstmt.setInt(9, 1); // A_ID
	                pstmt.setInt(10, 19206); // LIST_ID

	                pstmt.executeUpdate();
	                System.out.println("Data inserted successfully with UUID: " + uuid);
	            }

	        } catch (NoSuchAlgorithmException e) {
	            e.printStackTrace();
	            System.out.println("Error generating hash: " + e.getMessage());
	        } catch (SQLException e) {
	            e.printStackTrace();
	            System.out.println("SQL Error: " + e.getMessage());
	        } finally {
	            // Close resources
	            try {
	                if (connection != null && !connection.isClosed()) {
	                    connection.close();
	                }
	            } catch (SQLException e) {
	                e.printStackTrace();
	            }
	        }
	    }
	

	@Test
	public void storeFileInDB() {
		String url = "jdbc:mysql://localhost:3306/sqlshackmergedemo";
		String user = "root";
		String password = "Akilan@12345";

		File file = new File("C:\\Users\\akilan-18633\\Desktop\\WorkSpace\\TESTAUTOMATION\\data\\mfile.txt");

		// SQL statement to insert file data
		String sql = "INSERT INTO files (name , file_data) VALUES (?,?)"; // Replace your_table and file_data

		try (Connection conn = DriverManager.getConnection(url, user, password);
				FileInputStream fis = new FileInputStream(file);
				PreparedStatement pstmt = conn.prepareStatement(sql)) {
			pstmt.setString(1, "ImageFile");

			// Set the file data in the PreparedStatement
			pstmt.setBinaryStream(2, fis, (int) file.length());

			// Execute the statement
			pstmt.executeUpdate();
			System.out.println("File stored successfully in the database.");

		} catch (SQLException | IOException e) {
			e.printStackTrace();
		}
	}

	@Test
	public void retrieveFileInDB() {

		String url = "jdbc:mysql://localhost:3306/sqlshackmergedemo";
		String user = "root";
		String password = "Akilan@12345";

		String sql = "SELECT file_data FROM files WHERE id = ?"; // Replace your_table and file_data

		// The ID of the row containing the file
		int fileId = 1; // Replace with the actual ID

		// The path to save the retrieved file
		String outputFilePath = "C:\\Users\\akilan-18633\\Desktop\\WorkSpace\\TESTAUTOMATION\\data\\outputfiledata.txt"; // Replace

		try (Connection conn = DriverManager.getConnection(url, user, password);
				PreparedStatement pstmt = conn.prepareStatement(sql)) {

			// Set the ID parameter in the query
			pstmt.setInt(1, fileId);

			try (ResultSet rs = pstmt.executeQuery()) {
				if (rs.next()) { // true
					// Retrieve the file data as a binary stream
					try (InputStream input = rs.getBinaryStream("file_data");
							FileOutputStream output = new FileOutputStream(outputFilePath)) {
						byte[] buffer = new byte[4096];
						int bytesRead;
						while ((bytesRead = input.read(buffer)) != -1) {
							output.write(buffer, 0, bytesRead);
						}
						System.out.println("File retrieved and saved successfully.");
					} catch (IOException e) {
						e.printStackTrace();
					}
				} else {
					System.out.println("No record found with the specified ID.");
				}
			}
		} catch (SQLException e) {
			e.printStackTrace();
		}

	}

	@Test
	public void retrieveFileinDB() {

		String url = "jdbc:mysql://localhost:3306/sqlshackmergedemo";
		String user = "root";
		String password = "Akilan@12345";
		Connection connection = null;

		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			connection = DriverManager.getConnection(url, user, password);

			PreparedStatement ps = connection.prepareStatement("select * from files");
			ResultSet rs = ps.executeQuery();
			rs.next();// now on 1st row

			Clob c = (Clob) rs.getClob(3);
			Reader r = c.getCharacterStream();

			FileWriter fw = new FileWriter(
					"C:\\Users\\akilan-18633\\Desktop\\WorkSpace\\TESTAUTOMATION\\data\\fileretrieval.txt");

			int i;
			while ((i = r.read()) != -1) {
				fw.write((char) i);
			}
			fw.close();
			connection.close();

			System.out.println("success");

		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	@Test
	public void RetrieveClobFromDB() {

		String url = "jdbc:mysql://localhost:3306/sqlshackmergedemo";
		String user = "root";
		String password = "Akilan@12345";

		// SQL query to select the CLOB data
		String sql = "SELECT file_data FROM files WHERE id = ?"; // Replace your_table and text_data

		int fileId = 1; // Replace with the actual ID

		try (Connection conn = DriverManager.getConnection(url, user, password);
				PreparedStatement pstmt = conn.prepareStatement(sql)) {

			// Set the ID parameter in the query
			pstmt.setInt(1, fileId);

			try (ResultSet rs = pstmt.executeQuery()) {
				if (rs.next()) {
					// Retrieve the CLOB data as a Reader
					try (Reader reader = rs.getClob("file_data").getCharacterStream();
							BufferedReader bufferedReader = new BufferedReader(reader)) {

						String line;
						while ((line = bufferedReader.readLine()) != null) {
							System.out.println(line);
						}
						System.out.println("CLOB content retrieved successfully.");
					} catch (IOException e) {
						e.printStackTrace();
					}
				} else {
					System.out.println("No record found with the specified ID.");
				}
			}
		} catch (SQLException e) {
			e.printStackTrace();
		}

	}

	@Test
	public void filePathRetrieverFromTable() {

		String fileNameToCheck = "/home/test/GoFrugalRCM/tomcat/../GoFrugalHQ/NetTrade/Transactions/Export/102/20240802171858_20572_INDENT_MASTER_OUTLET.xml";

		Connection connection = null;
		PreparedStatement pstmt = null;
		ResultSet resultSet = null;
		
		String url = "jdbc:mysql://localhost:3306/sqlshackmergedemo";
		String user = "root";
		String password = "Akilan@12345";


		try {
			// Step 1: Establish the connection
			connection = DriverManager.getConnection(url, user, password);

			// Step 2: Prepare the SQL query to fetch the specified fields
			String sql = "SELECT OB_TRAN_ID, CALLING_TYPE, FILE_NAME, FILE_OUT_TYPE, FILE_SIZE, AHD_TRAN_ID, "
					+ "OB_MASTER_ID, CRT_BY, CRT_DT_TIME, PROCESS_TIME, POST_PROCESS_TIME, STATUS, REMARKS, "
					+ "TRANSACTION_ID, RECORD_COUNT, TSINT " + "FROM erp_outbound_logs WHERE FILE_NAME = ?";
			pstmt = connection.prepareStatement(sql);
			pstmt.setString(1, fileNameToCheck);

			// Step 3: Execute the query
			resultSet = pstmt.executeQuery();

			// Step 4: Process the result
			if (resultSet.next()) {
				// Retrieve and print each field's value
				int obTranId = resultSet.getInt("OB_TRAN_ID");
				String callingType = resultSet.getString("CALLING_TYPE");
				String fileName = resultSet.getString("FILE_NAME");
				String fileOutType = resultSet.getString("FILE_OUT_TYPE");
				int fileSize = resultSet.getInt("FILE_SIZE");
				int ahdTranId = resultSet.getInt("AHD_TRAN_ID");
				int obMasterId = resultSet.getInt("OB_MASTER_ID");
				String crtBy = resultSet.getString("CRT_BY");
				String crtDtTime = resultSet.getString("CRT_DT_TIME");
				int processTime = resultSet.getInt("PROCESS_TIME");
				int postProcessTime = resultSet.getInt("POST_PROCESS_TIME");
				String status = resultSet.getString("STATUS");
				String remarks = resultSet.getString("REMARKS");
				int transactionId = resultSet.getInt("TRANSACTION_ID");
				int recordCount = resultSet.getInt("RECORD_COUNT");
				String tsint = resultSet.getString("TSINT");

				// Print the values
				System.out.println("OB_TRAN_ID: " + obTranId);
				System.out.println("CALLING_TYPE: " + callingType);
				System.out.println("FILE_NAME: " + fileName);
				System.out.println("FILE_OUT_TYPE: " + fileOutType);
				System.out.println("FILE_SIZE: " + fileSize);
				System.out.println("AHD_TRAN_ID: " + ahdTranId);
				System.out.println("OB_MASTER_ID: " + obMasterId);
				System.out.println("CRT_BY: " + crtBy);
				System.out.println("CRT_DT_TIME: " + crtDtTime);
				System.out.println("PROCESS_TIME: " + processTime);
				System.out.println("POST_PROCESS_TIME: " + postProcessTime);
				System.out.println("STATUS: " + status);
				System.out.println("REMARKS: " + remarks);
				System.out.println("TRANSACTION_ID: " + transactionId);
				System.out.println("RECORD_COUNT: " + recordCount);
				System.out.println("TSINT: " + tsint);
			} else {
				System.out.println("File name is not present in the table.");
			}

		} catch (SQLException e) {
			e.printStackTrace();
		} finally {
			// Step 5: Close resources
			try {
				if (resultSet != null)
					resultSet.close();
				if (pstmt != null)
					pstmt.close();
				if (connection != null)
					connection.close();
			} catch (SQLException e) {
				e.printStackTrace();
			}
		}

	}
	@Test
	public void updateEmpSalary() throws ClassNotFoundException, SQLException {
		String url = "jdbc:mysql://localhost:3306/sqlshackmergedemo";
		String user = "root";
		String password = "Akilan@12345";
		Connection connection = null;

		try {

			Class.forName("com.mysql.cj.jdbc.Driver");
			connection = DriverManager.getConnection(url, user, password);
			CallableStatement cs = connection.prepareCall("{call updateEmpSalary(?,?)}");
			cs.setInt(1, 101);
			cs.setDouble(2, 0.1);
			cs.executeUpdate();
		} catch (Exception e) {
			System.out.println(e);
		} finally {
			try {
				connection.close();
			} catch (SQLException e) {
				System.out.println(e);
			}
		}

	}

	@Test
	public void storedProcInsert() throws ClassNotFoundException, SQLException {

		String url = "jdbc:mysql://localhost:3306/sqlshackmergedemo";
		String user = "root";
		String password = "Akilan@12345";
		Connection connection = null;

		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			connection = DriverManager.getConnection(url, user, password);

			CallableStatement stmt = connection.prepareCall("{call insertR(?,?)}");
			stmt.setInt(1, 101189);
			stmt.setString(2, "Amitish");
			stmt.execute();
		} catch (Exception e) {
			System.out.println(e);
		} finally {
			try {
				connection.close();
			} catch (SQLException e) {
				System.out.println(e);
			}
		}
	}

	@Test
	public void storedProcCreation() {

		String url = "jdbc:mysql://localhost:3306/sqlshackmergedemo";
		String user = "root";
		String password = "Akilan@12345";

		// SQL call to the stored procedure
		String sql = "{call InsertOrUpdateEmployee(?, ?, ?, ?)}";

		// Employee details
		int employeeId = 1;
		String employeeName = "AKILAN";
		double employeeSalary = 50000.00;

		// JDBC objects
		Connection conn = null;
		CallableStatement cstmt = null;

		try {
			// Establish the connection
			conn = DriverManager.getConnection(url, user, password);

			// Create the CallableStatement
			cstmt = conn.prepareCall(sql);

			// Set input parameters
			cstmt.setInt(1, employeeId);
			cstmt.setString(2, employeeName);
			cstmt.setBigDecimal(3, new java.math.BigDecimal(employeeSalary));

			// Register output parameter (operation result)
			cstmt.registerOutParameter(4, Types.VARCHAR);

			// Execute the stored procedure
			cstmt.execute();

			// Retrieve the output parameter (operation result)
			String operation = cstmt.getString(4);
			System.out.println("Operation: " + operation);

		} catch (SQLException e) {
			e.printStackTrace();
		} finally {
			// Clean up resources
			try {
				if (cstmt != null)
					cstmt.close();
				if (conn != null)
					conn.close();
			} catch (SQLException e) {
				e.printStackTrace();
			}
		}
	}

	@Test
	public void fetchDataInStoredProcedure() {
		String url = "jdbc:mysql://localhost:3306/sqlshackmergedemo";
		String user = "root";
		String password = "Akilan@12345";

		// SQL call to the stored procedure
		String sql = "{call GetEmployeeByPosition(?, ?)}"; // Replace with your stored procedure name

		Connection conn = null;
		CallableStatement cstmt = null;

		try {
			// Establish the connection
			conn = DriverManager.getConnection(url, user, password);

			// Create the CallableStatement
			cstmt = conn.prepareCall(sql);

			// Set input parameter (employee ID)
			cstmt.setString(1, "SP");

			// Register output parameter (employee name)
			cstmt.registerOutParameter(2, Types.VARCHAR);

			// Execute the stored procedure
			cstmt.execute();

			// Retrieve the output parameter (employee name)
			String employeeName = cstmt.getString(2);
			System.out.println("Employee Name: " + employeeName);

		} catch (SQLException e) {
			e.printStackTrace();
		} finally {
			// Clean up resources
			try {
				if (cstmt != null)
					cstmt.close();
				if (conn != null)
					conn.close();
			} catch (SQLException e) {
				e.printStackTrace();
			}
		}

	}

	@Test
	public void storedProcCreate() {
		String url = "jdbc:mysql://localhost:3306/sqlshackmergedemo";
		String user = "root";
		String password = "Akilan@12345";

		String createProcedureSQL = "CREATE PROCEDURE AddEmployee(" + "    IN emp_id INT,"
				+ "    IN emp_name VARCHAR(100)," + "    IN emp_salary DECIMAL(10, 2)" + ") " + "BEGIN "
				+ "    INSERT INTO employeesdata (emp_id, emp_name, emp_salary) "
				+ "    VALUES (emp_id, emp_name, emp_salary); " + "END";

		// JDBC objects
		Connection conn = null;
		Statement stmt = null;

		try {
			// Establish the connection
			conn = DriverManager.getConnection(url, user, password);

			// Create the statement
			stmt = conn.createStatement();

			// Execute the SQL to create the stored procedure
			stmt.execute(createProcedureSQL);

			System.out.println("Stored procedure 'AddEmployee' created successfully!");

		} catch (SQLException e) {
			e.printStackTrace();
		} finally {
			// Clean up resources
			try {
				if (stmt != null)
					stmt.close();
				if (conn != null)
					conn.close();
			} catch (SQLException e) {
				e.printStackTrace();
			}
		}

	}


	
	


}
