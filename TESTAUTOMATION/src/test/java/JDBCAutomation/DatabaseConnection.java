package JDBCAutomation;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;

import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.io.InputStream;

import java.io.PrintWriter;
import java.math.BigDecimal;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.DatabaseMetaData;
import java.sql.Date;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Savepoint;
import java.sql.Statement;
import java.sql.Timestamp;
import java.sql.Types;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Properties;
import java.util.Random;
import java.util.Set;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;

import javax.sql.RowSet;
import javax.sql.RowSetEvent;
import javax.sql.RowSetListener;
import javax.sql.rowset.CachedRowSet;
import javax.sql.rowset.FilteredRowSet;
import javax.sql.rowset.JdbcRowSet;
import javax.sql.rowset.JoinRowSet;
import javax.sql.rowset.Predicate;
import javax.sql.rowset.RowSetProvider;
import javax.sql.rowset.WebRowSet;

import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;
import javax.xml.transform.Transformer;
import javax.xml.transform.TransformerFactory;
import javax.xml.transform.dom.DOMSource;
import javax.xml.transform.stream.StreamResult;

import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.NodeList;

import com.mysql.cj.jdbc.result.ResultSetMetaData;
import com.zaxxer.hikari.HikariConfig;
import com.zaxxer.hikari.HikariDataSource;

import oracle.jdbc.pool.OracleConnectionPoolDataSource;

public class DatabaseConnection {	

	Properties prop = null;
	InputStream input = null;
	String connectionUrl = null;
	String user = null;
	String password = null;
	String audusername = null;
	String RESULT_FILE_PATH = null;
	String LOG_FILE = null;
	private HikariDataSource dataSource = null;
	private String AUTH_USERNAME = null;
	private String AUTH_PASSWORD = null;

	public Properties getPropertiesFromConfig() throws IOException {
		prop = new Properties();

		try {
			// Load the properties file
			input = new FileInputStream(
					"C:\\Users\\akilan-18633\\Desktop\\WorkSpace\\TESTAUTOMATION\\data\\dbconfig.properties");
			prop.load(input);

		} catch (IOException ex) {
			ex.printStackTrace();
		} finally {
			if (input != null) {
				try {
					input.close();
				} catch (IOException e) {
					e.printStackTrace();
				}
			}
		}
		return prop;

	}

	@BeforeTest
	public void loadDBCredentials() throws IOException {

		prop = getPropertiesFromConfig();
		connectionUrl = prop.getProperty("connectionUrl");
		user = prop.getProperty("username");
		password = prop.getProperty("password");
		audusername = prop.getProperty("audusername");

	}

	@Test
	public void fetchDataFromTheTable() throws IOException {

		Connection con = null;
		Statement stmt = null;
		ResultSet rs = null;

		try {
			// Step 1: Load the MySQL JDBC driver
			// Class.forName("com.mysql.cj.jdbc.Driver");
			Class.forName("oracle.jdbc.OracleDriver");

			// Step 2: Establish the connection
			con = DriverManager.getConnection(connectionUrl, user, password);

			// Step 3: Create a statement object
			stmt = con.createStatement();
			String query = "SELECT * FROM HQ_SP_CNG_MAST ORDER BY HSCH_CHANGE_ID, CHANGE_TIME DESC";
			rs = stmt.executeQuery(query);

			java.sql.ResultSetMetaData metaData = rs.getMetaData();
			int columnCount = metaData.getColumnCount();

			// Print column names
			System.out.println("Column Names:");
			for (int i = 1; i <= columnCount; i++) {
				System.out.print(metaData.getColumnName(i) + "\t");
			}
			System.out.println();

			// Print row data
			System.out.println("Row Data:");
			while (rs.next()) {
				for (int i = 1; i <= columnCount; i++) {
					System.out.print(rs.getString(i) + "\t");
				}
				System.out.println();
			}
		} catch (ClassNotFoundException e) {
			System.out.println("JDBC Driver not found: " + e.getMessage());
		} catch (SQLException e) {
			System.out.println("SQL Error: " + e.getMessage());
		} finally {
			// Step 5: Close the resources
			try {
				if (rs != null)
					rs.close();
				if (stmt != null)
					stmt.close();
				if (con != null)
					con.close();
			} catch (SQLException e) {
				System.out.println("Error closing resources: " + e.getMessage());
			}
		}
	}

	@Test
	public void setTransaction() throws FileNotFoundException, IOException, ClassNotFoundException {
		Connection con = null;
		PreparedStatement pstmt = null;
		ResultSet rs = null;
		try {
			// Load the Oracle JDBC driver
			Class.forName("oracle.jdbc.OracleDriver");

			// Establish connection
			con = DriverManager.getConnection(connectionUrl, user, password);

			// Disable auto-commit mode
			con.setAutoCommit(false);

			// Create SQL query
			String sql = "INSERT INTO hq_prod_cat (CAT_ID, HPC_VERTICAL_ID, CAT_NAME, ALLOWINCREASERATE, DEFAULTCODE, OCTROI, CRT_BY, CRT_DT_TIME) VALUES (?, ?, ?, ?, ?, ?, ?, ?)";

			// Prepare statement
			pstmt = con.prepareStatement(sql);
			pstmt.setInt(1, 15); // CAT_ID
			pstmt.setInt(2, 49); // HPC_VERTICAL_ID
			pstmt.setString(3, "total-0987"); // CAT_NAME
			pstmt.setInt(4, 0); // ALLOWINCREASERATE
			pstmt.setInt(5, 0); // DEFAULTCODE
			pstmt.setInt(6, 0); // OCTROI
			pstmt.setString(7, "Autouser"); // CRT_BY
			pstmt.setTimestamp(8, new java.sql.Timestamp(System.currentTimeMillis())); // CRT_DT_TIME

			// Execute the insert operation
			int affectedRows = pstmt.executeUpdate();
			System.out.println("Rows inserted: " + affectedRows);

			// Commit the transaction
			con.commit();
			System.out.println("Transaction committed successfully.");
			pstmt.close();
			String selectSql = "SELECT * FROM hq_prod_cat WHERE CAT_ID = ?";
			pstmt = con.prepareStatement(selectSql);
			pstmt.setInt(1, 15); // Replace with the actual CAT_ID used for insertion

			rs = pstmt.executeQuery();

			while (rs.next()) {
				// Process the result set
				int catId = rs.getInt("CAT_ID");
				int hpcVerticalId = rs.getInt("HPC_VERTICAL_ID");
				String catName = rs.getString("CAT_NAME");
				int allowIncreaseRate = rs.getInt("ALLOWINCREASERATE");
				int defaultCode = rs.getInt("DEFAULTCODE");
				int octroi = rs.getInt("OCTROI");
				String crtBy = rs.getString("CRT_BY");
				java.sql.Timestamp crtDtTime = rs.getTimestamp("CRT_DT_TIME");

				// Print or use the fetched data
				System.out.println("CAT_ID: " + catId);
				System.out.println("HPC_VERTICAL_ID: " + hpcVerticalId);
				System.out.println("CAT_NAME: " + catName);
				System.out.println("ALLOWINCREASERATE: " + allowIncreaseRate);
				System.out.println("DEFAULTCODE: " + defaultCode);
				System.out.println("OCTROI: " + octroi);
				System.out.println("CRT_BY: " + crtBy);
				System.out.println("CRT_DT_TIME: " + crtDtTime);
			}

		} catch (SQLException | ClassNotFoundException e) {
			// Rollback in case of an error
			if (con != null) {
				try {
					con.rollback();
					System.out.println("Transaction rolled back.");
				} catch (SQLException rollbackEx) {
					rollbackEx.printStackTrace();
				}
			}
			e.printStackTrace();
		} finally {
			// Clean up resources
			try {
				if (pstmt != null)
					pstmt.close();
				if (rs != null)
					rs.close();
				if (con != null) {
					con.setAutoCommit(true); // Restore auto-commit mode
					con.close();
				}
			} catch (SQLException ex) {
				ex.printStackTrace();
			}
		}

	}

	@Test
	public void deleteRecords() {

		Connection con = null;
		Statement stmt = null;

		try {
			// Step 1: Establish connection
			con = DriverManager.getConnection(connectionUrl, user, password);

			// Step 2: Create statement object
			stmt = con.createStatement();

			// Step 3: Execute DELETE statement
			String sql = "DELETE FROM HQ_PROD_CAT WHERE CAT_ID = 12"; // Adjust the table name
			int rowsAffected = stmt.executeUpdate(sql);

			System.out.println("Rows deleted: " + rowsAffected);
		} catch (SQLException e) {
			e.printStackTrace();
		} finally {
			// Step 4: Clean up resources
			try {
				if (stmt != null)
					stmt.close();
				if (con != null)
					con.close();
			} catch (SQLException ex) {
				ex.printStackTrace();
			}
		}
	}

	@Test
	public void deleteSpecificRecord() {

		Connection con = null;
		PreparedStatement pstmt = null;

		try {
			// Step 1: Establish connection
			con = DriverManager.getConnection(connectionUrl, user, password);

			// Step 2: Create SQL DELETE statement with a parameter
			String sql = "DELETE FROM hq_prod_cat WHERE cat_id = ?";
			pstmt = con.prepareStatement(sql);
			pstmt.setInt(1, 10); // Specify the ID of the record to delete

			// Step 3: Execute DELETE statement
			int rowsAffected = pstmt.executeUpdate();

			System.out.println("Rows deleted: " + rowsAffected);
		} catch (SQLException e) {
			e.printStackTrace();
		} finally {
			// Step 4: Clean up resources
			try {
				if (pstmt != null)
					pstmt.close();
				if (con != null)
					con.close();
			} catch (SQLException ex) {
				ex.printStackTrace();
			}
		}
	}

	@Test
	public void commitTransaction() {

		PreparedStatement pstmt = null;
		Connection con = null;
		Statement stmt = null;

		ResultSet rs = null;
		try {
			// Step 1: Establish connection
			con = DriverManager.getConnection(connectionUrl, user, password);

			con.setAutoCommit(false);

			stmt = con.createStatement();
			String sql = "update hq_prod_cat  set CAT_NAME  = ? WHERE CAT_ID = ?";
			pstmt = con.prepareStatement(sql);
			pstmt.setString(1, "Test"); // Set the new position
			pstmt.setInt(2, 4);
			int a = pstmt.executeUpdate();

			System.out.println("The Number of Rows updated is :" + a);
			con.commit();
			pstmt.close();
			String selectSql = "SELECT * FROM hq_prod_cat WHERE CAT_ID = ?";
			pstmt = con.prepareStatement(selectSql);
			pstmt.setInt(1, 4); // Replace with the actual CAT_ID used for insertion

			rs = pstmt.executeQuery();

			while (rs.next()) {
				// Process the result set
				int catId = rs.getInt("CAT_ID");
				int hpcVerticalId = rs.getInt("HPC_VERTICAL_ID");
				String catName = rs.getString("CAT_NAME");
				int allowIncreaseRate = rs.getInt("ALLOWINCREASERATE");
				int defaultCode = rs.getInt("DEFAULTCODE");
				int octroi = rs.getInt("OCTROI");
				String crtBy = rs.getString("CRT_BY");
				java.sql.Timestamp crtDtTime = rs.getTimestamp("CRT_DT_TIME");

				// Print or use the fetched data
				System.out.println("CAT_ID: " + catId);
				System.out.println("HPC_VERTICAL_ID: " + hpcVerticalId);
				System.out.println("CAT_NAME: " + catName);
				System.out.println("ALLOWINCREASERATE: " + allowIncreaseRate);
				System.out.println("DEFAULTCODE: " + defaultCode);
				System.out.println("OCTROI: " + octroi);
				System.out.println("CRT_BY: " + crtBy);
				System.out.println("CRT_DT_TIME: " + crtDtTime);
			}

			System.out.println("Transaction Committed SuccessFully");
		} catch (SQLException e) {
			// Step 6: Rollback the transaction in case of an error
			try {
				if (con != null) {
					con.rollback();
					System.out.println("Transaction rolled back due to an error.");
				}
			} catch (SQLException rollbackEx) {
				rollbackEx.printStackTrace();
			}
			e.printStackTrace();
		} finally {
			// Step 7: Clean up resources
			try {
				if (rs != null)
					rs.close();
				if (stmt != null)
					stmt.close();
				if (con != null) {
					con.setAutoCommit(true); // Restore auto-commit mode
					con.close();
				}
			} catch (SQLException ex) {
				ex.printStackTrace();
			}

		}
	}

	@Test
	public void executeUpdate() {

		Connection con = null;
		PreparedStatement pstmt = null;

		try {
			// Step 1: Establish connection
			con = DriverManager.getConnection(connectionUrl, user, password);

			con.setAutoCommit(false);

			// Step 2: Create SQL UPDATE statement with placeholders
			String sql = "update hq_prod_cat set CAT_NAME   = ? where CAT_ID= ?";
			pstmt = con.prepareStatement(sql);

			// Step 3: Set parameters
			pstmt.setString(1, "Food category"); // Set the new position
			pstmt.setInt(2, 6); // Set the ID of the employee to update

			// Step 4: Execute the update
			int rowsAffected = pstmt.executeUpdate();
			System.out.println("Rows updated: " + rowsAffected);

			con.commit();
			System.out.println("Transaction updated SuccessFully");

		} catch (SQLException e) {
			// Step 6: Rollback the transaction in case of an error
			try {
				if (con != null) {
					con.rollback();
					System.out.println("Transaction rolled back due to an error.");
				}
			} catch (SQLException rollbackEx) {
				rollbackEx.printStackTrace();
			}
			e.printStackTrace();
		} finally {
			// Step 7: Clean up resources
			try {
				if (pstmt != null)
					pstmt.close();
				if (con != null) {
					con.setAutoCommit(true); // Restore auto-commit mode
					con.close();
				}
			} catch (SQLException ex) {
				ex.printStackTrace();
			}

		}
	}

	@Test
	public void fetchRecordsUsingColumnNames() {
		Connection con = null;
		PreparedStatement pstmt = null;
		ResultSet rs = null;

		try {
			// Load the Oracle JDBC driver
			Class.forName("oracle.jdbc.OracleDriver");

			// Establish connection
			con = DriverManager.getConnection(connectionUrl, user, password);

			// Fetch record(s) from the table
			String selectSql = "SELECT CP_ID, RETAIL_OUTLET_ID, REQD_STOCK, RECO_STOCK, BAL_ORDER_QTY, UOM_TYPE, UOM_QTY, CONV_FACTOR, DC_ID, PUF_QTY, PUF_CONV_QTY, TOTAL_INDENT_QTY, CP_DATE FROM hq_cp_dtl";
			pstmt = con.prepareStatement(selectSql);

			rs = pstmt.executeQuery();

			// Iterate through the ResultSet
			while (rs.next()) {
				// Retrieve data for each column
				int cpId = rs.getInt("CP_ID");
				int retailOutletId = rs.getInt("RETAIL_OUTLET_ID");
				int reqdStock = rs.getInt("REQD_STOCK");
				int recoStock = rs.getInt("RECO_STOCK");
				int balOrderQty = rs.getInt("BAL_ORDER_QTY");
				String uomType = rs.getString("UOM_TYPE");
				int uomQty = rs.getInt("UOM_QTY");
				int convFactor = rs.getInt("CONV_FACTOR");
				int dcId = rs.getInt("DC_ID");
				int pufQty = rs.getInt("PUF_QTY");
				int pufConvQty = rs.getInt("PUF_CONV_QTY");
				int totalIndentQty = rs.getInt("TOTAL_INDENT_QTY");
				java.sql.Timestamp cpDate = rs.getTimestamp("CP_DATE");

				// Print or use the fetched data
				System.out.println("CP_ID: " + cpId);
				System.out.println("RETAIL_OUTLET_ID: " + retailOutletId);
				System.out.println("REQD_STOCK: " + reqdStock);
				System.out.println("RECO_STOCK: " + recoStock);
				System.out.println("BAL_ORDER_QTY: " + balOrderQty);
				System.out.println("UOM_TYPE: " + uomType);
				System.out.println("UOM_QTY: " + uomQty);
				System.out.println("CONV_FACTOR: " + convFactor);
				System.out.println("DC_ID: " + dcId);
				System.out.println("PUF_QTY: " + pufQty);
				System.out.println("PUF_CONV_QTY: " + pufConvQty);
				System.out.println("TOTAL_INDENT_QTY: " + totalIndentQty);
				System.out.println("CP_DATE: " + cpDate);
			}

		} catch (SQLException | ClassNotFoundException e) {
			e.printStackTrace();
		} finally {
			// Clean up resources
			try {
				if (rs != null)
					rs.close();
				if (pstmt != null)
					pstmt.close();
				if (con != null)
					con.close();
			} catch (SQLException ex) {
				ex.printStackTrace();
			}
		}
	}

	@Test
	public void setTransactionLevel() {

		Connection con = null;
		PreparedStatement pstmt = null;

		try {
			// Step 1: Establish connection
			con = DriverManager.getConnection(connectionUrl, user, password);

			// Step 2: Check the transaction isolation level
			int isolationLevel = con.getTransactionIsolation();
			System.out.println(Connection.TRANSACTION_NONE);

			// Step 3: Determine if transactions are supported
			if (isolationLevel == Connection.TRANSACTION_NONE) {
				System.out.println("Transactions are not supported by this database.");
			} else {
				System.out.println("Transactions are supported. Isolation level: " + isolationLevel);
				try {
					// Establish connection

					con.setAutoCommit(false);
					// Prepare the SQL query with placeholders
					String sql = "INSERT INTO hq_invoice_type (HIT_PRODUCT_CODE, HIT_LOCAL_CODE, HIT_LOCAL_NAME) VALUES (?, ?, ?)";

					// Create PreparedStatement
					pstmt = con.prepareStatement(sql);

					// Set the values for the placeholders
					pstmt.setInt(1, 4); // HIT_PRODUCT_CODE
					pstmt.setInt(2, 0); // HIT_LOCAL_CODE
					pstmt.setString(3, "Retail Invoice"); // HIT_LOCAL_NAME

					// Execute the insert operation
					int affectedRows = pstmt.executeUpdate();
					System.out.println("Rows inserted: " + affectedRows);
				} catch (SQLException e) {
					// Step 6: Rollback the transaction in case of an error
					try {
						if (con != null) {
							con.rollback();
							System.out.println("Transaction rolled back due to an error.");
						}
					} catch (SQLException rollbackEx) {
						rollbackEx.printStackTrace();
					}
					e.printStackTrace();
				}
			}

		} catch (SQLException e) {
			e.printStackTrace();
		} finally {
			// Step 4: Clean up resources
			try {
				if (con != null)
					con.close();
			} catch (SQLException ex) {
				ex.printStackTrace();
			}
		}

	}

	@Test
	public void readTransactionCommitted() {

		Connection con = null;
		Connection conn2 = null;
		PreparedStatement pstmtInsert = null;
		PreparedStatement pstmtSelect = null;
		ResultSet rs = null;
		int rowsInserted = 0;

		try {
			// Step 1: Establish connection
			con = DriverManager.getConnection(connectionUrl, user, password);

			// Step 2: Set transaction isolation level to READ_COMMITTED
			con.setTransactionIsolation(Connection.TRANSACTION_READ_COMMITTED);

			// Step 3: Disable auto-commit mode
			con.setAutoCommit(false);

			// Step 4: Prepare and execute INSERT statement
			String insertSql = "INSERT INTO hq_invoice_type (HIT_PRODUCT_CODE, HIT_LOCAL_CODE, HIT_LOCAL_NAME) VALUES (?, ?, ?)";
			pstmtInsert = con.prepareStatement(insertSql);

			pstmtInsert.setInt(1, 6); // HIT_PRODUCT_CODE
			pstmtInsert.setInt(2, 0); // HIT_LOCAL_CODE
			pstmtInsert.setString(3, "Retail Invoice"); // HIT_LOCAL_NAME

			rowsInserted = pstmtInsert.executeUpdate();
			System.out.println("Rows inserted: " + rowsInserted);

			// Commit Transaction 1
			con.commit();
			System.out.println("Transaction 1 committed.");

			// Step 5: Open a new connection for the second transaction
			conn2 = DriverManager.getConnection(connectionUrl, user, password);
			conn2.setAutoCommit(false);
			conn2.setTransactionIsolation(Connection.TRANSACTION_READ_COMMITTED);

			// Prepare and execute SELECT statement
			String selectSql = "SELECT HIT_LOCAL_NAME FROM hq_invoice_type WHERE HIT_PRODUCT_CODE = ?";
			pstmtSelect = conn2.prepareStatement(selectSql);
			pstmtSelect.setInt(1, 6); // Use the correct HIT_PRODUCT_CODE for the SELECT query

			rs = pstmtSelect.executeQuery();

			if (rs.next()) {
				System.out.println("Transaction 2: Found record - " + rs.getString("HIT_LOCAL_NAME"));
			} else {
				System.out.println("Transaction 2: No record found (this may be due to isolation level).");
			}

			// Commit Transaction 2
			conn2.commit();
			System.out.println("Transaction 2 committed.");

		} catch (SQLException e) {
			// Rollback both transactions in case of an error
			try {
				if (con != null) {
					con.rollback();
					System.out.println("Transaction 1 rolled back due to an error.");
				}
				if (conn2 != null) {
					conn2.rollback();
					System.out.println("Transaction 2 rolled back due to an error.");
				}
			} catch (SQLException rollbackEx) {
				rollbackEx.printStackTrace();
			}
			e.printStackTrace();
		} finally {
			// Clean up resources
			try {
				if (rs != null)
					rs.close();
				if (pstmtInsert != null)
					pstmtInsert.close();
				if (pstmtSelect != null)
					pstmtSelect.close();
				if (con != null)
					con.close();
				if (conn2 != null)
					conn2.close();
			} catch (SQLException ex) {
				ex.printStackTrace();
			}
		}
	}

	@Test
	public void readCommitted() {
		Connection conn1 = null;
		Connection conn2 = null;

		try {
			// Load the JDBC driver
			Class.forName("oracle.jdbc.OracleDriver");

			// Transaction 1 - Insert a record but do not commit yet
			conn1 = DriverManager.getConnection(connectionUrl, user, password);
			conn1.setAutoCommit(false);
			conn1.setTransactionIsolation(Connection.TRANSACTION_READ_COMMITTED);

			String insertSQL = "INSERT INTO hq_invoice_type (HIT_PRODUCT_CODE, HIT_LOCAL_CODE, HIT_LOCAL_NAME) VALUES (?, ?, ?)";
			try (PreparedStatement pstmt1 = conn1.prepareStatement(insertSQL)) {
				pstmt1.setInt(1, 5);
				pstmt1.setInt(2, 0);
				pstmt1.setString(3, "Branch Transfer ");
				pstmt1.executeUpdate();
				System.out.println("Transaction 1: Inserted record but not committed.");
			}

			// Transaction 2 - Try to read the same record before Transaction 1 commits
			conn2 = DriverManager.getConnection(connectionUrl, user, password);
			conn2.setAutoCommit(false);
			conn2.setTransactionIsolation(Connection.TRANSACTION_READ_COMMITTED);

			String selectSQL = "SELECT HIT_PRODUCT_CODE, HIT_LOCAL_NAME FROM hq_invoice_type WHERE HIT_PRODUCT_CODE = ?";
			try (PreparedStatement pstmt2 = conn2.prepareStatement(selectSQL)) {
				pstmt2.setInt(1, 5);

				ResultSet rs = pstmt2.executeQuery();
				if (!rs.next()) {
					System.out.println("Transaction 2: No record found (as expected, due to isolation level).");
				} else {
					System.out.println("Transaction 2: Found record - " + rs.getString("HIT_LOCAL_NAME"));
				}
			}

			// Commit Transaction 1
			conn1.commit();
			System.out.println("Transaction 1: Committed.");

			// Transaction 2 - Read the data again after Transaction 1 commits
			try (PreparedStatement pstmt2 = conn2.prepareStatement(selectSQL)) {
				pstmt2.setInt(1, 5);

				ResultSet rs = pstmt2.executeQuery();
				if (rs.next()) {
					System.out.println("Transaction 2: Found record after commit - " + rs.getString("HIT_LOCAL_NAME"));
				}
			}

			// Commit Transaction 2
			conn2.commit();

		} catch (Exception e) {
			e.printStackTrace();
			try {
				if (conn1 != null) {
					conn1.rollback();
				}
				if (conn2 != null) {
					conn2.rollback();
				}
			} catch (SQLException ex) {
				ex.printStackTrace();
			}
		} finally {
			try {
				if (conn1 != null)
					conn1.close();
				if (conn2 != null)
					conn2.close();
			} catch (SQLException ex) {
				ex.printStackTrace();
			}
		}

	}

	@Test
	public void readUnCommitted() {

		Connection con = null;
		PreparedStatement pstmt = null;
		PreparedStatement pstmtSelect = null;
		ResultSet rs = null;

		try {
			// Step 1: Establish connection
			con = DriverManager.getConnection(connectionUrl, user, password);

			// Step 2: Set transaction isolation level to READ_COMMITTED
			con.setTransactionIsolation(Connection.TRANSACTION_READ_COMMITTED);

			// Step 3: Disable auto-commit mode
			con.setAutoCommit(false);

			// Step 4: Insert data into the database
			String insertSql = "INSERT INTO hq_invoice_type (HIT_PRODUCT_CODE, HIT_LOCAL_CODE, HIT_LOCAL_NAME) VALUES (?, ?, ?)";
			pstmt = con.prepareStatement(insertSql);
			pstmt.setInt(1, 8); // HIT_PRODUCT_CODE
			pstmt.setInt(2, 0); // HIT_LOCAL_CODE
			pstmt.setString(3, "CST Sales"); // HIT_LOCAL_NAME

			int rowsInserted = pstmt.executeUpdate();
			System.out.println("Rows inserted: " + rowsInserted);

			// Step 5: Read data at the READ_COMMITTED level
			String selectSql = "SELECT HIT_PRODUCT_CODE, HIT_LOCAL_NAME, HIT_LOCAL_CODE, HIT_CODE FROM hq_invoice_type WHERE HIT_PRODUCT_CODE = ?";
			pstmtSelect = con.prepareStatement(selectSql);
			pstmtSelect.setInt(1, 8); // HIT_PRODUCT_CODE

			rs = pstmtSelect.executeQuery();

			// Step 6: Process the result set
			while (rs.next()) {
				System.out.println("Product Code: " + rs.getInt("HIT_PRODUCT_CODE"));
				System.out.println("Local Name: " + rs.getString("HIT_LOCAL_NAME"));
				System.out.println("LOCAL CODE: " + rs.getInt("HIT_LOCAL_CODE"));
				System.out.println("HIT CODE: " + rs.getInt("HIT_CODE"));
			}

			// Commit the transaction
			con.commit();
			System.out.println("Transaction committed.");

		} catch (SQLException e) {
			// Rollback in case of error
			try {
				if (con != null && !con.getAutoCommit()) {
					con.rollback();
					System.out.println("Transaction rolled back due to an error.");
				}
			} catch (SQLException rollbackEx) {
				rollbackEx.printStackTrace();
			}
			e.printStackTrace();
		} finally {
			// Step 7: Clean up resources
			try {
				if (rs != null)
					rs.close();
				if (pstmt != null)
					pstmt.close();
				if (pstmtSelect != null)
					pstmtSelect.close();
				if (con != null) {
					con.setAutoCommit(true); // Restore auto-commit mode
					con.close();
				}
			} catch (SQLException ex) {
				ex.printStackTrace();
			}
		}
	}

	@Test
	public void serializableReadCommitted() {
		Connection conn1 = null;
		Connection conn2 = null;

		try {
			// Load the JDBC driver
			Class.forName("oracle.jdbc.OracleDriver");

			// Transaction 1 - Insert a record but do not commit yet
			conn1 = DriverManager.getConnection(connectionUrl, user, password);
			conn1.setAutoCommit(false);
			conn1.setTransactionIsolation(Connection.TRANSACTION_SERIALIZABLE);

			String insertSQL = "INSERT INTO hq_invoice_type (HIT_PRODUCT_CODE, HIT_LOCAL_CODE, HIT_LOCAL_NAME) VALUES (?, ?, ?)";
			try (PreparedStatement pstmt1 = conn1.prepareStatement(insertSQL)) {
				pstmt1.setInt(1, 9);
				pstmt1.setInt(2, 0);
				pstmt1.setString(3, "First Sales ");
				pstmt1.executeUpdate();
				System.out.println("Transaction 1: Inserted record but not committed.");
			}

			// Transaction 2 - Try to read the same record before Transaction 1 commits
			conn2 = DriverManager.getConnection(connectionUrl, user, password);
			conn2.setAutoCommit(false);
			conn2.setTransactionIsolation(Connection.TRANSACTION_SERIALIZABLE);

			String selectSQL = "SELECT HIT_PRODUCT_CODE, HIT_LOCAL_NAME FROM hq_invoice_type WHERE HIT_PRODUCT_CODE = ?";
			try (PreparedStatement pstmt2 = conn2.prepareStatement(selectSQL)) {
				pstmt2.setInt(1, 9);

				ResultSet rs = pstmt2.executeQuery();
				if (!rs.next()) {
					System.out.println("Transaction 2: No record found (as expected, due to isolation level).");
				} else {
					System.out.println("Transaction 2: Found record - " + rs.getString("HIT_LOCAL_NAME"));
				}
			}

			// Commit Transaction 1
			conn1.commit();
			System.out.println("Transaction 1: Committed.");

			// Transaction 2 - Read the data again after Transaction 1 commits
			try (PreparedStatement pstmt2 = conn2.prepareStatement(selectSQL)) {
				pstmt2.setInt(1, 9);

				ResultSet rs = pstmt2.executeQuery();
				if (rs.next()) {
					System.out.println("Transaction 2: Found record after commit - " + rs.getString("HIT_LOCAL_NAME"));
				}
			}

			// Commit Transaction 2
			conn2.commit();

		} catch (Exception e) {
			e.printStackTrace();
			try {
				if (conn1 != null) {
					conn1.rollback();
				}
				if (conn2 != null) {
					conn2.rollback();
				}
			} catch (SQLException ex) {
				ex.printStackTrace();
			}
		} finally {
			try {
				if (conn1 != null)
					conn1.close();
				if (conn2 != null)
					conn2.close();
			} catch (SQLException ex) {
				ex.printStackTrace();
			}
		}

	}

	@Test
	public void executeBatch() {

		Connection con = null;
		Statement stmt = null;

		try {
			// Step 1: Establish connection
			con = DriverManager.getConnection(connectionUrl, user, password);
			con.setAutoCommit(false); // Disable auto-commit for batch processing

			// Step 2: Create a Statement object
			stmt = con.createStatement();

			// Step 3: Add SQL commands to the batch
			stmt.addBatch(
					"INSERT INTO hq_prod_cat ( HPC_VERTICAL_ID, CAT_NAME, ALLOWINCREASERATE, DEFAULTCODE, OCTROI, CRT_BY, CRT_DT_TIME) VALUES (49, 'Test-Category', 0, 1, 0, 'HQ', TO_DATE('2024-08-31 00:00:00', 'YYYY-MM-DD HH24:MI:SS'))");
			stmt.addBatch(
					"INSERT INTO hq_prod_cat ( HPC_VERTICAL_ID, CAT_NAME, ALLOWINCREASERATE, DEFAULTCODE, OCTROI, CRT_BY, CRT_DT_TIME) VALUES (49, 'Clothing-Brand', 0, 1, 0, 'HQ', TO_DATE('2024-08-31 00:00:00', 'YYYY-MM-DD HH24:MI:SS'))");
			stmt.addBatch(
					"INSERT INTO hq_prod_cat ( HPC_VERTICAL_ID, CAT_NAME, ALLOWINCREASERATE, DEFAULTCODE, OCTROI, CRT_BY, CRT_DT_TIME) VALUES (49, 'Chocolate-Category', 0, 1, 0, 'HQ', TO_DATE('2024-08-31 00:00:00', 'YYYY-MM-DD HH24:MI:SS'))");
			stmt.addBatch(
					"INSERT INTO hq_prod_cat ( HPC_VERTICAL_ID, CAT_NAME, ALLOWINCREASERATE, DEFAULTCODE, OCTROI, CRT_BY, CRT_DT_TIME) VALUES (49, 'Shirts-Category', 0, 1, 0, 'HQ', TO_DATE('2024-08-31 00:00:00', 'YYYY-MM-DD HH24:MI:SS'))");
			stmt.addBatch(
					"INSERT INTO hq_prod_cat ( HPC_VERTICAL_ID, CAT_NAME, ALLOWINCREASERATE, DEFAULTCODE, OCTROI, CRT_BY, CRT_DT_TIME) VALUES (49, 'Vegetable-Category', 0, 1, 0, 'HQ', TO_DATE('2024-08-31 00:00:00', 'YYYY-MM-DD HH24:MI:SS'))");

			// Step 4: Execute the batch
			int[] updateCounts = stmt.executeBatch();

			// Print the result of each batch execution
			for (int count : updateCounts) {
				System.out.println("Rows affected: " + count);
			}

			// Commit the transaction
			con.commit();

			String readSql = "SELECT HPC_VERTICAL_ID, CAT_NAME, ALLOWINCREASERATE, DEFAULTCODE, OCTROI, CRT_BY, CRT_DT_TIME FROM hq_prod_cat";
			ResultSet rs = stmt.executeQuery(readSql);

			// Process the result set
			while (rs.next()) {
				int hpcVerticalId = rs.getInt("HPC_VERTICAL_ID");
				String catName = rs.getString("CAT_NAME");
				int allowIncreaseRate = rs.getInt("ALLOWINCREASERATE");
				int defaultCode = rs.getInt("DEFAULTCODE");
				int octroi = rs.getInt("OCTROI");
				String crtBy = rs.getString("CRT_BY");
				String crtDtTime = rs.getString("CRT_DT_TIME");

				// Print the fetched values
				System.out.println("HPC_VERTICAL_ID: " + hpcVerticalId);
				System.out.println("CAT_NAME: " + catName);
				System.out.println("ALLOWINCREASERATE: " + allowIncreaseRate);
				System.out.println("DEFAULTCODE: " + defaultCode);
				System.out.println("OCTROI: " + octroi);
				System.out.println("CRT_BY: " + crtBy);
				System.out.println("CRT_DT_TIME: " + crtDtTime);

			}

		} catch (SQLException e) {
			e.printStackTrace();
			try {
				if (con != null) {
					con.rollback(); // Rollback in case of error
					System.out.println("Transaction rolled back.");
				}
			} catch (SQLException ex) {
				ex.printStackTrace();
			}
		} finally {
			// Step 5: Clean up resources
			try {
				if (stmt != null)
					stmt.close();
				if (con != null)
					con.close();
			} catch (SQLException ex) {
				ex.printStackTrace();
			}
		}
	}

	@Test
	public void batchInsert() {

		Connection con = null;
		PreparedStatement pstmt = null;

		try {
			// Step 1: Establish connection
			con = DriverManager.getConnection(connectionUrl, user, password);

			// Step 2: Disable auto-commit mode
			con.setAutoCommit(false);

			// stmt.addBatch("INSERT INTO employees (name, position) VALUES ('Alice',
			// 'Developer')");

			// Step 3: Create SQL insert statement
			String insertSql = "INSERT INTO bh_sales ("
					+ "RETAIL_OUTLET_ID, MSM_SHOP_NAME, TODAY_SALES_TOTAL, YESTER_SALES_TOTAL, "
					+ "WEEK_SALES_TOTAL, LAST_WEEK_SALES_TOTAL, MONTH_SALES_TOTAL, LAST_MONTH_SALES_TOTAL, "
					+ "YEAR_SALES_TOTAL, LAST_YEAR_SALES_TOTAL, FIN_YEAR_SALES_TOTAL, LAST_FIN_YEAR_SALES_TOTAL, "
					+ "UPDATED_DT_TIME) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";
			pstmt = con.prepareStatement(insertSql);

			// Step 4: Add multiple insertions using addBatch()
			// Insert 1
			pstmt.setInt(1, 106);
			pstmt.setString(2, "DUBAI SUPERMARKET");
			pstmt.setInt(3, 0);
			pstmt.setInt(4, 0);
			pstmt.setInt(5, 0);
			pstmt.setInt(6, 11604);
			pstmt.setInt(7, 31160);
			pstmt.setDouble(8, 21154.11);
			pstmt.setDouble(9, 372870.15);
			pstmt.setInt(10, 0);
			pstmt.setDouble(11, 198028.15);
			pstmt.setInt(12, 0);
			pstmt.setTimestamp(13, Timestamp.valueOf("2024-08-31 11:52:42"));
			pstmt.addBatch();

			// Insert 2
			pstmt.setInt(1, 105);
			pstmt.setString(2, "BHARATH SUPERMARKET");
			pstmt.setInt(3, 0);
			pstmt.setInt(4, 0);
			pstmt.setInt(5, 0);
			pstmt.setInt(6, 12450);
			pstmt.setInt(7, 32420);
			pstmt.setDouble(8, 22165.33);
			pstmt.setDouble(9, 382910.35);
			pstmt.setInt(10, 0);
			pstmt.setDouble(11, 207830.55);
			pstmt.setInt(12, 0);
			pstmt.setTimestamp(13, Timestamp.valueOf("2024-08-31 12:15:00"));
			pstmt.addBatch();

			// Insert 3
			pstmt.setInt(1, 103);
			pstmt.setString(2, "CROWN SUPERMARKET");
			pstmt.setInt(3, 0);
			pstmt.setInt(4, 0);
			pstmt.setInt(5, 0);
			pstmt.setInt(6, 13400);
			pstmt.setInt(7, 34000);
			pstmt.setDouble(8, 23000.44);
			pstmt.setDouble(9, 395000.50);
			pstmt.setInt(10, 0);
			pstmt.setDouble(11, 218000.70);
			pstmt.setInt(12, 0);
			pstmt.setTimestamp(13, Timestamp.valueOf("2024-08-31 12:45:00"));
			pstmt.addBatch();

			// Insert 4
			pstmt.setInt(1, 107);
			pstmt.setString(2, "DELIGHT SUPERMARKET");
			pstmt.setInt(3, 0);
			pstmt.setInt(4, 0);
			pstmt.setInt(5, 0);
			pstmt.setInt(6, 14250);
			pstmt.setInt(7, 35200);
			pstmt.setDouble(8, 23999.99);
			pstmt.setDouble(9, 405000.60);
			pstmt.setInt(10, 0);
			pstmt.setDouble(11, 226500.99);
			pstmt.setInt(12, 0);
			pstmt.setTimestamp(13, Timestamp.valueOf("2024-08-31 13:15:00"));
			pstmt.addBatch();

			// Insert 5
			pstmt.setInt(1, 109);
			pstmt.setString(2, "EASYDAY SUPERMARKET");
			pstmt.setInt(3, 0);
			pstmt.setInt(4, 0);
			pstmt.setInt(5, 0);
			pstmt.setInt(6, 15000);
			pstmt.setInt(7, 36000);
			pstmt.setDouble(8, 24899.59);
			pstmt.setDouble(9, 415000.80);
			pstmt.setInt(10, 0);
			pstmt.setDouble(11, 235000.25);
			pstmt.setInt(12, 0);
			pstmt.setTimestamp(13, Timestamp.valueOf("2024-08-31 14:00:00"));
			pstmt.addBatch();

			// Step 5: Execute batch
			int[] rowsAffected = pstmt.executeBatch();
			System.out.println("Batch executed successfully, rows affected: " + rowsAffected.length);

			// Step 6: Commit the transaction
			con.commit();
			System.out.println("Transaction committed successfully.");

		} catch (SQLException e) {
			// Handle the SQL exception
			e.printStackTrace();
			try {
				if (con != null) {
					con.rollback();
					System.out.println("Transaction rolled back due to an error.");
				}
			} catch (SQLException rollbackEx) {
				rollbackEx.printStackTrace();
			}
		} finally {
			// Step 7: Clean up resources
			try {
				if (pstmt != null)
					pstmt.close();
				if (con != null)
					con.close();
			} catch (SQLException ex) {
				ex.printStackTrace();
			}
		}
	}

	@Test
	public void insertItemDtl() {
		Connection con = null;
		PreparedStatement pstmt = null;

		try {
			// Step 1: Establish connection
			con = DriverManager.getConnection(connectionUrl, user, password);

			// Step 2: Create SQL insert statement
			String insertSql = "INSERT INTO HQITEMDISTDTL "
					+ "(HQ_ITEM_CODE, HQ_DIST_CODE, MDM_DIST_NAME, ITEM_NAME, COST_PRICE, SELLING_PRICE, MRP, MARGIN, "
					+ "VALID_FROM, VALID_TO, LANDING_COST_FROM, LANDING_COST_TO, DISC_PER, PRODUCTION_COST, PACKING_COST, "
					+ "IS_APPROVED, SUPPLIER_ITEM_CODE) "
					+ "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";

			// Step 3: Prepare the statement
			pstmt = con.prepareStatement(insertSql);

			// Step 4: Set parameters
			pstmt.setInt(1, 5); // HQ_ITEM_CODE
			pstmt.setString(2, "1N60000011"); // HQ_DIST_CODE
			pstmt.setString(3, "AAKASH KUMAR"); // MDM_DIST_NAME
			pstmt.setString(4, "CHOCOLATE ITEM 102"); // ITEM_NAME
			pstmt.setBigDecimal(5, new java.math.BigDecimal("234.56")); // COST_PRICE
			pstmt.setBigDecimal(6, new java.math.BigDecimal("256.89")); // SELLING_PRICE
			pstmt.setBigDecimal(7, new java.math.BigDecimal("345.89")); // MRP
			pstmt.setBigDecimal(8, new java.math.BigDecimal("345.89")); // MARGIN
			pstmt.setTimestamp(9, java.sql.Timestamp.valueOf("2024-09-12 13:12:37.0")); // VALID_FROM
			pstmt.setTimestamp(10, java.sql.Timestamp.valueOf("2024-09-12 13:12:37.0")); // VALID_TO
			pstmt.setBigDecimal(11, new java.math.BigDecimal("200.00")); // LANDING_COST_FROM
			pstmt.setBigDecimal(12, new java.math.BigDecimal("235.00")); // LANDING_COST_TO
			pstmt.setBigDecimal(13, new java.math.BigDecimal("12.89")); // DISC_PER
			pstmt.setBigDecimal(14, new java.math.BigDecimal("100.00")); // PRODUCTION_COST
			pstmt.setBigDecimal(15, new java.math.BigDecimal("45.00")); // PACKING_COST
			pstmt.setBigDecimal(16, new java.math.BigDecimal("45.89")); // IS_APPROVED
			pstmt.setString(17, "1N60000011"); // SUPPLIER_ITEM_CODE
			// Step 5: Execute the insert statement
			int rowsAffected = pstmt.executeUpdate();
			System.out.println("Rows inserted: " + rowsAffected);

		} catch (SQLException e) {
			e.printStackTrace();
		} finally {
			// Step 6: Clean up resources
			try {
				if (pstmt != null)
					pstmt.close();
				if (con != null)
					con.close();
			} catch (SQLException ex) {
				ex.printStackTrace();
			}
		}

	}

	@Test
	public void execcuteBatch1() {
		Connection con = null;
		PreparedStatement pstmtInsert = null;
		PreparedStatement pstmtUpdate = null;
		PreparedStatement pstmtDelete = null;

		try {
			// Step 1: Establish connection
			con = DriverManager.getConnection(connectionUrl, user, password);
			con.setAutoCommit(false); // Disable auto-commit for batch processing

			// Step 2: Create PreparedStatement objects for INSERT, UPDATE, DELETE

			// Insert statement
			String insertSql = "INSERT INTO HQ_STOCK_ADJ_DTL "
					+ "(HSAD_ID, RETAIL_OUTLET_ID, ITEM_CODE, ERP_REF_CODE, BATCH, EXPIRY_DATE, HSAD_CONV_UNIT, HSAD_QTY, "
					+ "HSAD_PUR_PRICE, HSAD_COST_PRICE, HSAD_SALES_PRICE, HSAD_MRP, HSAD_STATUS, HSAD_QTYCRDR, HSAD_REF_DOCID, "
					+ "HSAD_REASON, CRT_BY, CRT_DT_TIME, HSAD_REF_DOC_DATE) "
					+ "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";
			pstmtInsert = con.prepareStatement(insertSql);

			// First insert
			pstmtInsert.setInt(1, 1);
			pstmtInsert.setInt(2, 101);
			pstmtInsert.setInt(3, 5);
			pstmtInsert.setString(4, "3001");
			pstmtInsert.setString(5, "12345-Test");
			pstmtInsert.setTimestamp(6, Timestamp.valueOf("2024-08-31 00:00:00"));
			pstmtInsert.setString(7, "KG");
			pstmtInsert.setInt(8, 12);
			pstmtInsert.setDouble(9, 12.2);
			pstmtInsert.setDouble(10, 12.2);
			pstmtInsert.setDouble(11, 12.2);
			pstmtInsert.setDouble(12, 20);
			pstmtInsert.setInt(13, 1);
			pstmtInsert.setInt(14, 2);
			pstmtInsert.setString(15, "STK ADJ-1");
			pstmtInsert.setString(16, "Stock Adjusted");
			pstmtInsert.setString(17, "SUPER USER");
			pstmtInsert.setTimestamp(18, Timestamp.valueOf("2024-08-31 00:00:00"));
			pstmtInsert.setTimestamp(19, Timestamp.valueOf("2024-08-31 00:00:00"));
			pstmtInsert.addBatch();

			// Second insert (example with different values)
			pstmtInsert.setInt(1, 2);
			pstmtInsert.setInt(2, 102);
			pstmtInsert.setInt(3, 6);
			pstmtInsert.setString(4, "3002");
			pstmtInsert.setString(5, "54321-Test");
			pstmtInsert.setTimestamp(6, Timestamp.valueOf("2024-08-31 00:00:00"));
			pstmtInsert.setString(7, "LB");
			pstmtInsert.setInt(8, 20);
			pstmtInsert.setDouble(9, 15.5);
			pstmtInsert.setDouble(10, 15.5);
			pstmtInsert.setDouble(11, 15.5);
			pstmtInsert.setDouble(12, 25);
			pstmtInsert.setInt(13, 2);
			pstmtInsert.setInt(14, 3);
			pstmtInsert.setString(15, "STK ADJ-2");
			pstmtInsert.setString(16, "Stock Adjusted Again");
			pstmtInsert.setString(17, "ADMIN");
			pstmtInsert.setTimestamp(18, Timestamp.valueOf("2024-08-31 00:00:00"));
			pstmtInsert.setTimestamp(19, Timestamp.valueOf("2024-08-31 00:00:00"));
			pstmtInsert.addBatch();

			// Update statement
			String updateSql = "UPDATE HQ_STOCK_ADJ_DTL SET HSAD_QTY = ? WHERE HSAD_ID = ?";
			pstmtUpdate = con.prepareStatement(updateSql);
			pstmtUpdate.setInt(1, 15); // New quantity
			pstmtUpdate.setInt(2, 1); // ID of the row to update
			pstmtUpdate.addBatch();

			// Delete statement
			String deleteSql = "DELETE FROM HQ_STOCK_ADJ_DTL WHERE HSAD_ID = ?";
			pstmtDelete = con.prepareStatement(deleteSql);
			pstmtDelete.setInt(1, 2); // ID of the row to delete
			pstmtDelete.addBatch();

			// Step 3: Execute all batches
			int[] insertCounts = pstmtInsert.executeBatch();
			int[] updateCounts = pstmtUpdate.executeBatch();
			int[] deleteCounts = pstmtDelete.executeBatch();

			// Step 4: Commit the transaction
			con.commit();

			// Print the result of each batch execution
			System.out.println("Insert operations:");
			for (int count : insertCounts) {
				System.out.println("Rows affected by insert: " + count);
			}

			System.out.println("Update operations:");
			for (int updatecount : updateCounts) {
				System.out.println("Rows affected by update: " + updatecount);
			}

			System.out.println("Delete operations:");
			for (int deleteCount : deleteCounts) {
				System.out.println("Rows affected by delete: " + deleteCount);
			}

		} catch (SQLException e) {
			e.printStackTrace();
			try {
				if (con != null) {
					con.rollback(); // Rollback in case of error
					System.out.println("Transaction rolled back.");
				}
			} catch (SQLException rollbackEx) {
				rollbackEx.printStackTrace();
			}
		} finally {
			// Step 5: Clean up resources
			try {
				if (pstmtInsert != null)
					pstmtInsert.close();
				if (pstmtUpdate != null)
					pstmtUpdate.close();
				if (pstmtDelete != null)
					pstmtDelete.close();
				if (con != null)
					con.close();
			} catch (SQLException ex) {
				ex.printStackTrace();
			}
		}

	}

	@Test
	public void executeBatchOperations() {
		Connection con = null;
		PreparedStatement pstmtInsert = null;
		PreparedStatement pstmtUpdate = null;
		PreparedStatement pstmtDelete = null;

		try {
			// Establish connection
			con = DriverManager.getConnection(connectionUrl, user, password);
			con.setAutoCommit(false); // Disable auto-commit for batch processing

			// Prepare and add Insert statements to the batch
			String insertSql = "INSERT INTO HQ_STOCK_ADJ_DTL "
					+ "(HSAD_ID, RETAIL_OUTLET_ID, ITEM_CODE, ERP_REF_CODE, BATCH, EXPIRY_DATE, HSAD_CONV_UNIT, HSAD_QTY, "
					+ "HSAD_PUR_PRICE, HSAD_COST_PRICE, HSAD_SALES_PRICE, HSAD_MRP, HSAD_STATUS, HSAD_QTYCRDR, HSAD_REF_DOCID, "
					+ "HSAD_REASON, CRT_BY, CRT_DT_TIME, HSAD_REF_DOC_DATE) "
					+ "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";
			pstmtInsert = con.prepareStatement(insertSql);

			// First insert
			addInsertBatch(pstmtInsert, 1, 101, 5, "3001", "12345-Test", Timestamp.valueOf("2024-08-31 00:00:00"), "KG",
					12, 12.2, 12.2, 12.2, 20, 1, 2, "STK ADJ-1", "Stock Adjusted", "SUPER USER",
					Timestamp.valueOf("2024-08-31 00:00:00"), Timestamp.valueOf("2024-09-30 00:00:00"));

			// Second insert
			addInsertBatch(pstmtInsert, 2, 102, 6, "3002", "54321-Test", Timestamp.valueOf("2024-08-31 00:00:00"), "LB",
					20, 15.5, 15.5, 15.5, 25, 2, 3, "STK ADJ-2", "Stock Adjusted Again", "ADMIN",
					Timestamp.valueOf("2024-08-31 00:00:00"), Timestamp.valueOf("2024-09-30 00:00:00"));

			// Prepare and add Update statements to the batch
			String updateSql = "UPDATE HQ_STOCK_ADJ_DTL SET HSAD_QTY = ? WHERE HSAD_ID = ?";
			pstmtUpdate = con.prepareStatement(updateSql);
			pstmtUpdate.setInt(1, 15); // New quantity
			pstmtUpdate.setInt(2, 1); // ID of the row to update
			pstmtUpdate.addBatch();

			// Prepare and add Delete statements to the batch
			String deleteSql = "DELETE FROM HQ_STOCK_ADJ_DTL WHERE HSAD_ID = ?";
			pstmtDelete = con.prepareStatement(deleteSql);
			pstmtDelete.setInt(1, 2); // ID of the row to delete
			pstmtDelete.addBatch();

			// Execute all batches
			executeBatch(pstmtInsert, "Insert");
			executeBatch(pstmtUpdate, "Update");
			executeBatch(pstmtDelete, "Delete");

			// Commit the transaction
			con.commit();

		} catch (SQLException e) {
			e.printStackTrace();
			try {
				if (con != null) {
					con.rollback(); // Rollback in case of error
					System.out.println("Transaction rolled back.");
				}
			} catch (SQLException rollbackEx) {
				rollbackEx.printStackTrace();
			}
		} finally {
			// Clean up resources
			closeResources(pstmtInsert, pstmtUpdate, pstmtDelete, con);
		}
	}

	private void addInsertBatch(PreparedStatement pstmt, int hsadId, int retailOutletId, int itemCode,
			String erpRefCode, String batch, Timestamp expiryDate, String convUnit, int qty, double purPrice,
			double costPrice, double salesPrice, double mrp, int status, int qtyCrdr, String refDocId, String reason,
			String crtBy, Timestamp crtDateTime, Timestamp refDocDate) throws SQLException {
		pstmt.setInt(1, hsadId);
		pstmt.setInt(2, retailOutletId);
		pstmt.setInt(3, itemCode);
		pstmt.setString(4, erpRefCode);
		pstmt.setString(5, batch);
		pstmt.setTimestamp(6, expiryDate);
		pstmt.setString(7, convUnit);
		pstmt.setInt(8, qty);
		pstmt.setDouble(9, purPrice);
		pstmt.setDouble(10, costPrice);
		pstmt.setDouble(11, salesPrice);
		pstmt.setDouble(12, mrp);
		pstmt.setInt(13, status);
		pstmt.setInt(14, qtyCrdr);
		pstmt.setString(15, refDocId);
		pstmt.setString(16, reason);
		pstmt.setString(17, crtBy);
		pstmt.setTimestamp(18, crtDateTime);
		pstmt.setTimestamp(19, refDocDate);
		pstmt.addBatch();
	}

	private void executeBatch(PreparedStatement pstmt, String operation) throws SQLException {
		int[] counts = pstmt.executeBatch();
		System.out.println(operation + " operations:");
		for (int count : counts) {
			System.out.println("Rows affected by " + operation.toLowerCase() + ": " + count);
		}
	}

	private void closeResources(AutoCloseable... resources) {
		for (AutoCloseable resource : resources) {
			try {
				if (resource != null)
					resource.close();
			} catch (Exception e) {
				e.printStackTrace();
			}
		}
	}

	@Test
	public void executeLargeBatchUpdate() {

		try (Connection conn = DriverManager.getConnection(connectionUrl, user, password)) {
			// Disable auto-commit mode
			conn.setAutoCommit(false);

			String sql = "INSERT INTO HQITEMDISTDTL "
					+ "(HQ_ITEM_CODE, HQ_DIST_CODE, MDM_DIST_NAME, ITEM_NAME, COST_PRICE, SELLING_PRICE, MRP, MARGIN, "
					+ "VALID_FROM, VALID_TO, LANDING_COST_FROM, LANDING_COST_TO, DISC_PER, PRODUCTION_COST, PACKING_COST, "
					+ "IS_APPROVED, SUPPLIER_ITEM_CODE) "
					+ "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";

			try (PreparedStatement pstmt = conn.prepareStatement(sql)) {
				// Example of adding a very large number of commands to the batch
				for (int i = 1; i <= 10; i++) {
					pstmt.setInt(1, i); // HQ_ITEM_CODE
					pstmt.setString(2, "1N60000011"); // HQ_DIST_CODE
					pstmt.setString(3, "AAKASH KUMAR"); // MDM_DIST_NAME
					pstmt.setString(4, "CHOCOLATE ITEM 102"); // ITEM_NAME
					pstmt.setBigDecimal(5, new java.math.BigDecimal("234.56")); // COST_PRICE
					pstmt.setBigDecimal(6, new java.math.BigDecimal("256.89")); // SELLING_PRICE
					pstmt.setBigDecimal(7, new java.math.BigDecimal("345.89")); // MRP
					pstmt.setBigDecimal(8, new java.math.BigDecimal("345.89")); // MARGIN
					pstmt.setTimestamp(9, java.sql.Timestamp.valueOf("2024-09-12 13:12:37.0")); // VALID_FROM
					pstmt.setTimestamp(10, java.sql.Timestamp.valueOf("2024-09-12 13:12:37.0")); // VALID_TO
					pstmt.setBigDecimal(11, new java.math.BigDecimal("200.00")); // LANDING_COST_FROM
					pstmt.setBigDecimal(12, new java.math.BigDecimal("235.00")); // LANDING_COST_TO
					pstmt.setBigDecimal(13, new java.math.BigDecimal("12.89")); // DISC_PER
					pstmt.setBigDecimal(14, new java.math.BigDecimal("100.00")); // PRODUCTION_COST
					pstmt.setBigDecimal(15, new java.math.BigDecimal("45.00")); // PACKING_COST
					pstmt.setBigDecimal(16, new java.math.BigDecimal("45.89")); // IS_APPROVED
					pstmt.setString(17, "1N60000011"); // SUPPLIER_ITEM_CODE

					pstmt.addBatch();
				}

				// Execute the large batch of commands
				long[] updateCounts = pstmt.executeLargeBatch();

				// Commit the transaction
				conn.commit();

				System.out.println("Large batch executed successfully. Update counts: ");
				for (long count : updateCounts) {
					System.out.println(count);
				}
			} catch (SQLException e) {
				// Handle any errors
				if (conn != null) {
					try {
						// Rollback the transaction in case of an error
						conn.rollback();
					} catch (SQLException ex) {
						ex.printStackTrace();
					}
				}
				e.printStackTrace();
			}
		} catch (SQLException e) {
			e.printStackTrace();
		}
	}

	@Test
	public void ParentChildInsertExample() {
		Connection con = null;
		PreparedStatement pstmtSelect = null;
		PreparedStatement pstmtInsert = null;
		ResultSet rs = null;

		try {

			con = DriverManager.getConnection(connectionUrl, user, password);
			con.setAutoCommit(false); // Disable auto-commit for batch processing

			// Step 2: Create PreparedStatement for SELECT to check existence of data
			String selectSql = "SELECT HQ_ITEM_CODE, HQ_DIST_CODE FROM HQ_ITEM_DIST_MAST WHERE HQ_ITEM_CODE = ? AND HQ_DIST_CODE = ?";
			pstmtSelect = con.prepareStatement(selectSql);

			// Example input values
			int hqItemCode = 9; // Item Code to check
			String hqDistCode = "1N60000011"; // Distribution Code to check

			// Bind parameters for SELECT
			pstmtSelect.setInt(1, hqItemCode);
			pstmtSelect.setString(2, hqDistCode);

			// Execute SELECT query
			rs = pstmtSelect.executeQuery();

			// Step 3: Check if values exist
			if (rs.next()) {
				int itemCodeNo = rs.getInt("HQ_ITEM_CODE");
				String distCodeNo = rs.getString("HQ_DIST_CODE");
				System.out.println(itemCodeNo);
				System.out.println(distCodeNo);

				// Create PreparedStatement for INSERT
				String insertSql = "INSERT INTO HQITEMDISTDTL "
						+ "(HQ_ITEM_CODE, HQ_DIST_CODE, MDM_DIST_NAME, ITEM_NAME, COST_PRICE, SELLING_PRICE, MRP, MARGIN, "
						+ "VALID_FROM, VALID_TO, LANDING_COST_FROM, LANDING_COST_TO, DISC_PER, PRODUCTION_COST, PACKING_COST, "
						+ "IS_APPROVED, SUPPLIER_ITEM_CODE) "
						+ "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";

				pstmtInsert = con.prepareStatement(insertSql);

				// Example values for the insert
				pstmtInsert.setInt(1, itemCodeNo); // HQ_ITEM_CODE
				pstmtInsert.setString(2, distCodeNo); // HQ_DIST_CODE
				pstmtInsert.setString(3, "AAKASH KUMAR"); // Example: MDM_DIST_NAME
				pstmtInsert.setString(4, "APPLE"); // Example: ITEM_NAME
				pstmtInsert.setDouble(5, 234.56); // Example: COST_PRICE
				pstmtInsert.setDouble(6, 256.89); // Example: SELLING_PRICE
				pstmtInsert.setDouble(7, 345.89); // Example: MRP
				pstmtInsert.setDouble(8, 12.5); // Example: MARGIN
				pstmtInsert.setTimestamp(9, Timestamp.valueOf("2024-08-31 11:52:42")); // Example: VALID_FROM
				pstmtInsert.setTimestamp(10, Timestamp.valueOf("2024-09-30 11:52:42")); // Example: VALID_TO
				pstmtInsert.setDouble(11, 200); // Example: LANDING_COST_FROM
				pstmtInsert.setDouble(12, 235); // Example: LANDING_COST_TO
				pstmtInsert.setDouble(13, 12.89); // Example: DISC_PER
				pstmtInsert.setDouble(14, 100); // Example: PRODUCTION_COST
				pstmtInsert.setDouble(15, 45); // Example: PACKING_COST
				pstmtInsert.setInt(16, 1); // Example: IS_APPROVED
				pstmtInsert.setString(17, "SUPPLIER_ITEM_CODE_123"); // Example: SUPPLIER_ITEM_CODE

				// Add insert to batch
				pstmtInsert.addBatch();

				// Execute batch
				int[] insertCounts = pstmtInsert.executeBatch();

				// Step 4: Commit the transaction
				con.commit();

				// Print the result of batch execution
				System.out.println("Insert operations:");
				for (int count : insertCounts) {
					System.out.println("Rows affected by insert: " + count);
				}
			} else {
				System.out.println("The provided HQ_ITEM_CODE and HQ_DIST_CODE do not exist in the parent table.");
			}

		} catch (SQLException e) {
			e.printStackTrace();
			try {
				if (con != null) {
					con.rollback(); // Rollback in case of error
					System.out.println("Transaction rolled back.");
				}
			} catch (SQLException rollbackEx) {
				rollbackEx.printStackTrace();
			}
		} finally {
			// Step 5: Clean up resources
			try {
				if (rs != null)
					rs.close();
				if (pstmtSelect != null)
					pstmtSelect.close();
				if (pstmtInsert != null)
					pstmtInsert.close();
				if (con != null)
					con.close();
			} catch (SQLException ex) {
				ex.printStackTrace();
			}
		}

	}

	@Test
	public void executeLargeBatchUpdate1() {

		Connection con = null;
		PreparedStatement pstmt = null;

		try {
			// Step 1: Establish connection
			con = DriverManager.getConnection(connectionUrl, user, password);
			con.setAutoCommit(false); // Disable auto-commit for batch processing

			// Step 2: Create a PreparedStatement object
			String sql = "INSERT INTO hq_indent_hdr "
					+ "(RETAIL_OUTLET_ID, MRH_NO, DC_ID, MRH_DATE, MRH_PROFILE, HQ_STATUS, MRH_INDENT, "
					+ "MRH_CSLDAYS, MRH_QTYDAYS, TRAN_YEAR, DELIVERY_DATE, EXPIRY_DATE, EXPIRY_STATUS, "
					+ "HQ_SUB_STATUS, HQ_REASON_CODE, HQ_INDENT_TIME, MRH_INDENT_TYPE, MRH_INDENT_RAISE_TYPE, "
					+ "DESTINATION_OUTLET_ID, CRT_BY, TS) " + "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, " + "?, ?, "
					+ "?, ?, ?, ?, ?, ?, ?, ?, ?)";
			pstmt = con.prepareStatement(sql);

			// Step 3: Add SQL commands to the batch
			for (int i = 1; i <= 1000; i++) { // Example large batch size
				pstmt.setInt(1, 102); // RETAIL_OUTLET_ID
				pstmt.setInt(2, i); // MRH_NO (increment with each iteration)
				pstmt.setInt(3, 101); // DC_ID
				pstmt.setTimestamp(4, Timestamp.valueOf("2024-08-31 00:00:00")); // MRH_DATE
				pstmt.setString(5, "ENTERPRISE"); // MRH_PROFILE
				pstmt.setString(6, "P"); // HQ_STATUS
				pstmt.setString(7, ""); // MRH_INDENT
				pstmt.setString(8, ""); // MRH_CSLDAYS
				pstmt.setString(9, ""); // MRH_QTYDAYS
				pstmt.setInt(10, 0); // TRAN_YEAR
				pstmt.setTimestamp(11, Timestamp.valueOf("2024-09-11 00:00:00")); // DELIVERY_DATE
				pstmt.setTimestamp(12, Timestamp.valueOf("2024-09-23 00:00:00")); // EXPIRY_DATE
				pstmt.setString(13, "0"); // EXPIRY_STATUS
				pstmt.setString(14, ""); // HQ_SUB_STATUS
				pstmt.setString(15, ""); // HQ_REASON_CODE
				pstmt.setString(16, ""); // HQ_INDENT_TIME
				pstmt.setInt(17, 1); // MRH_INDENT_TYPE
				pstmt.setString(18, ""); // MRH_INDENT_RAISE_TYPE
				pstmt.setInt(19, 102); // DESTINATION_OUTLET_ID
				pstmt.setString(20, ""); // CRT_BY
				pstmt.setTimestamp(21, Timestamp.valueOf("2024-08-31 00:00:00"));
				pstmt.addBatch();

				// Execute the batch every 500 commands
				if (i % 500 == 0) {
					long[] updateCounts = pstmt.executeLargeBatch();
					for (long count : updateCounts) {
						System.out.println("Rows affected: " + count);
					}
					pstmt.clearBatch(); // Clear the batch after execution
				}
			}

			// Execute any remaining commands
			long[] updateCounts = pstmt.executeLargeBatch();
			for (long count : updateCounts) {
				System.out.println("Rows affected: " + count);
			}

			// Commit the transaction
			con.commit();

		} catch (SQLException e) {
			e.printStackTrace();
			try {
				if (con != null) {
					con.rollback(); // Rollback in case of error
					System.out.println("Transaction rolled back.");
				}
			} catch (SQLException ex) {
				ex.printStackTrace();
			}
		} finally {
			// Step 4: Clean up resources
			try {
				if (pstmt != null)
					pstmt.close();
				if (con != null)
					con.close();
			} catch (SQLException ex) {
				ex.printStackTrace();
			}
		}
	}

	@Test
	public void batchUpdateTest() {

		final String INSERT_SQL = "INSERT INTO hq_invoice_hdr "
				+ "(INV_NO, PO_NO, SAP_INV_NO, SAP_REF_NO, DELIVERY_NO, HD, DCLASS, SHIP_PARTY, "
				+ "SOLD_PARTY, LTRQTY, PROD_AMT, DISC_AMT, BDISC_AMT, TAX_AMT, NET_AMT, TAX_CODE, "
				+ "TAX_PERC, PO_DATE, DELIVERY_DATE, INVOICE_DATE, CREATED_BY, CREATED_DATE, STATUS, "
				+ "INVOICE_AMT, FREIGHT_PERC, INV_DISC_PERC) "
				+ "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";

		Connection con = null;
		PreparedStatement pstmt = null;

		try {
			// Establish connection
			con = DriverManager.getConnection(connectionUrl, user, password);

			con.setAutoCommit(false); // Disable auto-commit for batch processing

			// Create PreparedStatement
			pstmt = con.prepareStatement(INSERT_SQL);

			int batchSize = 1500;
			int counter = 0;

			for (int i = 1; i <= batchSize; i++) {
				// Set parameters for each record
				pstmt.setInt(1, 12345 + i); // INV_NO
				pstmt.setString(2, "INVOICE-" + (12345 + i)); // PO_NO
				pstmt.setString(3, "SAPINV-" + (12345 + i)); // SAP_INV_NO
				pstmt.setString(4, "SAP-" + (12345 + i)); // SAP_REF_NO
				pstmt.setString(5, "6789"); // DELIVERY_NO
				pstmt.setString(6, "Test"); // HD
				pstmt.setString(7, "POINV"); // DCLASS
				pstmt.setString(8, "ARUN SUPERMARKET"); // SHIP_PARTY
				pstmt.setString(9, "101"); // SOLD_PARTY
				pstmt.setString(10, "101"); // LTRQTY
				pstmt.setDouble(11, 100.78 + i); // PROD_AMT
				pstmt.setDouble(12, 12.34); // DISC_AMT
				pstmt.setDouble(13, 45.56); // BDISC_AMT
				pstmt.setDouble(14, 12.5); // TAX_AMT
				pstmt.setDouble(15, 220.0); // NET_AMT
				pstmt.setString(16, "2.3"); // TAX_CODE
				pstmt.setDouble(17, 12); // TAX_PERC
				pstmt.setTimestamp(18, Timestamp.valueOf("2024-02-23 00:00:00")); // PO_DATE
				pstmt.setTimestamp(19, Timestamp.valueOf("2024-02-23 00:00:00")); // DELIVERY_DATE
				pstmt.setTimestamp(20, Timestamp.valueOf("2024-02-23 00:00:00")); // INVOICE_DATE
				pstmt.setString(21, "APPROVED"); // CREATED_BY
				pstmt.setTimestamp(22, Timestamp.valueOf("2024-02-23 00:00:00")); // CREATED_DATE
				pstmt.setString(23, "PO RAISED SUCC"); // STATUS
				pstmt.setDouble(24, 12.4); // INVOICE_AMT
				pstmt.setDouble(25, 12.1); // FREIGHT_PERC
				pstmt.setDouble(26, 11.9); // INV_DISC_PERC

				pstmt.addBatch();
				counter++;

				// Execute batch every 1000 records
				if (counter % batchSize == 0) {
					long[] updateCounts = pstmt.executeLargeBatch();
					System.out.println(updateCounts);
					pstmt.clearBatch();
					con.commit(); // Commit after each batch
					System.out.println("Executed batch of " + batchSize + " records.");
				}
			}

			// Execute remaining records in the batch
			if (counter % batchSize != 0) {
				long[] updateCounts = pstmt.executeLargeBatch();
				System.out.println(updateCounts);

				con.commit();
				System.out.println("Executed final batch of " + (counter % batchSize) + " records.");
			}

		} catch (SQLException e) {
			e.printStackTrace();
			try {
				if (con != null) {
					con.rollback(); // Rollback in case of error
					System.out.println("Transaction rolled back.");
				}
			} catch (SQLException rollbackEx) {
				rollbackEx.printStackTrace();
			}
		} finally {
			// Clean up resources
			try {
				if (pstmt != null)
					pstmt.close();
				if (con != null)
					con.close();
			} catch (SQLException ex) {
				ex.printStackTrace();
			}
		}

	}

	@Test
	public void executeLargeUpdate() {

		final String UPDATE_SQL = "UPDATE hq_invoice_hdr SET SAP_REF_NO = ?";

		Connection con = null;
		PreparedStatement pstmt = null;

		try {
			// Establish connection
			con = DriverManager.getConnection(connectionUrl, user, password);

			con.setAutoCommit(false); // Disable auto-commit for batch processing

			// Create PreparedStatement
			pstmt = con.prepareStatement(UPDATE_SQL);

			int batchSize = 1500; // Number of records per batch
			int counter = 0;

			for (int i = 1; i <= batchSize; i++) { // Example for 500,000 records
				pstmt.setString(1, "SAPINVOICENO-" + i); // SAP_REF_NO

				pstmt.addBatch();
				counter++;

				// Execute batch every batchSize records
				if (counter % batchSize == 0) {
					long[] updateCounts = pstmt.executeLargeBatch();
					System.out.println(updateCounts);
					con.commit(); // Commit after each batch
					System.out.println("Executed batch of " + batchSize + " records.");
				}
			}

			// Execute remaining records in the batch
			if (counter % batchSize != 0) {
				long[] updateCounts = pstmt.executeLargeBatch();
				System.out.println(updateCounts);
				con.commit();
				System.out.println("Executed final batch of " + (counter % batchSize) + " records.");
			}

		} catch (SQLException e) {
			e.printStackTrace();
			try {
				if (con != null) {
					con.rollback(); // Rollback in case of error
					System.out.println("Transaction rolled back.");
				}
			} catch (SQLException rollbackEx) {
				rollbackEx.printStackTrace();
			}
		} finally {
			// Clean up resources
			try {
				if (pstmt != null)
					pstmt.close();
				if (con != null)
					con.close();
			} catch (SQLException ex) {
				ex.printStackTrace();
			}
		}
	}

	// test
	@Test
	public void largeBatchUpdate() {
		String UPDATE_SQL = "UPDATE hq_invoice_hdr SET "
				+ "PO_NO = ?, SAP_INV_NO = ?, SAP_REF_NO = ?, DELIVERY_NO = ?, HD = ?, DCLASS = ?, "
				+ "SHIP_PARTY = ?, SOLD_PARTY = ?, LTRQTY = ?, PROD_AMT = ?, DISC_AMT = ?, BDISC_AMT = ?, "
				+ "TAX_AMT = ?, NET_AMT = ?, TAX_CODE = ?, TAX_PERC = ?, PO_DATE = ?, DELIVERY_DATE = ?, "
				+ "INVOICE_DATE = ?, CREATED_BY = ?, CREATED_DATE = ?, STATUS = ?, INVOICE_AMT = ?, "
				+ "FREIGHT_PERC = ?, INV_DISC_PERC = ? WHERE INV_NO = ?"; // Assumes INV_NO is the key

		// UPDATE hq_invoice_hdr SET SAP_REF_NO = ?

		Connection con = null;
		PreparedStatement pstmt = null;

		try {
			// Establish connection
			con = DriverManager.getConnection(connectionUrl, user, password);
			con.setAutoCommit(false); // Disable auto-commit for batch processing

			// Create PreparedStatement
			pstmt = con.prepareStatement(UPDATE_SQL);

			int batchSize = 1000; // Number of records per batch
			int counter = 0;

			for (int i = 1; i <= batchSize; i++) {
				// Set parameters for each record
				pstmt.setString(1, "PO-" + i); // PO_NO
				pstmt.setString(2, "SAPINV-" + i); // SAP_INV_NO
				pstmt.setString(3, "SAP-" + i); // SAP_REF_NO
				pstmt.setString(4, "6789"); // DELIVERY_NO
				pstmt.setString(5, "Test"); // HD
				pstmt.setString(6, "POINV"); // DCLASS
				pstmt.setString(7, "ARUN SUPERMARKET"); // SHIP_PARTY
				pstmt.setString(8, "101"); // SOLD_PARTY
				pstmt.setString(9, "101"); // LTRQTY
				pstmt.setDouble(10, 100.78 + i); // PROD_AMT
				pstmt.setDouble(11, 12.34); // DISC_AMT
				pstmt.setDouble(12, 45.56); // BDISC_AMT
				pstmt.setDouble(13, 12.5); // TAX_AMT
				pstmt.setDouble(14, 220.0); // NET_AMT
				pstmt.setString(15, "2.3"); // TAX_CODE
				pstmt.setDouble(16, 12); // TAX_PERC
				pstmt.setTimestamp(17, Timestamp.valueOf("2024-02-23 00:00:00")); // PO_DATE
				pstmt.setTimestamp(18, Timestamp.valueOf("2024-02-23 00:00:00")); // DELIVERY_DATE
				pstmt.setTimestamp(19, Timestamp.valueOf("2024-02-23 00:00:00")); // INVOICE_DATE
				pstmt.setString(20, "APPROVED"); // CREATED_BY
				pstmt.setTimestamp(21, Timestamp.valueOf("2024-02-23 00:00:00")); // CREATED_DATE
				pstmt.setString(22, "PO RAISED SUCC"); // STATUS
				pstmt.setDouble(23, 12.4); // INVOICE_AMT
				pstmt.setDouble(24, 12.1); // FREIGHT_PERC
				pstmt.setDouble(25, 11.9); // INV_DISC_PERC
				pstmt.setInt(26, 12345 + i); // INV_NO (Assuming INV_NO is the primary key)

				pstmt.addBatch();
				counter++;

				// Execute batch every 1000 records
				if (counter % batchSize == 0) {
					long[] updateCounts = pstmt.executeLargeBatch();
					System.out.println(updateCounts);
					con.commit(); // Commit after each batch
					System.out.println("Executed batch of " + batchSize + " records.");
				}
			}

			// Execute remaining records in the batch
			if (counter % batchSize != 0) {
				long[] updateCounts = pstmt.executeLargeBatch();
				System.out.println(updateCounts);
				con.commit();
				System.out.println("Executed final batch of " + (counter % batchSize) + " records.");
			}

		} catch (SQLException e) {
			e.printStackTrace();
			try {
				if (con != null) {
					con.rollback(); // Rollback in case of error
					System.out.println("Transaction rolled back.");
				}
			} catch (SQLException rollbackEx) {
				rollbackEx.printStackTrace();
			}
		} finally {
			// Clean up resources
			try {
				if (pstmt != null)
					pstmt.close();
				if (con != null)
					con.close();
			} catch (SQLException ex) {
				ex.printStackTrace();
			}
		}

	}

	@Test
	public void executeaLargeUpdateTest() {

		final String INSERT_SQL = "INSERT INTO hq_invoice_hdr "
				+ "(INV_NO, PO_NO, SAP_INV_NO, SAP_REF_NO, DELIVERY_NO, HD, DCLASS, SHIP_PARTY, "
				+ "SOLD_PARTY, LTRQTY, PROD_AMT, DISC_AMT, BDISC_AMT, TAX_AMT, NET_AMT, TAX_CODE, "
				+ "TAX_PERC, PO_DATE, DELIVERY_DATE, INVOICE_DATE, CREATED_BY, CREATED_DATE, STATUS, "
				+ "INVOICE_AMT, FREIGHT_PERC, INV_DISC_PERC) "
				+ "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";

		final String UPDATE_SQL = "UPDATE hq_invoice_hdr SET SAP_REF_NO = ? WHERE INV_NO = ?";

		final String SELECT_SQL = "SELECT * FROM hq_invoice_hdr WHERE INV_NO = ?";

		Connection con = null;
		PreparedStatement pstmtInsert = null;
		PreparedStatement pstmtUpdate = null;
		PreparedStatement pstmtSelect = null;
		ResultSet rs = null;

		try {
			// Establish connection
			con = DriverManager.getConnection(connectionUrl, user, password);
			con.setAutoCommit(false); // Disable auto-commit for batch processing

			// Create PreparedStatement objects
			pstmtInsert = con.prepareStatement(INSERT_SQL);
			pstmtUpdate = con.prepareStatement(UPDATE_SQL);
			pstmtSelect = con.prepareStatement(SELECT_SQL);

			int batchSize = 1000;

			// Insert records in batches
			for (int i = 1; i <= batchSize; i++) {
				pstmtInsert.setInt(1, i); // INV_NO
				pstmtInsert.setString(2, "PO-" + i); // PO_NO
				pstmtInsert.setString(3, "SAPINV-" + i); // SAP_INV_NO
				pstmtInsert.setString(4, "SAP-" + i); // SAP_REF_NO
				pstmtInsert.setString(5, "DEL-" + i); // DELIVERY_NO
				pstmtInsert.setString(6, "HD"); // HD
				pstmtInsert.setString(7, "DCLASS"); // DCLASS
				pstmtInsert.setString(8, "SHIP PARTY"); // SHIP_PARTY
				pstmtInsert.setString(9, "SOLD PARTY"); // SOLD_PARTY
				pstmtInsert.setInt(10, i); // LTRQTY
				pstmtInsert.setDouble(11, 100.0 + i); // PROD_AMT
				pstmtInsert.setDouble(12, 10.0 + i); // DISC_AMT
				pstmtInsert.setDouble(13, 5.0 + i); // BDISC_AMT
				pstmtInsert.setDouble(14, 7.0 + i); // TAX_AMT
				pstmtInsert.setDouble(15, 120.0 + i); // NET_AMT
				pstmtInsert.setString(16, "TAX_CODE"); // TAX_CODE
				pstmtInsert.setDouble(17, 5.0); // TAX_PERC
				pstmtInsert.setTimestamp(18, Timestamp.valueOf("2024-02-23 00:00:00")); // PO_DATE
				pstmtInsert.setTimestamp(19, Timestamp.valueOf("2024-02-23 00:00:00")); // DELIVERY_DATE
				pstmtInsert.setTimestamp(20, Timestamp.valueOf("2024-02-23 00:00:00")); // INVOICE_DATE
				pstmtInsert.setString(21, "CREATED_BY"); // CREATED_BY
				pstmtInsert.setTimestamp(22, Timestamp.valueOf("2024-02-23 00:00:00")); // CREATED_DATE
				pstmtInsert.setString(23, "STATUS"); // STATUS
				pstmtInsert.setDouble(24, 150.0 + i); // INVOICE_AMT
				pstmtInsert.setDouble(25, 10.0 + i); // FREIGHT_PERC
				pstmtInsert.setDouble(26, 5.0 + i); // INV_DISC_PERC

				pstmtInsert.addBatch();

				if (i % batchSize == 0) {
					pstmtInsert.executeBatch();
					con.commit(); // Commit after each batch
					System.out.println("Inserted batch of " + batchSize + " records.");
				}
			}
			if (batchSize % batchSize != 0) {
				pstmtInsert.executeBatch();
				con.commit();
				System.out.println("Inserted final batch of " + (batchSize % batchSize) + " records.");
			}

			// Update records in batches
			for (int i = 1; i <= batchSize; i++) {
				pstmtUpdate.setString(1, "Updated-SAP-" + i); // Updated SAP_REF_NO
				pstmtUpdate.setInt(2, i); // INV_NO

				pstmtUpdate.addBatch();

				if (i % batchSize == 0) {
					pstmtUpdate.executeBatch();
					con.commit(); // Commit after each batch
					System.out.println("Updated batch of " + batchSize + " records.");
				}
			}
			if (batchSize % batchSize != 0) {
				pstmtUpdate.executeBatch();
				con.commit();
				System.out.println("Updated final batch of " + (batchSize % batchSize) + " records.");
			}

			// Fetch updated records
			for (int i = 1; i <= batchSize; i++) {
				pstmtSelect.setInt(1, i);
				rs = pstmtSelect.executeQuery();

				while (rs.next()) {
					int invNo = rs.getInt("INV_NO");
					String sapRefNo = rs.getString("SAP_REF_NO");
					System.out.println("INV_NO: " + invNo + ", SAP_REF_NO: " + sapRefNo);
				}
			}

		} catch (SQLException e) {
			e.printStackTrace();
			try {
				if (con != null) {
					con.rollback(); // Rollback in case of error
					System.out.println("Transaction rolled back.");
				}
			} catch (SQLException rollbackEx) {
				rollbackEx.printStackTrace();
			}
		} finally {
			// Clean up resources
			try {
				if (rs != null)
					rs.close();
				if (pstmtInsert != null)
					pstmtInsert.close();
				if (pstmtUpdate != null)
					pstmtUpdate.close();
				if (pstmtSelect != null)
					pstmtSelect.close();
				if (con != null)
					con.close();
			} catch (SQLException ex) {
				ex.printStackTrace();
			}
		}
	}

	@Test
	public void previousResultSet() {

		Connection connection = null;
		Statement statement = null;
		ResultSet resultSet = null;

		try {
			// Step 1: Establish the connection
			connection = DriverManager.getConnection(connectionUrl, user, password);

			// Step 2: Create a Statement object for a scrollable ResultSet
			statement = connection.createStatement(ResultSet.TYPE_SCROLL_INSENSITIVE, ResultSet.CONCUR_READ_ONLY);

			// Step 3: Execute a query to fetch data
			String query = "SELECT INV_NO, PO_NO, SAP_INV_NO, SAP_REF_NO, DELIVERY_NO, HD, DCLASS, SHIP_PARTY, SOLD_PARTY, "
					+ "LTRQTY, PROD_AMT, DISC_AMT, BDISC_AMT, TAX_AMT, NET_AMT, TAX_CODE, TAX_PERC, PO_DATE, DELIVERY_DATE, "
					+ "INVOICE_DATE, CREATED_BY, CREATED_DATE, STATUS, INVOICE_AMT, FREIGHT_PERC, INV_DISC_PERC "
					+ "FROM hq_invoice_hdr";
			resultSet = statement.executeQuery(query);

			// Step 4: Move to the last row to start fetching in reverse
			if (resultSet.last()) {
				System.out.println("Starting from the last row:");

				// Step 5: Loop through the result set backwards using previous()
				do {
					// Fetching columns using getInt() and getString()
					int invNo = resultSet.getInt("INV_NO");
					String poNo = resultSet.getString("PO_NO");
					String sapInvNo = resultSet.getString("SAP_INV_NO");
					String sapRefNo = resultSet.getString("SAP_REF_NO");
					String deliveryNo = resultSet.getString("DELIVERY_NO");
					String hd = resultSet.getString("HD");
					String dclass = resultSet.getString("DCLASS");
					String shipParty = resultSet.getString("SHIP_PARTY");
					String soldParty = resultSet.getString("SOLD_PARTY");
					int ltrQty = resultSet.getInt("LTRQTY");
					double prodAmt = resultSet.getDouble("PROD_AMT");
					double discAmt = resultSet.getDouble("DISC_AMT");
					double bdiscAmt = resultSet.getDouble("BDISC_AMT");
					double taxAmt = resultSet.getDouble("TAX_AMT");
					double netAmt = resultSet.getDouble("NET_AMT");
					String taxCode = resultSet.getString("TAX_CODE");
					double taxPerc = resultSet.getDouble("TAX_PERC");
					java.sql.Timestamp poDate = resultSet.getTimestamp("PO_DATE");
					java.sql.Timestamp deliveryDate = resultSet.getTimestamp("DELIVERY_DATE");
					java.sql.Timestamp invoiceDate = resultSet.getTimestamp("INVOICE_DATE");
					String createdBy = resultSet.getString("CREATED_BY");
					java.sql.Timestamp createdDate = resultSet.getTimestamp("CREATED_DATE");
					String status = resultSet.getString("STATUS");
					double invoiceAmt = resultSet.getDouble("INVOICE_AMT");
					double freightPerc = resultSet.getDouble("FREIGHT_PERC");
					double invDiscPerc = resultSet.getDouble("INV_DISC_PERC");

					// Print the fetched data
					System.out.println("INV_NO: " + invNo + ", PO_NO: " + poNo + ", SAP_INV_NO: " + sapInvNo
							+ ", SAP_REF_NO: " + sapRefNo + ", DELIVERY_NO: " + deliveryNo + ", HD: " + hd
							+ ", DCLASS: " + dclass + ", SHIP_PARTY: " + shipParty + ", SOLD_PARTY: " + soldParty
							+ ", LTRQTY: " + ltrQty + ", PROD_AMT: " + prodAmt + ", DISC_AMT: " + discAmt
							+ ", BDISC_AMT: " + bdiscAmt + ", TAX_AMT: " + taxAmt + ", NET_AMT: " + netAmt
							+ ", TAX_CODE: " + taxCode + ", TAX_PERC: " + taxPerc + ", PO_DATE: " + poDate
							+ ", DELIVERY_DATE: " + deliveryDate + ", INVOICE_DATE: " + invoiceDate + ", CREATED_BY: "
							+ createdBy + ", CREATED_DATE: " + createdDate + ", STATUS: " + status + ", INVOICE_AMT: "
							+ invoiceAmt + ", FREIGHT_PERC: " + freightPerc + ", INV_DISC_PERC: " + invDiscPerc);
				} while (resultSet.previous()); // Move to the previous row

			} else {
				System.out.println("No rows found.");
			}

		} catch (SQLException e) {
			e.printStackTrace();
		} finally {
			// Step 6: Close resources
			try {
				if (resultSet != null)
					resultSet.close();
				if (statement != null)
					statement.close();
				if (connection != null)
					connection.close();
			} catch (SQLException e) {
				e.printStackTrace();
			}
		}
	}

	@Test
	public void firstRowUsingResultSet() {

		Connection connection = null;
		Statement statement = null;
		ResultSet resultSet = null;

		try {
			// Step 1: Establish the connection
			connection = DriverManager.getConnection(connectionUrl, user, password);

			// Step 2: Create a Statement object for a scrollable ResultSet
			statement = connection.createStatement(ResultSet.TYPE_SCROLL_INSENSITIVE, ResultSet.CONCUR_READ_ONLY);

			// Step 3: Execute a query to fetch data
			String query = "SELECT HQ_REF_ID, HQ_ITEM_CODE, HQ_ITEM_EANCODE, HQ_ITEM_RATE, "
					+ "CRT_BY, CRT_DT_TIME, UPD_BY, UPD_DT_TIME, REVISION_NO, STATUS, "
					+ "DUPLICATE_FROM, DUPLICATE_REF_ID, DUPLICATE_OUTLET_ID, CONV_CODE " + "FROM hq_item_eancode";
			resultSet = statement.executeQuery(query);

			// Step 4: Move to the first row
			if (resultSet.first()) {
				System.out.println("Fetching data from the first row:");

				// Fetching columns using getInt() and getString()
				int hqRefId = resultSet.getInt("HQ_REF_ID");
				String hqItemCode = resultSet.getString("HQ_ITEM_CODE");
				String hqItemEANCode = resultSet.getString("HQ_ITEM_EANCODE");
				double hqItemRate = resultSet.getDouble("HQ_ITEM_RATE");
				String crtBy = resultSet.getString("CRT_BY");
				java.sql.Timestamp crtDateTime = resultSet.getTimestamp("CRT_DT_TIME");
				String updBy = resultSet.getString("UPD_BY");
				java.sql.Timestamp updDateTime = resultSet.getTimestamp("UPD_DT_TIME");
				int revisionNo = resultSet.getInt("REVISION_NO");
				String status = resultSet.getString("STATUS");
				String duplicateFrom = resultSet.getString("DUPLICATE_FROM");
				int duplicateRefId = resultSet.getInt("DUPLICATE_REF_ID");
				int duplicateOutletId = resultSet.getInt("DUPLICATE_OUTLET_ID");
				String convCode = resultSet.getString("CONV_CODE");

				// Print the fetched data
				System.out.println("HQ_REF_ID: " + hqRefId + ", HQ_ITEM_CODE: " + hqItemCode + ", HQ_ITEM_EANCODE: "
						+ hqItemEANCode + ", HQ_ITEM_RATE: " + hqItemRate + ", CRT_BY: " + crtBy + ", CRT_DT_TIME: "
						+ crtDateTime + ", UPD_BY: " + updBy + ", UPD_DT_TIME: " + updDateTime + ", REVISION_NO: "
						+ revisionNo + ", STATUS: " + status + ", DUPLICATE_FROM: " + duplicateFrom
						+ ", DUPLICATE_REF_ID: " + duplicateRefId + ", DUPLICATE_OUTLET_ID: " + duplicateOutletId
						+ ", CONV_CODE: " + convCode);
			} else {
				System.out.println("No rows found.");
			}

		} catch (SQLException e) {
			e.printStackTrace();
		} finally {
			// Step 5: Close resources
			try {
				if (resultSet != null)
					resultSet.close();
				if (statement != null)
					statement.close();
				if (connection != null)
					connection.close();
			} catch (SQLException e) {
				e.printStackTrace();
			}
		}
	}

	@Test
	public void absoluteRowNumber() {

		Connection connection = null;
		Statement statement = null;
		ResultSet resultSet = null;

		try {
			// Step 1: Establish the connection
			connection = DriverManager.getConnection(connectionUrl, user, password);

			// Step 2: Create a Statement object for a scrollable ResultSet
			statement = connection.createStatement(ResultSet.TYPE_SCROLL_INSENSITIVE, ResultSet.CONCUR_READ_ONLY);

			// Step 3: Execute a query to fetch data
			String query = "SELECT HQ_ITEM_SL_NO, HQ_ITEM_CODE, HQ_CONV_CODE, CONV_UNIT, HQ_ITEM_VOLUME, "
					+ "HQ_EXT_CONV_CODE, HQ_EXT_CONV_QTY, HQ_EXT_DIV_QTY, HQ_UOM_TYPE_CODE, HQ_UOM_PRICE, "
					+ "HQ_UOM_ONLINE_PRICE, IS_APPLICABLE_ONLINE, ALLOWED_UOM1, ALLOWED_UOM2, ALLOWED_UOM3, "
					+ "ALLOWED_UOM4, ALLOWED_UOM5, ALLOWED_UOM6, ALLOWED_UOM7, CRT_BY, CRT_DT_TIME, UPD_BY, "
					+ "UPD_DT_TIME, CREATED_FROM_ITEM_MASTER, DEFAULT_UOM2, DEFAULT_UOM3, DEFAULT_UOM4, "
					+ "DEFAULT_UOM5, DEFAULT_UOM6, DEFAULT_UOM7 " + "FROM hq_item_conv_master";
			resultSet = statement.executeQuery(query);

			// Step 4: Move to a specific row (e.g., row number 5)
			int rowNumber = 5;
			if (resultSet.absolute(rowNumber)) {
				System.out.println("Fetching data from row " + rowNumber + ":");

				// Fetching columns using get methods
				int hqItemSlNo = resultSet.getInt("HQ_ITEM_SL_NO");
				String hqItemCode = resultSet.getString("HQ_ITEM_CODE");
				String hqConvCode = resultSet.getString("HQ_CONV_CODE");
				double convUnit = resultSet.getDouble("CONV_UNIT");
				double hqItemVolume = resultSet.getDouble("HQ_ITEM_VOLUME");
				String hqExtConvCode = resultSet.getString("HQ_EXT_CONV_CODE");
				double hqExtConvQty = resultSet.getDouble("HQ_EXT_CONV_QTY");
				double hqExtDivQty = resultSet.getDouble("HQ_EXT_DIV_QTY");
				String hqUomTypeCode = resultSet.getString("HQ_UOM_TYPE_CODE");
				double hqUomPrice = resultSet.getDouble("HQ_UOM_PRICE");
				double hqUomOnlinePrice = resultSet.getDouble("HQ_UOM_ONLINE_PRICE");
				boolean isApplicableOnline = resultSet.getBoolean("IS_APPLICABLE_ONLINE");
				String allowedUom1 = resultSet.getString("ALLOWED_UOM1");
				String allowedUom2 = resultSet.getString("ALLOWED_UOM2");
				String allowedUom3 = resultSet.getString("ALLOWED_UOM3");
				String allowedUom4 = resultSet.getString("ALLOWED_UOM4");
				String allowedUom5 = resultSet.getString("ALLOWED_UOM5");
				String allowedUom6 = resultSet.getString("ALLOWED_UOM6");
				String allowedUom7 = resultSet.getString("ALLOWED_UOM7");
				String crtBy = resultSet.getString("CRT_BY");
				java.sql.Timestamp crtDateTime = resultSet.getTimestamp("CRT_DT_TIME");
				String updBy = resultSet.getString("UPD_BY");
				java.sql.Timestamp updDateTime = resultSet.getTimestamp("UPD_DT_TIME");
				boolean createdFromItemMaster = resultSet.getBoolean("CREATED_FROM_ITEM_MASTER");
				String defaultUom2 = resultSet.getString("DEFAULT_UOM2");
				String defaultUom3 = resultSet.getString("DEFAULT_UOM3");
				String defaultUom4 = resultSet.getString("DEFAULT_UOM4");
				String defaultUom5 = resultSet.getString("DEFAULT_UOM5");
				String defaultUom6 = resultSet.getString("DEFAULT_UOM6");
				String defaultUom7 = resultSet.getString("DEFAULT_UOM7");

				// Print the fetched data
				System.out.println("HQ_ITEM_SL_NO: " + hqItemSlNo + ", HQ_ITEM_CODE: " + hqItemCode + ", HQ_CONV_CODE: "
						+ hqConvCode + ", CONV_UNIT: " + convUnit + ", HQ_ITEM_VOLUME: " + hqItemVolume
						+ ", HQ_EXT_CONV_CODE: " + hqExtConvCode + ", HQ_EXT_CONV_QTY: " + hqExtConvQty
						+ ", HQ_EXT_DIV_QTY: " + hqExtDivQty + ", HQ_UOM_TYPE_CODE: " + hqUomTypeCode
						+ ", HQ_UOM_PRICE: " + hqUomPrice + ", HQ_UOM_ONLINE_PRICE: " + hqUomOnlinePrice
						+ ", IS_APPLICABLE_ONLINE: " + isApplicableOnline + ", ALLOWED_UOM1: " + allowedUom1
						+ ", ALLOWED_UOM2: " + allowedUom2 + ", ALLOWED_UOM3: " + allowedUom3 + ", ALLOWED_UOM4: "
						+ allowedUom4 + ", ALLOWED_UOM5: " + allowedUom5 + ", ALLOWED_UOM6: " + allowedUom6
						+ ", ALLOWED_UOM7: " + allowedUom7 + ", CRT_BY: " + crtBy + ", CRT_DT_TIME: " + crtDateTime
						+ ", UPD_BY: " + updBy + ", UPD_DT_TIME: " + updDateTime + ", CREATED_FROM_ITEM_MASTER: "
						+ createdFromItemMaster + ", DEFAULT_UOM2: " + defaultUom2 + ", DEFAULT_UOM3: " + defaultUom3
						+ ", DEFAULT_UOM4: " + defaultUom4 + ", DEFAULT_UOM5: " + defaultUom5 + ", DEFAULT_UOM6: "
						+ defaultUom6 + ", DEFAULT_UOM7: " + defaultUom7);
			} else {
				System.out.println("Row " + rowNumber + " not found.");
			}

		} catch (SQLException e) {
			e.printStackTrace();
		} finally {
			// Step 5: Close resources
			try {
				if (resultSet != null)
					resultSet.close();
				if (statement != null)
					statement.close();
				if (connection != null)
					connection.close();
			} catch (SQLException e) {
				e.printStackTrace();
			}
		}

	}

	@Test
	public void relativeeRowNumber() {

		Connection connection = null;
		Statement statement = null;
		ResultSet resultSet = null;
		try {
			// Step 1: Establish the connection
			connection = DriverManager.getConnection(connectionUrl, user, password);

			// Step 2: Create a Statement object for a scrollable ResultSet
			statement = connection.createStatement(ResultSet.TYPE_SCROLL_INSENSITIVE, ResultSet.CONCUR_READ_ONLY);

			// Step 3: Execute a query to fetch data
			String query = "SELECT HQ_ITEM_SL_NO, HQ_ITEM_CODE, HQ_CONV_CODE, CONV_UNIT, HQ_ITEM_VOLUME "
					+ "FROM hq_item_conv_master";
			resultSet = statement.executeQuery(query);

			// Step 4: Move to the first row
			if (resultSet.first()) {
				System.out.println("Starting from the first row:");
				printCurrentRow(resultSet);

				// Step 5: Move 2 rows forward using relative()
				if (resultSet.relative(2)) {
					System.out.println("Moved 2 rows forward:");
					printCurrentRow(resultSet);
				} else {
					System.out.println("Cannot move 2 rows forward.");
				}

				// Step 6: Move 1 row backward using relative()
				if (resultSet.relative(-1)) {
					System.out.println("Moved 1 row backward:");
					printCurrentRow(resultSet);
				} else {
					System.out.println("Cannot move 1 row backward.");
				}
			} else {
				System.out.println("No rows found.");
			}

		} catch (SQLException e) {
			e.printStackTrace();
		} finally {
			// Step 7: Close resources
			try {
				if (resultSet != null)
					resultSet.close();
				if (statement != null)
					statement.close();
				if (connection != null)
					connection.close();
			} catch (SQLException e) {
				e.printStackTrace();
			}
		}
	}

	// Helper method to print the current row data
	private static void printCurrentRow(ResultSet resultSet) throws SQLException {
		int hqItemSlNo = resultSet.getInt("HQ_ITEM_SL_NO");
		String hqItemCode = resultSet.getString("HQ_ITEM_CODE");
		String hqConvCode = resultSet.getString("HQ_CONV_CODE");
		double convUnit = resultSet.getDouble("CONV_UNIT");
		double hqItemVolume = resultSet.getDouble("HQ_ITEM_VOLUME");

		System.out.println("HQ_ITEM_SL_NO: " + hqItemSlNo + ", HQ_ITEM_CODE: " + hqItemCode + ", HQ_CONV_CODE: "
				+ hqConvCode + ", CONV_UNIT: " + convUnit + ", HQ_ITEM_VOLUME: " + hqItemVolume);
	}

	@Test
	public void JdbcResultSetMetaDataExample() {

		Connection connection = null;
		Statement statement = null;
		ResultSet resultSet = null;

		try {
			// Step 1: Establish connection
			connection = DriverManager.getConnection(connectionUrl, user, password);

			// Step 2: Create a statement
			statement = connection.createStatement();

			// Step 3: Execute the query
			String query = "SELECT * FROM hq_item_conv_master"; // Adjust query if needed
			resultSet = statement.executeQuery(query);

			// Step 4: Retrieve ResultSetMetaData
			java.sql.ResultSetMetaData metaData = resultSet.getMetaData();

			// Step 5: Print column information
			int columnCount = metaData.getColumnCount();
			System.out.println("Total Columns: " + columnCount); // 30

			for (int i = 1; i <= columnCount; i++) {
				System.out.println("Column " + i + ":");
				System.out.println("    Name: " + metaData.getColumnName(i));
				System.out.println("    Type: " + metaData.getColumnTypeName(i));
				System.out.println("    Display Size: " + metaData.getColumnDisplaySize(i));
				System.out.println("    Is Nullable: "
						+ (metaData.isNullable(i) == ResultSetMetaData.columnNullable ? "YES" : "NO"));
				System.out.println("    Is Auto-Increment: " + (metaData.isAutoIncrement(i) ? "YES" : "NO"));
			}

		} catch (SQLException e) {
			e.printStackTrace();
		} finally {
			// Step 6: Close resources
			try {
				if (resultSet != null)
					resultSet.close();
				if (statement != null)
					statement.close();
				if (connection != null)
					connection.close();
			} catch (SQLException e) {
				e.printStackTrace();
			}
		}
	}

	@Test
	public void JdbcDatabaseMetaDataExample() {

		Connection connection = null;
		DatabaseMetaData metaData = null;

		try {

			connection = DriverManager.getConnection(connectionUrl, user, password);

			// Get DatabaseMetaData
			metaData = connection.getMetaData();

			// Retrieve and display database and driver information
			System.out.println("Database Product Name: " + metaData.getDatabaseProductName());
			System.out.println("Database Product Version: " + metaData.getDatabaseProductVersion());
			System.out.println("Driver Name: " + metaData.getDriverName());
			System.out.println("Driver Version: " + metaData.getDriverVersion());

			// Retrieve and display database capabilities
			System.out.println("Supports Transactions: " + metaData.supportsTransactions());
			System.out.println("Supports Batch Updates: " + metaData.supportsBatchUpdates());
			System.out.println("Supports Stored Procedures: " + metaData.supportsStoredProcedures());

			// Retrieve and display schema and table information
			String catalog = null; // Null to indicate current catalog
			String schemaPattern = "RAYMEDI_HQ"; // Null to match any schema
			String tableNamePattern = "%"; // '%' to match all table names from any schema.
			String[] types = { "TABLE" };
			ResultSet tables = metaData.getTables(catalog, schemaPattern, tableNamePattern, types);

			System.out.println("Tables in the database:");
			while (tables.next()) {
				String tableName = tables.getString("TABLE_NAME");
				String tableType = tables.getString("TABLE_TYPE");
				System.out.println("Table Name: " + tableName + ", Table Type: " + tableType);
			}

		} catch (SQLException e) {
			e.printStackTrace();
		} finally {
			// Close resources
			try {
				if (connection != null)
					connection.close();
			} catch (SQLException e) {
				e.printStackTrace();
			}
		}
	}

	@Test
	public void jdbcOracleDataBaseMetaData() {
		Connection connection = null;
		DatabaseMetaData metaData = null;

		try {
			// Step 1: Establish the connection
			connection = DriverManager.getConnection(connectionUrl, user, password);

			// Step 2: Get DatabaseMetaData
			metaData = connection.getMetaData();
			String catalog = null; // Null to indicate current catalog
			String schemaPattern = null; // Null to match any schema

			String tableName = "HQ_ITEM_CONV_MASTER"; // Specify your table name
			ResultSet columns = metaData.getColumns(catalog, schemaPattern, tableName, null);

			System.out.println("Columns in table '" + tableName + "':");
			while (columns.next()) {
				String columnName = columns.getString("COLUMN_NAME");
				String columnType = columns.getString("TYPE_NAME");
				int columnSize = columns.getInt("COLUMN_SIZE");

				String isAutoIncrement = columns.getString("IS_AUTOINCREMENT");
				boolean isNullable = columns.getInt("NULLABLE") == DatabaseMetaData.columnNullable;
				System.out.println("Column Name: " + columnName + ", Type: " + columnType + ", Size: " + columnSize
						+ ", Nullable: " + isNullable + ", Auto Increment: " + isAutoIncrement);
			}

		} catch (SQLException e) {
			e.printStackTrace();
		} finally {
			// Close resources
			try {
				if (connection != null)
					connection.close();
			} catch (SQLException e) {
				e.printStackTrace();
			}
		}
	}

	@Test
	public void getForeignKeyAndPrimaryKey() {
		Connection connection = null;
		DatabaseMetaData metaData = null;

		try {
			// Step 1: Establish the connection
			connection = DriverManager.getConnection(connectionUrl, user, password);

			// Step 2: Get DatabaseMetaData
			metaData = connection.getMetaData();

			// Retrieve primary keys
			String catalog = null; // Null to indicate current catalog
			String schemaPattern = null; // Null to match any schema
			String tableName = "HQ_ITEM_CONV_MASTER"; // Specify your table name

			ResultSet primaryKeys = metaData.getPrimaryKeys(catalog, schemaPattern, tableName);

			System.out.println("Primary Keys for table '" + tableName + "':");
			while (primaryKeys.next()) {
				String pkTableName = primaryKeys.getString("TABLE_NAME");
				String pkColumnName = primaryKeys.getString("COLUMN_NAME");
				int keySeq = primaryKeys.getInt("KEY_SEQ");
				String pkName = primaryKeys.getString("PK_NAME");
				System.out.println("Table Name: " + pkTableName + ", Column Name: " + pkColumnName + ", Key Sequence: "
						+ keySeq + ", PK Name: " + pkName);
			}

			// Retrieve foreign keys
			ResultSet foreignKeys = metaData.getImportedKeys(catalog, schemaPattern, tableName);
			System.out.println("Foreign Keys for table '" + tableName + "':");
			while (foreignKeys.next()) {
				String fkTableName = foreignKeys.getString("FKTABLE_NAME");
				String fkColumnName = foreignKeys.getString("FKCOLUMN_NAME");
				String pkTableName = foreignKeys.getString("PKTABLE_NAME");
				String pkColumnName = foreignKeys.getString("PKCOLUMN_NAME");
				String fkName = foreignKeys.getString("FK_NAME");
				String pkName = foreignKeys.getString("PK_NAME");
				int keySeq = foreignKeys.getInt("KEY_SEQ");
				int updateRule = foreignKeys.getInt("UPDATE_RULE");
				int deleteRule = foreignKeys.getInt("DELETE_RULE");
				System.out.println("Foreign Key Table: " + fkTableName + ", Foreign Key Column: " + fkColumnName
						+ ", Primary Key Table: " + pkTableName + ", Primary Key Column: " + pkColumnName
						+ ", FK Name: " + fkName + ", PK Name: " + pkName + ", Key Sequence: " + keySeq
						+ ", Update Rule: " + updateRule + ", Delete Rule: " + deleteRule);
			}
			ResultSet schemas = metaData.getSchemas();
			while (schemas.next()) {
				String table_schem = schemas.getString("TABLE_SCHEM");
				String table_catalog = schemas.getString("TABLE_CATALOG");
				System.out.println("Table schema :" + table_schem + "Table catalog :" + table_catalog);
			}

		} catch (SQLException e) {
			e.printStackTrace();
		} finally {
			// Close resources
			try {
				if (connection != null)
					connection.close();
			} catch (SQLException e) {
				e.printStackTrace();
			}
		}
	}

	@Test
	public void fetchImageData() {
		String sql = "SELECT HQ_ITEM_CODE, GSS_FILE_ID, GSS_FILE_NAME, CRT_BY, CRT_DT_TIME, "
				+ "UPD_BY, UPD_DT_TIME, STATUS, A_ID, LIST_ID FROM HQ_ITEM_IMAGE_MAPPING";

		try (Connection con = DriverManager.getConnection(connectionUrl, user, password);
				PreparedStatement pstmt = con.prepareStatement(sql);
				ResultSet rs = pstmt.executeQuery()) {

			// Iterate through the ResultSet
			while (rs.next()) {
				// Fetch values from each column
				int hqItemCode = rs.getInt("HQ_ITEM_CODE");
				String gssFileId = rs.getString("GSS_FILE_ID");
				String gssFileName = rs.getString("GSS_FILE_NAME");
				String crtBy = rs.getString("CRT_BY");
				java.sql.Timestamp crtDtTime = rs.getTimestamp("CRT_DT_TIME");
				String updBy = rs.getString("UPD_BY");
				java.sql.Timestamp updDtTime = rs.getTimestamp("UPD_DT_TIME");
				int status = rs.getInt("STATUS");
				int aId = rs.getInt("A_ID");
				int listId = rs.getInt("LIST_ID");

				// Print the values (or process them as needed)
				System.out.println("HQ_ITEM_CODE: " + hqItemCode);
				System.out.println("GSS_FILE_ID: " + gssFileId);
				System.out.println("GSS_FILE_NAME: " + gssFileName);
				System.out.println("CRT_BY: " + crtBy);
				System.out.println("CRT_DT_TIME: " + crtDtTime);
				System.out.println("UPD_BY: " + updBy);
				System.out.println("UPD_DT_TIME: " + updDtTime);
				System.out.println("STATUS: " + status);
				System.out.println("A_ID: " + aId);
				System.out.println("LIST_ID: " + listId);
				System.out.println("-----------------------------");
			}

		} catch (SQLException e) {
			e.printStackTrace();
		}
	}

	@Test
	public void tableCreationAndExistenceInDB() {
		try (Connection con = DriverManager.getConnection(connectionUrl, user, password)) {
			// Retrieve Database Metadata
			DatabaseMetaData metaData = con.getMetaData();
			String tableName = "HQ_ITEM_CONV_MASTER"; // Specify your table name

			// Check if the table exists
			try (ResultSet tables = metaData.getTables(null, null, tableName, null)) {
				if (tables.next()) {
					System.out.println("Table '" + tableName + "' exists in the database.");

					// List columns in the table
					try (ResultSet columns = metaData.getColumns(null, null, tableName, null)) {
						System.out.println("Columns in table '" + tableName + "':");
						while (columns.next()) {
							String columnName = columns.getString("COLUMN_NAME");
							String columnType = columns.getString("TYPE_NAME");
							System.out.println("Column Name: " + columnName + ", Type: " + columnType);
						}
					}
				} else {
					System.out.println("Table '" + tableName + "' does not exist in the database.");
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

		try {
			// Step 1: Establish the connection
			connection = DriverManager.getConnection(connectionUrl, user, password);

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
	public void FileIdComparison() {
		Connection connection = null;
		PreparedStatement gssFileUploadStmt = null;
		PreparedStatement hqItemImageMappingStmt = null;
		ResultSet gssFileUploadRs = null;
		ResultSet hqItemImageMappingRs = null;

		try {
			// Establish the connection
			connection = DriverManager.getConnection(connectionUrl, user, password);

			// SQL to select FILE_ID from GSS_FILE_UPLOAD
			String selectGssFileUploadSql = "SELECT FILE_ID FROM GSS_FILE_UPLOAD WHERE ID = ?"; // Replace with the
																								// appropriate condition
			// SQL to select GSS_FILE_ID from HQ_ITEM_IMAGE_MAPPING
			String selectHqItemImageMappingSql = "SELECT GSS_FILE_ID FROM HQ_ITEM_IMAGE_MAPPING WHERE HQ_ITEM_CODE = ?"; // Replace
																															// with
																															// the
																															// appropriate
																															// condition

			// Prepare statements
			gssFileUploadStmt = connection.prepareStatement(selectGssFileUploadSql);
			hqItemImageMappingStmt = connection.prepareStatement(selectHqItemImageMappingSql);

			// Sample data for conditions
			int sampleId = 41; // Replace with the ID for which you want to fetch data
			int hqItemCode = 1217; // Replace with the actual HQ_ITEM_CODE

			// Set parameter for GSS_FILE_UPLOAD
			gssFileUploadStmt.setInt(1, sampleId);
			// Set parameter for HQ_ITEM_IMAGE_MAPPING
			hqItemImageMappingStmt.setInt(1, hqItemCode);

			// Execute queries and get results
			gssFileUploadRs = gssFileUploadStmt.executeQuery();
			hqItemImageMappingRs = hqItemImageMappingStmt.executeQuery();

			// Variables to store file IDs
			String fileIdFromGssFileUpload = null;
			String gssFileIdFromHqItemImageMapping = null;

			// Fetch results
			if (gssFileUploadRs.next()) {
				fileIdFromGssFileUpload = gssFileUploadRs.getString("FILE_ID");
				System.out.println("FILE_ID from GSS_FILE_UPLOAD: " + fileIdFromGssFileUpload);
			}

			if (hqItemImageMappingRs.next()) {
				gssFileIdFromHqItemImageMapping = hqItemImageMappingRs.getString("GSS_FILE_ID");
				System.out.println("GSS_FILE_ID from HQ_ITEM_IMAGE_MAPPING: " + gssFileIdFromHqItemImageMapping);
			}

			// Compare the values and print result
			if (fileIdFromGssFileUpload != null && fileIdFromGssFileUpload.equals(gssFileIdFromHqItemImageMapping)) {
				System.out.println(
						"Both FILE_ID from GSS_FILE_UPLOAD and GSS_FILE_ID from HQ_ITEM_IMAGE_MAPPING are the same.");
			} else {
				System.out.println(
						"FILE_ID from GSS_FILE_UPLOAD and GSS_FILE_ID from HQ_ITEM_IMAGE_MAPPING are NOT the same.");
			}

		} catch (SQLException e) {
			e.printStackTrace();
		} finally {
			// Close resources
			try {
				if (gssFileUploadRs != null)
					gssFileUploadRs.close();
				if (hqItemImageMappingRs != null)
					hqItemImageMappingRs.close();
				if (gssFileUploadStmt != null)
					gssFileUploadStmt.close();
				if (hqItemImageMappingStmt != null)
					hqItemImageMappingStmt.close();
				if (connection != null)
					connection.close();
			} catch (SQLException e) {
				e.printStackTrace();
			}
		}

	}

	@Test
	public void fileCheckInDatabase() {
		Connection connection = null;
		PreparedStatement pstmt = null;
		ResultSet rs = null;

		try {
			// Establish the connection
			connection = DriverManager.getConnection(connectionUrl, user, password);

			// SQL query to check if the file path exists in the FILE_NAME column
			String sql = "SELECT * FROM erp_outbound_logs WHERE FILE_NAME = ?";

			// Prepare the statement
			pstmt = connection.prepareStatement(sql);

			// Set the file path to search for
			String filePath = "/home/test/GoFrugalRCM/tomcat/../GoFrugalHQ/NetTrade/Transactions/Export/2/ITEMSMAST_20240903151112_21843.xml";
			pstmt.setString(1, filePath);

			// Execute the query
			rs = pstmt.executeQuery();

			// Check if the file is present in the database
			if (rs.next()) {

				// File is found, print the result
				System.out.println("File is present in the FILE_NAME column of ERP_OUTBOUND_LOGS table.");
				// Print all columns in the row
				int columnCount = rs.getMetaData().getColumnCount();
				for (int i = 1; i <= columnCount; i++) {
					System.out.println(rs.getMetaData().getColumnName(i) + ": " + rs.getString(i));
				}
			} else {
				// File is not found
				System.out.println("File is not present in the FILE_NAME column of ERP_OUTBOUND_LOGS table.");
			}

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

	}

	@Test
	public void checkNewColumn() {
		String tableName = "HQ_ITEMMASTER";
		String newColumnName = "ITEM_NAME";

		// Step 1: Establish a connection to the database
		try (Connection con = DriverManager.getConnection(connectionUrl, user, password)) {
			// Step 2: Get the DatabaseMetaData
			DatabaseMetaData dbMetaData = con.getMetaData();

			// Step 3: Check if the new column exists
			try (ResultSet rs = dbMetaData.getColumns(null, null, tableName, newColumnName)) {
				if (rs.next()) {
					System.out
							.println("The new column '" + newColumnName + "' exists in the table '" + tableName + "'.");
				} else {
					System.out.println(
							"The new column '" + newColumnName + "' does not exist in the table '" + tableName + "'.");
				}
			}
		} catch (SQLException e) {
			e.printStackTrace();
		}

	}

	@Test
	public void fetchDataUsingIndexBasis() {

		String query = "SELECT * FROM HQ_ITEM_IMAGE_MAPPING";

		try (Connection connection = DriverManager.getConnection(connectionUrl, user, password);
				PreparedStatement preparedStatement = connection.prepareStatement(query);
				ResultSet rs = preparedStatement.executeQuery()) {

			while (rs.next()) {
				// Fetching values using column indexes
				String hqItemCode = rs.getString(1); // HQ_ITEM_CODE
				String gssFileId = rs.getString(2); // GSS_FILE_ID
				String gssFileName = rs.getString(3); // GSS_FILE_NAME
				String createdBy = rs.getString(4); // CRT_BY
				String createdDateTime = rs.getString(5); // CRT_DT_TIME
				String updatedBy = rs.getString(6); // UPD_BY
				String updatedDateTime = rs.getString(7); // UPD_DT_TIME
				String status = rs.getString(8); // STATUS
				int aId = rs.getInt(9); // A_ID
				int listId = rs.getInt(10); // LIST_ID

				// Printing the fetched data
				System.out.println("HQ_ITEM_CODE: " + hqItemCode);
				System.out.println("GSS_FILE_ID: " + gssFileId);
				System.out.println("GSS_FILE_NAME: " + gssFileName);
				System.out.println("Created By: " + createdBy);
				System.out.println("Created DateTime: " + createdDateTime);
				System.out.println("Updated By: " + updatedBy);
				System.out.println("Updated DateTime: " + updatedDateTime);
				System.out.println("Status: " + status);
				System.out.println("A_ID: " + aId);
				System.out.println("LIST_ID: " + listId);
			}
		} catch (SQLException e) {
			e.printStackTrace();
		}
	}

	@Test
	public void alterTableExample() {

		Connection connection = null;
		Statement statement = null;

		try {
			// Establish the connection
			connection = DriverManager.getConnection(connectionUrl, user, password);

			// Create a Statement object
			statement = connection.createStatement();

			// Define the SQL query to alter the column size
			String sql = "ALTER TABLE erp_outbound_logs MODIFY FILE_NAME VARCHAR2(300)";

			// Execute the SQL query
			statement.executeUpdate(sql);

			System.out.println("Column FILE_NAME has been successfully altered to VARCHAR2(300).");

		} catch (SQLException e) {
			e.printStackTrace();
		} finally {
			// Close resources
			try {
				if (statement != null)
					statement.close();
				if (connection != null)
					connection.close();
			} catch (SQLException e) {
				e.printStackTrace();
			}
		}

	}

	@Test
	public void fetchthedataFromView() {
		Connection connection = null;
		Statement statement = null;
		ResultSet resultSet = null;

		try {
			// Establish the connection
			connection = DriverManager.getConnection(connectionUrl, user, password);

			// Create a Statement object
			statement = connection.createStatement();

			// Define the SQL query to fetch data from the view
			String sql = "SELECT HQ_ITEM_CODE, HQ_LIST_ID, VALUE, LIST_ORDER FROM view_item_att_dtl";

			// Execute the SQL query
			resultSet = statement.executeQuery(sql);

			// Process the result set
			while (resultSet.next()) {
				String hqItemCode = resultSet.getString("HQ_ITEM_CODE");
				String hqListId = resultSet.getString("HQ_LIST_ID");
				String value = resultSet.getString("VALUE");
				int listOrder = resultSet.getInt("LIST_ORDER");

				// Output the values
				System.out.println("HQ_ITEM_CODE: " + hqItemCode + ", HQ_LIST_ID: " + hqListId + ", VALUE: " + value
						+ ", LIST_ORDER: " + listOrder);
			}

		} catch (SQLException e) {
			e.printStackTrace();
		} finally {
			// Close resources
			try {
				if (resultSet != null)
					resultSet.close();
				if (statement != null)
					statement.close();
				if (connection != null)
					connection.close();
			} catch (SQLException e) {
				e.printStackTrace();
			}
		}
	}

	@Test
	public void createFunction() {

		String url = "jdbc:mysql://localhost:3306/sqlshackmergedemo";
		String user = "root";
		String password = "Akilan@12345";

		Connection conn = null;
		Statement stmt = null;

		String createFunctionSQL = "CREATE FUNCTION calculate_bonus(salary DECIMAL(10, 2)) \r\n"
				+ "RETURNS DECIMAL(10, 2)\r\n" + "DETERMINISTIC\r\n" + "BEGIN\r\n"
				+ "    DECLARE bonus DECIMAL(10, 2);\r\n" + "    SET bonus = salary * 0.10; -- Calculate 10% bonus\r\n"
				+ "    RETURN bonus;\r\n" + "END ";

		try {
			// Establish the connection
			conn = DriverManager.getConnection(url, user, password);

			// Create the statement
			stmt = conn.createStatement();

			// Execute the SQL to define the function
			stmt.execute(createFunctionSQL);

			System.out.println("Function 'calculate_bonus' created successfully!");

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

	@Test
	public void callFunction() {
		String url = "jdbc:mysql://localhost:3306/sqlshackmergedemo";
		String user = "root";
		String password = "Akilan@12345";

		String callFunctionSQL = "SELECT calculate_bonus(?)";

		// JDBC objects
		Connection conn = null;
		PreparedStatement pstmt = null;
		ResultSet rs = null;

		try {
			// Establish the connection
			conn = DriverManager.getConnection(url, user, password);

			// Create the PreparedStatement
			pstmt = conn.prepareStatement(callFunctionSQL);

			// Set the input parameter
			pstmt.setBigDecimal(1, new java.math.BigDecimal("80000.00")); // Input salary

			// Execute the query and get the result
			rs = pstmt.executeQuery();

			// Process the result
			if (rs.next()) {
				java.math.BigDecimal bonus = rs.getBigDecimal(1);
				System.out.println("Calculated Bonus: " + bonus);
			}

		} catch (SQLException e) {
			e.printStackTrace();
		} finally {
			// Clean up resources
			try {
				if (rs != null)
					rs.close();
				if (pstmt != null)
					pstmt.close();
				if (conn != null)
					conn.close();
			} catch (SQLException e) {
				e.printStackTrace();
			}
		}
	}

	@Test
	public void createFunctionTest() {

		String url = "jdbc:mysql://localhost:3306/sqlshackmergedemo";
		String user = "root";
		String password = "Akilan@12345";

		Connection conn = null;
		Statement stmt = null;
		String dropFunctionSQL = "DROP FUNCTION IF EXISTS sum4";
		String createFunctionSQL = "CREATE FUNCTION sum4(n1 DECIMAL(10, 2), n2 DECIMAL(10, 2)) "
				+ "RETURNS DECIMAL(10, 2) " + "DETERMINISTIC " + "BEGIN " + "    DECLARE temp DECIMAL(10, 2); "
				+ "    SET temp = n1 + n2; " + "    RETURN temp; " + "END";
		try {
			// Establish the connection
			conn = DriverManager.getConnection(url, user, password);

			// Create the statement
			stmt = conn.createStatement();

			stmt.execute(dropFunctionSQL);
			System.out.println("Function 'sum4' dropped if existed.");

			// Execute the SQL to create the function
			stmt.execute(createFunctionSQL);
			System.out.println("Function 'sum4' created successfully!");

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

	@Test
	public void callFunctionTest() {

		String url = "jdbc:mysql://localhost:3306/sqlshackmergedemo";
		String user = "root";
		String password = "Akilan@12345";
		Connection conn = null;
		PreparedStatement pstmt = null;
		ResultSet rs = null;

		String callFunctionSQL = "SELECT sum4(?, ?)";
		try {
			// Establish the connection
			conn = DriverManager.getConnection(url, user, password);

			// Create the PreparedStatement
			pstmt = conn.prepareStatement(callFunctionSQL);

			// Set the input parameters
			pstmt.setBigDecimal(1, new java.math.BigDecimal("10.00")); // n1
			pstmt.setBigDecimal(2, new java.math.BigDecimal("20.00")); // n2

			// Execute the query and get the result
			rs = pstmt.executeQuery();

			// Process the result
			if (rs.next()) {
				java.math.BigDecimal result = rs.getBigDecimal(1);
				System.out.println("Result of sum4: " + result);
			}

		} catch (SQLException e) {
			e.printStackTrace();
		} finally {
			// Clean up resources
			try {
				if (rs != null)
					rs.close();
				if (pstmt != null)
					pstmt.close();
				if (conn != null)
					conn.close();
			} catch (SQLException e) {
				e.printStackTrace();
			}
		}

	}

	@Test
	public void jdbcRowSet() {

		JdbcRowSet jdbcRowSet = null;

		try {
			jdbcRowSet = RowSetProvider.newFactory().createJdbcRowSet();
			jdbcRowSet.setUrl(connectionUrl);
			jdbcRowSet.setUsername(user);
			jdbcRowSet.setPassword(password);

			// Set SQL query
			jdbcRowSet.setCommand("SELECT * FROM HQ_ITEM_ATT_LIST ORDER BY LIST_ID DESC");
			jdbcRowSet.execute(); // Execute the query

			// Iterate through the result set
			while (jdbcRowSet.next()) {
				int listId = jdbcRowSet.getInt("LIST_ID");
				int aId = jdbcRowSet.getInt("A_ID");
				String listValue = jdbcRowSet.getString("LIST_VALUE");
				String createdBy = jdbcRowSet.getString("CRT_BY");
				String createdTime = jdbcRowSet.getString("CRT_DT_TIME");
				String updatedBy = jdbcRowSet.getString("UPD_BY");
				String updatedTime = jdbcRowSet.getString("UPD_DT_TIME");
				int revisionNo = jdbcRowSet.getInt("REVISION_NO");
				String status = jdbcRowSet.getString("STATUS");

				// Print the retrieved data
				System.out.println("LIST_ID: " + listId + ", A_ID: " + aId + ", LIST_VALUE: " + listValue + ", CRT_BY: "
						+ createdBy + ", CRT_DT_TIME: " + createdTime + ", UPD_BY: " + updatedBy + ", UPD_DT_TIME: "
						+ updatedTime + ", REVISION_NO: " + revisionNo + ", STATUS: " + status);
			}

		} catch (SQLException e) {
			e.printStackTrace();
		}
	}

	@Test
	public void JdbcRowSetNavigationExample() {
		JdbcRowSet jdbcRowSet = null;
		try {
			// Initialize JdbcRowSet
			jdbcRowSet = RowSetProvider.newFactory().createJdbcRowSet();

			jdbcRowSet.setUrl(connectionUrl);
			jdbcRowSet.setUsername(user);
			jdbcRowSet.setPassword(password);

			// Set SQL query
			jdbcRowSet.setCommand("SELECT HQ_ITEM_CODE, HQ_LIST_ID, VALUE, LIST_ORDER FROM VIEW_ITEM_ATT_DTL");

			// Execute the query
			jdbcRowSet.execute();

			// 1. Moving to the next row
			if (jdbcRowSet.next()) {
				System.out.println("Next Row: ");
				printRow(jdbcRowSet);
			}

			// 2. Moving to the previous row
			if (jdbcRowSet.previous()) {
				System.out.println("Previous Row: ");
				printRow(jdbcRowSet);
			}

			// 3. Moving to an absolute position (e.g., 3rd row)
			if (jdbcRowSet.absolute(3)) {
				System.out.println("Absolute Row 3: ");
				printRow(jdbcRowSet);
			}

			// 4. Moving relatively (e.g., move 2 rows forward from the current position)
			if (jdbcRowSet.relative(2)) {
				System.out.println("Relative move 2 rows forward: ");
				printRow(jdbcRowSet);
			}

		} catch (SQLException e) {
			e.printStackTrace();
		}
	}

	// Helper method to print the current row data
	private static void printRow(JdbcRowSet rowSet) throws SQLException {
		String itemCode = rowSet.getString("HQ_ITEM_CODE");
		int listId = rowSet.getInt("HQ_LIST_ID");
		String value = rowSet.getString("VALUE");
		int listOrder = rowSet.getInt("LIST_ORDER");

		System.out.println("HQ_ITEM_CODE: " + itemCode + ", HQ_LIST_ID: " + listId + ", VALUE: " + value
				+ ", LIST_ORDER: " + listOrder);
	}

	@Test
	public void rowSetListenerImpl() {
		JdbcRowSet rowSet = null;
		try {
			// Initialize JdbcRowSet
			rowSet = RowSetProvider.newFactory().createJdbcRowSet();
			rowSet.setUrl(connectionUrl);
			rowSet.setUsername(user);
			rowSet.setPassword(password);

			// Set SQL query
			rowSet.setCommand("SELECT HQ_ITEM_CODE, HQ_LIST_ID, VALUE, LIST_ORDER FROM VIEW_ITEM_ATT_DTL");

			// Add RowSetListener to capture cursor movements
			rowSet.addRowSetListener(new RowSetListenerImpl());

			// Execute the query
			rowSet.execute();

			// 1. Moving to the next row
			if (rowSet.next()) {
				System.out.println("Next Row: ");
				printRow(rowSet);
			}

			// 2. Moving to the previous row
			if (rowSet.previous()) {
				System.out.println("Previous Row: ");
				printRow(rowSet);
			}

			// 3. Moving to an absolute position (e.g., 3rd row)
			if (rowSet.absolute(3)) {
				System.out.println("Absolute Row 3: ");
				printRow(rowSet);
			}

			// 4. Moving relatively (e.g., move 2 rows forward from the current position)
			if (rowSet.relative(2)) {
				System.out.println("Relative move 2 rows forward: ");
				printRow(rowSet);
			}

		} catch (SQLException e) {
			e.printStackTrace();
		}
	}

	// RowSetListener implementation to capture events
	static class RowSetListenerImpl implements RowSetListener {

		@Override
		public void rowSetChanged(RowSetEvent event) {
			System.out.println("RowSet changed!");
		}

		@Override
		public void rowChanged(RowSetEvent event) {
			System.out.println("Row changed!");
		}

		@Override
		public void cursorMoved(RowSetEvent event) {
			System.out.println("Cursor moved!");
		}
	}

	// To check Tommorrow.
	@Test
	public void cachedRowsetExample() {

		CachedRowSet cachedRowSet = null;
		Connection con = null;

		Statement stmt = null;
		ResultSet resultSet = null;

		try {
			con = DriverManager.getConnection(connectionUrl, user, password);

			con.setAutoCommit(false);

			// Create and configure CachedRowSet
			cachedRowSet = RowSetProvider.newFactory().createCachedRowSet();

			cachedRowSet.setUrl(connectionUrl);
			cachedRowSet.setUsername(user);
			cachedRowSet.setPassword(password);

			// Set the command to fetch data
			cachedRowSet.setCommand(
					"SELECT LIST_ID, A_ID, LIST_VALUE, CRT_BY, CRT_DT_TIME, UPD_BY, UPD_DT_TIME, REVISION_NO, STATUS, BARCODE_GROUP, BARCODE_VAL, APPLIES_ONLINE, PARENT_LIST_ID, ATT_LIST_ORDER, ATT_LIST_VISIBLE, ATT_LIST_COUPON_ALLOWED, ATT_LIST_ERP_REF_CODE, APPLIES_MOBILE FROM HQ_ITEM_ATT_LIST");
			cachedRowSet.execute();

			// Iterate through the result set
			while (cachedRowSet.next()) {
				int listId = cachedRowSet.getInt("LIST_ID");
				int aId = cachedRowSet.getInt("A_ID");
				String listValue = cachedRowSet.getString("LIST_VALUE");
				String crtBy = cachedRowSet.getString("CRT_BY");
				String crtDtTime = cachedRowSet.getString("CRT_DT_TIME");
				String updBy = cachedRowSet.getString("UPD_BY");
				String updDtTime = cachedRowSet.getString("UPD_DT_TIME");
				int revisionNo = cachedRowSet.getInt("REVISION_NO");
				String status = cachedRowSet.getString("STATUS");
				String barcodeGroup = cachedRowSet.getString("BARCODE_GROUP");
				int barcodeVal = cachedRowSet.getInt("BARCODE_VAL");
				int appliesOnline = cachedRowSet.getInt("APPLIES_ONLINE");
				int parentListId = cachedRowSet.getInt("PARENT_LIST_ID");
				int attListOrder = cachedRowSet.getInt("ATT_LIST_ORDER");
				int attListVisible = cachedRowSet.getInt("ATT_LIST_VISIBLE");
				int attListCouponAllowed = cachedRowSet.getInt("ATT_LIST_COUPON_ALLOWED");
				String attListErpRefCode = cachedRowSet.getString("ATT_LIST_ERP_REF_CODE");
				int appliesMobile = cachedRowSet.getInt("APPLIES_MOBILE");

				// Print fetched values
				System.out.println("LIST_ID: " + listId + ", A_ID: " + aId + ", LIST_VALUE: " + listValue + ", CRT_BY: "
						+ crtBy + ", CRT_DT_TIME: " + crtDtTime + ", UPD_BY: " + updBy + ", UPD_DT_TIME: " + updDtTime
						+ ", REVISION_NO: " + revisionNo + ", STATUS: " + status + ", BARCODE_GROUP: " + barcodeGroup
						+ ", BARCODE_VAL: " + barcodeVal + ", APPLIES_ONLINE: " + appliesOnline + ", PARENT_LIST_ID: "
						+ parentListId + ", ATT_LIST_ORDER: " + attListOrder + ", ATT_LIST_VISIBLE: " + attListVisible
						+ ", ATT_LIST_COUPON_ALLOWED: " + attListCouponAllowed + ", ATT_LIST_ERP_REF_CODE: "
						+ attListErpRefCode + ", APPLIES_MOBILE: " + appliesMobile);
			}

			// Now, let's modify data in CachedRowSet and update the database
			cachedRowSet.absolute(1); // Move to the first row
			cachedRowSet.updateString("LIST_VALUE", "TEST-123");
			cachedRowSet.updateRow(); // Update the row in the CachedRowSet

			cachedRowSet.acceptChanges(con);
			con.commit();
			// Re-fetch the updated row data

			cachedRowSet.beforeFirst();
			stmt = con.createStatement();
			String query = "SELECT LIST_ID, A_ID, LIST_VALUE, CRT_BY, CRT_DT_TIME, UPD_BY, UPD_DT_TIME, REVISION_NO, STATUS, BARCODE_GROUP, BARCODE_VAL, APPLIES_ONLINE, PARENT_LIST_ID, ATT_LIST_ORDER, ATT_LIST_VISIBLE, ATT_LIST_COUPON_ALLOWED, ATT_LIST_ERP_REF_CODE, APPLIES_MOBILE FROM HQ_ITEM_ATT_LIST";
			resultSet = stmt.executeQuery(query);

			// Process the ResultSet
			while (resultSet.next()) {
				int listId = resultSet.getInt("LIST_ID");
				int aId = resultSet.getInt("A_ID");
				String listValue = resultSet.getString("LIST_VALUE");
				String crtBy = resultSet.getString("CRT_BY");
				String crtDtTime = resultSet.getString("CRT_DT_TIME");
				String updBy = resultSet.getString("UPD_BY");
				String updDtTime = resultSet.getString("UPD_DT_TIME");
				int revisionNo = resultSet.getInt("REVISION_NO");
				String status = resultSet.getString("STATUS");
				String barcodeGroup = resultSet.getString("BARCODE_GROUP");
				int barcodeVal = resultSet.getInt("BARCODE_VAL");
				int appliesOnline = resultSet.getInt("APPLIES_ONLINE");
				int parentListId = resultSet.getInt("PARENT_LIST_ID");
				int attListOrder = resultSet.getInt("ATT_LIST_ORDER");
				int attListVisible = resultSet.getInt("ATT_LIST_VISIBLE");
				int attListCouponAllowed = resultSet.getInt("ATT_LIST_COUPON_ALLOWED");
				String attListErpRefCode = resultSet.getString("ATT_LIST_ERP_REF_CODE");
				int appliesMobile = resultSet.getInt("APPLIES_MOBILE");

				// Print fetched values
				System.out.println("LIST_ID: " + listId + ", A_ID: " + aId + ", LIST_VALUE: " + listValue + ", CRT_BY: "
						+ crtBy + ", CRT_DT_TIME: " + crtDtTime + ", UPD_BY: " + updBy + ", UPD_DT_TIME: " + updDtTime
						+ ", REVISION_NO: " + revisionNo + ", STATUS: " + status + ", BARCODE_GROUP: " + barcodeGroup
						+ ", BARCODE_VAL: " + barcodeVal + ", APPLIES_ONLINE: " + appliesOnline + ", PARENT_LIST_ID: "
						+ parentListId + ", ATT_LIST_ORDER: " + attListOrder + ", ATT_LIST_VISIBLE: " + attListVisible
						+ ", ATT_LIST_COUPON_ALLOWED: " + attListCouponAllowed + ", ATT_LIST_ERP_REF_CODE: "
						+ attListErpRefCode + ", APPLIES_MOBILE: " + appliesMobile);
			}

		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			try {
				if (cachedRowSet != null) {
					cachedRowSet.close();
				}
			} catch (Exception e) {
				e.printStackTrace();
			}
		}
	}

	@Test
	public void cachedRowSetUpdation() {
		CachedRowSet cachedRowSet = null;

		Connection connection = null;

		try {
			// Establish connection to the database

			connection = DriverManager.getConnection(connectionUrl, user, password);

			connection.setAutoCommit(false);

			// Create and configure CachedRowSet
			cachedRowSet = RowSetProvider.newFactory().createCachedRowSet();
			cachedRowSet.setCommand(
					"SELECT LIST_ID, A_ID, LIST_VALUE, CRT_BY, CRT_DT_TIME, UPD_BY, UPD_DT_TIME, REVISION_NO, STATUS, BARCODE_GROUP, BARCODE_VAL, APPLIES_ONLINE, PARENT_LIST_ID, ATT_LIST_ORDER, ATT_LIST_VISIBLE, ATT_LIST_COUPON_ALLOWED, ATT_LIST_ERP_REF_CODE, APPLIES_MOBILE FROM HQ_ITEM_ATT_LIST");
			cachedRowSet.setUsername(user);
			cachedRowSet.setPassword(password);
			cachedRowSet.setUrl(connectionUrl);

			// Execute the query to populate the CachedRowSet
			cachedRowSet.execute();

			// Move to the first row and fetch data
			if (cachedRowSet.next()) {
				// Fetch values from the first row
				int listId = cachedRowSet.getInt("LIST_ID");
				String listValue = cachedRowSet.getString("LIST_VALUE");
				System.out.println("Before Update - LIST_ID: " + listId + ", LIST_VALUE: " + listValue);

				// Update LIST_VALUE in the first row
				cachedRowSet.updateString("LIST_VALUE", "5678912");
				cachedRowSet.updateRow(); // Commit the update locally

				// Sync the changes with the database
				cachedRowSet.acceptChanges(connection);
				connection.commit();
				// Re-fetch the updated row data
				cachedRowSet.beforeFirst(); // Move cursor before the first row
				while (cachedRowSet.next()) {
					int updatedListId = cachedRowSet.getInt("LIST_ID");
					String updatedListValue = cachedRowSet.getString("LIST_VALUE");
					System.out
							.println("After Update - LIST_ID: " + updatedListId + ", LIST_VALUE: " + updatedListValue);
				}
			}

		} catch (SQLException e) {
			e.printStackTrace();
		} finally {
			try {
				if (cachedRowSet != null)
					cachedRowSet.close();
				if (connection != null)
					connection.close();
			} catch (SQLException e) {
				e.printStackTrace();
			}
		}
	}

	@Test
	public void cachedUpdateRowSet() {

		CachedRowSet cachedRowSet = null;

		Connection connection = null;

		try {
			// Establish connection to the database

			connection = DriverManager.getConnection(connectionUrl, user, password);

			connection.setAutoCommit(false);

			// Create and configure CachedRowSet
			cachedRowSet = RowSetProvider.newFactory().createCachedRowSet();

			cachedRowSet.setUrl(connectionUrl);
			cachedRowSet.setUsername(user);
			cachedRowSet.setPassword(password);

			// Set the SQL query to fetch data
			cachedRowSet.setCommand(
					"SELECT LIST_ID, A_ID, LIST_VALUE, CRT_BY, CRT_DT_TIME, UPD_BY, UPD_DT_TIME, REVISION_NO, STATUS, BARCODE_GROUP, BARCODE_VAL, APPLIES_ONLINE, PARENT_LIST_ID, ATT_LIST_ORDER, ATT_LIST_VISIBLE, ATT_LIST_COUPON_ALLOWED, ATT_LIST_ERP_REF_CODE, APPLIES_MOBILE FROM HQ_ITEM_ATT_LIST");

			// Execute the query to fetch data into the CachedRowSet
			cachedRowSet.execute();

			// Iterate through the CachedRowSet and print the data
			System.out.println("Initial Data:");
			while (cachedRowSet.next()) {
				printRow(cachedRowSet);
			}

			// Update a specific field, e.g., modifying the VALUE field for a certain
			// HQ_ITEM_CODE
			cachedRowSet.beforeFirst(); // Move the cursor before the first row
			while (cachedRowSet.next()) {
				String listvalue = cachedRowSet.getString("LIST_VALUE");

				if ("FOOD CATEGORY".equals(listvalue)) { // Example: Update row with HQ_ITEM_CODE "ITEM123"
					cachedRowSet.updateString("LIST_VALUE", "FOOD CATEGORY-QTY"); // Update the VALUE field
					cachedRowSet.updateRow(); // Mark the current row as updated
					System.out.println("Updated row with LIST_VALUE ' FOOD CATEGORY-QTY'.");
				}
			}

			// Sync the changes with the database
			cachedRowSet.acceptChanges(connection);
			connection.commit();

			// Fetch and print the updated data
			cachedRowSet.beforeFirst(); // Move the cursor before the first row again
			System.out.println("Updated Data:");
			while (cachedRowSet.next()) {
				printRow(cachedRowSet);
			}

		} catch (SQLException e) {
			e.printStackTrace();
		}
	}

	// Helper method to print the current row data
	private static void printRow(CachedRowSet rowSet) throws SQLException {
		int listId = rowSet.getInt("LIST_ID");
		int aId = rowSet.getInt("A_ID");
		String listValue = rowSet.getString("LIST_VALUE");
		String crtBy = rowSet.getString("CRT_BY");
		String crtDtTime = rowSet.getString("CRT_DT_TIME");
		String updBy = rowSet.getString("UPD_BY");
		String updDtTime = rowSet.getString("UPD_DT_TIME");
		int revisionNo = rowSet.getInt("REVISION_NO");
		String status = rowSet.getString("STATUS");
		String barcodeGroup = rowSet.getString("BARCODE_GROUP");
		int barcodeVal = rowSet.getInt("BARCODE_VAL");
		int appliesOnline = rowSet.getInt("APPLIES_ONLINE");
		int parentListId = rowSet.getInt("PARENT_LIST_ID");
		int attListOrder = rowSet.getInt("ATT_LIST_ORDER");
		int attListVisible = rowSet.getInt("ATT_LIST_VISIBLE");
		int attListCouponAllowed = rowSet.getInt("ATT_LIST_COUPON_ALLOWED");
		String attListErpRefCode = rowSet.getString("ATT_LIST_ERP_REF_CODE");
		int appliesMobile = rowSet.getInt("APPLIES_MOBILE");

		// Print fetched values
		System.out.println("LIST_ID: " + listId + ", A_ID: " + aId + ", LIST_VALUE: " + listValue + ", CRT_BY: " + crtBy
				+ ", CRT_DT_TIME: " + crtDtTime + ", UPD_BY: " + updBy + ", UPD_DT_TIME: " + updDtTime
				+ ", REVISION_NO: " + revisionNo + ", STATUS: " + status + ", BARCODE_GROUP: " + barcodeGroup
				+ ", BARCODE_VAL: " + barcodeVal + ", APPLIES_ONLINE: " + appliesOnline + ", PARENT_LIST_ID: "
				+ parentListId + ", ATT_LIST_ORDER: " + attListOrder + ", ATT_LIST_VISIBLE: " + attListVisible
				+ ", ATT_LIST_COUPON_ALLOWED: " + attListCouponAllowed + ", ATT_LIST_ERP_REF_CODE: " + attListErpRefCode
				+ ", APPLIES_MOBILE: " + appliesMobile);
	}

	@Test
	public void cachedRowSetUpdate() {
		CachedRowSet cachedRowSet = null;
		Connection connection = null;

		try {
			// Establish connection to the database
			connection = DriverManager.getConnection(connectionUrl, user, password);
			connection.setAutoCommit(false);

			// Create and configure CachedRowSet
			cachedRowSet = RowSetProvider.newFactory().createCachedRowSet();
			cachedRowSet.setCommand("SELECT LIST_ID, A_ID, LIST_VALUE, CRT_BY, CRT_DT_TIME, "
					+ "UPD_BY, UPD_DT_TIME, REVISION_NO, STATUS, BARCODE_GROUP, BARCODE_VAL, "
					+ "APPLIES_ONLINE, PARENT_LIST_ID, ATT_LIST_ORDER, ATT_LIST_VISIBLE, "
					+ "ATT_LIST_COUPON_ALLOWED, ATT_LIST_ERP_REF_CODE, APPLIES_MOBILE FROM HQ_ITEM_ATT_LIST");
			cachedRowSet.setUsername(user);
			cachedRowSet.setPassword(password);
			cachedRowSet.setUrl(connectionUrl);

			// Execute the query to populate the CachedRowSet
			cachedRowSet.execute();

			// Iterate through all rows
			boolean isFirstRowUpdated = false;
			while (cachedRowSet.next()) {
				// Fetch values from each row
				int listId = cachedRowSet.getInt("LIST_ID");
				String listValue = cachedRowSet.getString("LIST_VALUE");
				System.out.println("Before Update - LIST_ID: " + listId + ", LIST_VALUE: " + listValue);

				// Update the first row and break the loop
				if (!isFirstRowUpdated) {
					cachedRowSet.updateString("LIST_VALUE", "VEG CATEGORY");
					cachedRowSet.updateRow(); // Commit the update locally
					isFirstRowUpdated = true; // Mark that the first row has been updated
					System.out.println("First row updated.");
				}
			}

			// Sync the changes with the database after all updates
			cachedRowSet.acceptChanges(connection);
			connection.commit();

			// Re-fetch the updated row data
			cachedRowSet.beforeFirst(); // Move cursor before the first row
			System.out.println("After Update:");
			while (cachedRowSet.next()) {
				int updatedListId = cachedRowSet.getInt("LIST_ID");
				String updatedListValue = cachedRowSet.getString("LIST_VALUE");
				System.out.println("LIST_ID: " + updatedListId + ", LIST_VALUE: " + updatedListValue);
			}

		} catch (SQLException e) {
			e.printStackTrace();
		} finally {
			try {
				if (cachedRowSet != null)
					cachedRowSet.close();
				if (connection != null)
					connection.close();
			} catch (SQLException e) {
				e.printStackTrace();
			}
		}

	}

	@Test
	public void webrowSetJDBC() {
		Connection con = null;
		WebRowSet webRowSet = null;

		try {
			// Establish the connection to the database
			con = DriverManager.getConnection(connectionUrl, user, password);

			// Create and configure WebRowSet
			webRowSet = RowSetProvider.newFactory().createWebRowSet();
			webRowSet.setUrl(connectionUrl);
			webRowSet.setUsername(user);
			webRowSet.setPassword(password);

			// Set the command to fetch data
			webRowSet.setCommand("SELECT * FROM HQ_CP_HDR WHERE PO_NO = 9");
			webRowSet.execute();

			// Write WebRowSet to XML file
			File xmlFile = new File("C:\\Users\\akilan-18633\\Desktop\\WorkSpace\\TESTAUTOMATION\\data\\podata.xml");
			try (FileWriter writer = new FileWriter(xmlFile)) {
				webRowSet.writeXml(writer);

				try {
					// Load the XML file
					File xmlF = new File(
							"C:\\Users\\akilan-18633\\Desktop\\WorkSpace\\TESTAUTOMATION\\data\\podata.xml"); // Specify
																												// the
																												// path
																												// to
																												// your
																												// XML
																												// file
					DocumentBuilderFactory documentFactory = DocumentBuilderFactory.newInstance();
					DocumentBuilder documentBuilder = documentFactory.newDocumentBuilder();
					Document document = documentBuilder.parse(xmlF);

					// Get the root element
					Element root = document.getDocumentElement();

					// Find the <datasource> element
					Element datasourceElement = (Element) root.getElementsByTagName("datasource").item(0);
					System.out.println(datasourceElement.getNodeName()); // datasource
					System.out.println(datasourceElement.getNodeValue());
					NodeList list = datasourceElement.getChildNodes();
					System.out.println(list.getLength());
					if (datasourceElement != null) {
						// Check if <datasource> contains <null/> or is empty
						if (datasourceElement.getChildNodes().getLength() > 0
								&& datasourceElement.getFirstChild().getNodeName().equals("null")) {
							// Remove <null/> if present
							datasourceElement.removeChild(datasourceElement.getFirstChild());
						}
						// Add your correct data here. If there is no data to set, you can leave the
						// element empty.
						// Example: datasourceElement.setTextContent("newData");
					}

					// Save the changes to the XML file
					TransformerFactory transformerFactory = TransformerFactory.newInstance();
					Transformer transformer = transformerFactory.newTransformer();
					DOMSource domSource = new DOMSource(document);
					StreamResult streamResult = new StreamResult(xmlF);

					transformer.transform(domSource, streamResult);

					System.out.println("XML file updated successfully.");

				} catch (Exception e) {
					e.printStackTrace();
				}

				webRowSet.close();
				System.out.println("Data written to XML file.");
			} catch (IOException e) {
				e.printStackTrace();
			}

			// Read WebRowSet from XML file
			try (FileReader reader = new FileReader(xmlFile)) {
				webRowSet = RowSetProvider.newFactory().createWebRowSet();
				webRowSet.setUrl(connectionUrl);
				webRowSet.setUsername(user);
				webRowSet.setPassword(password);

				webRowSet.readXml(reader);
				System.out.println("Data read from XML file.");

				// Iterate through the result set
				while (webRowSet.next()) {
					int cpId = webRowSet.getInt("CP_ID");
					String poNo = webRowSet.getString("PO_NO");
					String cpDate = webRowSet.getString("CP_DATE");
					String hqDistCode = webRowSet.getString("HQ_DIST_CODE");
					String hqItemCode = webRowSet.getString("HQ_ITEM_CODE");
					String status = webRowSet.getString("STATUS");
					String poDate = webRowSet.getString("PO_DATE");
					int unitStock = webRowSet.getInt("UNIT_STOCK");
					int freeQty = webRowSet.getInt("FREE_QTY");
					double orderRate = webRowSet.getDouble("ORDER_RATE");
					double pdisc = webRowSet.getDouble("PDISC");
					double pdiscAmt = webRowSet.getDouble("PDISC_AMT");
					double tax = webRowSet.getDouble("TAX");
					double taxAmt = webRowSet.getDouble("TAX_AMT");
					double amount = webRowSet.getDouble("AMOUNT");
					String mrcNo = webRowSet.getString("MRC_NO");
					int itemItemPerUnit = webRowSet.getInt("ITEM_ITEM_PER_UNIT");
					String cpTranType = webRowSet.getString("CP_TRAN_TYPE");
					double orderQty = webRowSet.getDouble("ORDER_QTY");
					String cpItemNarration = webRowSet.getString("CP_ITEM_NARRATION");
					double mrp = webRowSet.getDouble("MRP");
					double sellp = webRowSet.getDouble("SELLP");
					double netOrderRate = webRowSet.getDouble("NET_ORDER_RATE");
					double margin = webRowSet.getDouble("MARGIN");
					double cashDiscAmt = webRowSet.getDouble("CASH_DISC_AMT");
					double cpFreightChrg = webRowSet.getDouble("CP_FREIGHT_CHRG");
					double saleTaxPer = webRowSet.getDouble("SALE_TAX_PER");
					String expDate = webRowSet.getString("EXP_DATE");
					String batchNo = webRowSet.getString("BATCH_NO");
					String combinationId = webRowSet.getString("COMBINATION_ID");
					double profit = webRowSet.getDouble("PROFIT");
					int formulaId = webRowSet.getInt("FORMULA_ID");
					int poRecdQty = webRowSet.getInt("PO_RECD_QTY");
					double surChargePer = webRowSet.getDouble("SUR_CHARGE_PER");
					double surChargeValue = webRowSet.getDouble("SUR_CHARGE_VALUE");
					double addiTaxPer = webRowSet.getDouble("ADDI_TAX_PER");
					double addiTaxAmt = webRowSet.getDouble("ADDI_TAX_AMT");
					double cessPer = webRowSet.getDouble("CESS_PER");
					double cessAmt = webRowSet.getDouble("CESS_AMT");
					double edCessPer = webRowSet.getDouble("ED_CESS_PER");
					double edCessAmt = webRowSet.getDouble("ED_CESS_AMT");
					double addiEdCessPer = webRowSet.getDouble("ADDI_ED_CESS_PER");
					double addiEdCessAmt = webRowSet.getDouble("ADDI_ED_CESS_AMT");
					double exciseDutyPer = webRowSet.getDouble("EXCISEDUTY_PER");
					double exciseDutyAmt = webRowSet.getDouble("EXCISEDUTY_AMT");
					double extraCessAmt = webRowSet.getDouble("EXTRA_CESS_AMT");
					double packAmt = webRowSet.getDouble("PACK_AMT");
					int uomQty = webRowSet.getInt("UOM_QTY");
					String uomType = webRowSet.getString("UOM_TYPE");
					double convFactor = webRowSet.getDouble("CONV_FACTOR");
					int poCpSlno = webRowSet.getInt("PO_CP_SLNO");
					double orderUomRate = webRowSet.getDouble("ORDER_UOM_RATE");
					int schemeOfferId = webRowSet.getInt("SCHEME_OFFERID");
					double ssdPercent = webRowSet.getDouble("SSDPERCENT");
					double ssdAmt = webRowSet.getDouble("SSDAMT");
					double mdfDiscPer = webRowSet.getDouble("MDFDISCPER");
					double mdfDiscAmt = webRowSet.getDouble("MDFDISCAMT");
					String delvryRebateLtr = webRowSet.getString("DELVRYREBATELTR");
					double delvryRebateAmt = webRowSet.getDouble("DELVRYREBATEAMT");
					double flatDiscPerQty = webRowSet.getDouble("FLATDISCPERQTY");
					double flatDiscAmt = webRowSet.getDouble("FLATDISCAMT");
					double pdis = webRowSet.getDouble("PDIS");
					double pdisAmt = webRowSet.getDouble("PDISAMT");
					double gschDis = webRowSet.getDouble("GSCHDIS");
					double gschDisAmt = webRowSet.getDouble("GSCHDISAMT");
					int totalCpQty = webRowSet.getInt("TOTAL_CP_QTY");
					int totalPufQty = webRowSet.getInt("TOTAL_PUF_QTY");
					int dcId = webRowSet.getInt("DC_ID");
					String cpGstCode = webRowSet.getString("CP_GST_CODE");
					double cpSgstPerc = webRowSet.getDouble("CP_SGST_PERC");
					double cpCgstPerc = webRowSet.getDouble("CP_CGST_PERC");
					double cpIgstPerc = webRowSet.getDouble("CP_IGST_PERC");
					double cpCessPerc = webRowSet.getDouble("CP_CESS_PERC");
					double cpSgstAmt = webRowSet.getDouble("CP_SGST_AMT");
					double cpCgstAmt = webRowSet.getDouble("CP_CGST_AMT");
					double cpIgstAmt = webRowSet.getDouble("CP_IGST_AMT");
					double cpCessAmt = webRowSet.getDouble("CP_CESS_AMT");
					String cpGstBasedOn = webRowSet.getString("CP_GST_BASEDON");

					// Print all fetched values
					System.out.println("CP_ID: " + cpId + ", PO_NO: " + poNo + ", CP_DATE: " + cpDate
							+ ", HQ_DIST_CODE: " + hqDistCode + ", HQ_ITEM_CODE: " + hqItemCode + ", STATUS: " + status
							+ ", PO_DATE: " + poDate + ", UNIT_STOCK: " + unitStock + ", FREE_QTY: " + freeQty
							+ ", ORDER_RATE: " + orderRate + ", PDISC: " + pdisc + ", PDISC_AMT: " + pdiscAmt
							+ ", TAX: " + tax + ", TAX_AMT: " + taxAmt + ", AMOUNT: " + amount + ", MRC_NO: " + mrcNo
							+ ", ITEM_ITEM_PER_UNIT: " + itemItemPerUnit + ", CP_TRAN_TYPE: " + cpTranType
							+ ", ORDER_QTY: " + orderQty + ", CP_ITEM_NARRATION: " + cpItemNarration + ", MRP: " + mrp
							+ ", SELLP: " + sellp + ", NET_ORDER_RATE: " + netOrderRate + ", MARGIN: " + margin
							+ ", CASH_DISC_AMT: " + cashDiscAmt + ", CP_FREIGHT_CHRG: " + cpFreightChrg
							+ ", SALE_TAX_PER: " + saleTaxPer + ", EXP_DATE: " + expDate + ", BATCH_NO: " + batchNo
							+ ", COMBINATION_ID: " + combinationId + ", PROFIT: " + profit + ", FORMULA_ID: "
							+ formulaId + ", PO_RECD_QTY: " + poRecdQty + ", SUR_CHARGE_PER: " + surChargePer
							+ ", SUR_CHARGE_VALUE: " + surChargeValue + ", ADDI_TAX_PER: " + addiTaxPer
							+ ", ADDI_TAX_AMT: " + addiTaxAmt + ", CESS_PER: " + cessPer + ", CESS_AMT: " + cessAmt
							+ ", ED_CESS_PER: " + edCessPer + ", ED_CESS_AMT: " + edCessAmt + ", ADDI_ED_CESS_PER: "
							+ addiEdCessPer + ", ADDI_ED_CESS_AMT: " + addiEdCessAmt + ", EXCISEDUTY_PER: "
							+ exciseDutyPer + ", EXCISEDUTY_AMT: " + exciseDutyAmt + ", EXTRA_CESS_AMT: " + extraCessAmt
							+ ", PACK_AMT: " + packAmt + ", UOM_QTY: " + uomQty + ", UOM_TYPE: " + uomType
							+ ", CONV_FACTOR: " + convFactor + ", PO_CP_SLNO: " + poCpSlno + ", ORDER_UOM_RATE: "
							+ orderUomRate + ", SCHEME_OFFERID: " + schemeOfferId + ", SSDPERCENT: " + ssdPercent
							+ ", SSDAMT: " + ssdAmt + ", MDFDISCPER: " + mdfDiscPer + ", MDFDISCAMT: " + mdfDiscAmt
							+ ", DELVRYREBATELTR: " + delvryRebateLtr + ", DELVRYREBATEAMT: " + delvryRebateAmt
							+ ", FLATDISCPERQTY: " + flatDiscPerQty + ", FLATDISCAMT: " + flatDiscAmt + ", PDIS: "
							+ pdis + ", PDISAMT: " + pdisAmt + ", GSCHDIS: " + gschDis + ", GSCHDISAMT: " + gschDisAmt
							+ ", TOTAL_CP_QTY: " + totalCpQty + ", TOTAL_PUF_QTY: " + totalPufQty + ", DC_ID: " + dcId
							+ ", CP_GST_CODE: " + cpGstCode + ", CP_SGST_PERC: " + cpSgstPerc + ", CP_CGST_PERC: "
							+ cpCgstPerc + ", CP_IGST_PERC: " + cpIgstPerc + ", CP_CESS_PERC: " + cpCessPerc
							+ ", CP_SGST_AMT: " + cpSgstAmt + ", CP_CGST_AMT: " + cpCgstAmt + ", CP_IGST_AMT: "
							+ cpIgstAmt + ", CP_CESS_AMT: " + cpCessAmt + ", CP_GST_BASEDON: " + cpGstBasedOn);
				}
			} catch (IOException e) {
				e.printStackTrace();
			}

		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			// Clean up resources
			try {
				if (webRowSet != null) {
					webRowSet.close();
				}
				if (con != null) {
					con.close();
				}
			} catch (SQLException se) {
				se.printStackTrace();
			}
		}

	}

	@Test
	public void xmlDataUpdate() {

		try {
			// Load the XML file
			File xmlFile = new File("C:\\Users\\akilan-18633\\Desktop\\WorkSpace\\TESTAUTOMATION\\data\\podata.xml"); // Specify
																														// the
																														// path
																														// to
																														// your
																														// XML
																														// file
			DocumentBuilderFactory documentFactory = DocumentBuilderFactory.newInstance();
			DocumentBuilder documentBuilder = documentFactory.newDocumentBuilder();
			Document document = documentBuilder.parse(xmlFile);

			// Get the root element
			Element root = document.getDocumentElement();

			// Find the <datasource> element
			Element datasourceElement = (Element) root.getElementsByTagName("datasource").item(0);
			System.out.println(datasourceElement.getNodeName()); // datasource
			System.out.println(datasourceElement.getNodeValue());
			NodeList list = datasourceElement.getChildNodes();
			System.out.println(list.getLength());
			if (datasourceElement != null) {
				// Check if <datasource> contains <null/> or is empty
				if (datasourceElement.getChildNodes().getLength() > 0
						&& datasourceElement.getFirstChild().getNodeName().equals("null")) {
					// Remove <null/> if present
					datasourceElement.removeChild(datasourceElement.getFirstChild());
				}
				// Add your correct data here. If there is no data to set, you can leave the
				// element empty.
				// Example: datasourceElement.setTextContent("newData");
			}

			// Save the changes to the XML file
			TransformerFactory transformerFactory = TransformerFactory.newInstance();
			Transformer transformer = transformerFactory.newTransformer();
			DOMSource domSource = new DOMSource(document);
			StreamResult streamResult = new StreamResult(xmlFile);

			transformer.transform(domSource, streamResult);

			System.out.println("XML file updated successfully.");

		} catch (Exception e) {
			e.printStackTrace();
		}

	}

	@Test
	public void RowSetJDBC() {

		Connection con = null;
		Statement stmt = null;
		CachedRowSet crs1 = null;
		CachedRowSet crs2 = null;
		JoinRowSet joinRowSet = null;

		try {

			// Establish connection
			con = DriverManager.getConnection(connectionUrl, user, password);
			stmt = con.createStatement();

			// Create and populate the first CachedRowSet
			crs1 = RowSetProvider.newFactory().createCachedRowSet();
			ResultSet rs1 = stmt.executeQuery("SELECT PO_NO, SUPPLIER_ID, STATUS FROM hq_po_hdr WHERE PO_NO = 21");
			crs1.populate(rs1);

			// Create and populate the second CachedRowSet
			crs2 = RowSetProvider.newFactory().createCachedRowSet();
			ResultSet rs2 = stmt.executeQuery(
					"SELECT CP_ID, PO_NO, HQ_DIST_CODE, HQ_ITEM_CODE, STATUS, ORDER_RATE, AMOUNT, ORDER_QTY, MRP, SELLP, NET_ORDER_RATE, ORDER_UOM_RATE, CP_GST_CODE FROM hq_cp_hdr WHERE PO_NO = 21");
			crs2.populate(rs2);

			// Create a JoinRowSet and add the two CachedRowSets
			joinRowSet = RowSetProvider.newFactory().createJoinRowSet();
			joinRowSet.addRowSet(crs1, "PO_NO");
			joinRowSet.addRowSet(crs2, "PO_NO");

			// Process the joined data
			while (joinRowSet.next()) {
				// Fetch data from both tables
				int poNo = joinRowSet.getInt("PO_NO");
				String supplierId = joinRowSet.getString("SUPPLIER_ID");
				String poStatus = joinRowSet.getString("STATUS");
				int cpId = joinRowSet.getInt("CP_ID");
				String hqDistCode = joinRowSet.getString("HQ_DIST_CODE");
				String hqItemCode = joinRowSet.getString("HQ_ITEM_CODE");
				double orderRate = joinRowSet.getDouble("ORDER_RATE");
				double amount = joinRowSet.getDouble("AMOUNT");
				int orderQty = joinRowSet.getInt("ORDER_QTY");
				double mrp = joinRowSet.getDouble("MRP");
				double sellp = joinRowSet.getDouble("SELLP");
				double netOrderRate = joinRowSet.getDouble("NET_ORDER_RATE");
				double orderUomRate = joinRowSet.getDouble("ORDER_UOM_RATE");
				String cpGstCode = joinRowSet.getString("CP_GST_CODE");

				// Print the fetched data
				System.out.println("PO_NO: " + poNo + ", SUPPLIER_ID: " + supplierId + ", PO_STATUS: " + poStatus
						+ ", CP_ID: " + cpId + ", HQ_DIST_CODE: " + hqDistCode + ", HQ_ITEM_CODE: " + hqItemCode
						+ ", ORDER_RATE: " + orderRate + ", AMOUNT: " + amount + ", ORDER_QTY: " + orderQty + ", MRP: "
						+ mrp + ", SELLP: " + sellp + ", NET_ORDER_RATE: " + netOrderRate + ", ORDER_UOM_RATE: "
						+ orderUomRate + ", CP_GST_CODE: " + cpGstCode);
			}

		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			// Clean up resources
			try {
				if (crs1 != null)
					crs1.close();
				if (crs2 != null)
					crs2.close();
				if (joinRowSet != null)
					joinRowSet.close();
				if (stmt != null)
					stmt.close();
				if (con != null)
					con.close();
			} catch (SQLException se) {
				se.printStackTrace();
			}
		}
	}

	@Test
	public void joinRowSetJDBC() {
		Connection con = null;
		Statement stmt = null;
		CachedRowSet crs1 = null;
		CachedRowSet crs2 = null;
		JoinRowSet joinRowSet = null;

		try {

			// Establish connection
			con = DriverManager.getConnection(connectionUrl, user, password);
			stmt = con.createStatement();

			// Create and populate the first CachedRowSet (HQ_ITEM_ATT_DTL)
			crs1 = RowSetProvider.newFactory().createCachedRowSet();
			ResultSet rs1 = stmt.executeQuery("SELECT HQ_LIST_ID, A_ID, VALUE FROM HQ_ITEM_ATT_DTL");
			crs1.populate(rs1);

			// Create and populate the second CachedRowSet (HQ_AREA_ATT_LIST)
			crs2 = RowSetProvider.newFactory().createCachedRowSet();
			ResultSet rs2 = stmt.executeQuery("SELECT LIST_ID, A_ID, LIST_VALUE FROM HQ_AREA_ATT_LIST");
			crs2.populate(rs2);

			// Create JoinRowSet and join both CachedRowSets on A_ID
			joinRowSet = RowSetProvider.newFactory().createJoinRowSet();
			joinRowSet.addRowSet(crs1, "A_ID");
			joinRowSet.addRowSet(crs2, "A_ID");

			// Process the joined data
			while (joinRowSet.next()) {
				int listId1 = joinRowSet.getInt("LIST_ID"); // from HQ_ITEM_ATT_DTL
				String listValue1 = joinRowSet.getString("LIST_VALUE"); // from HQ_ITEM_ATT_DTL
				int listId2 = joinRowSet.getInt("LIST_ID"); // from HQ_AREA_ATT_LIST
				String listValue2 = joinRowSet.getString("LIST_VALUE"); // from HQ_AREA_ATT_LIST
				int aId = joinRowSet.getInt("A_ID"); // common A_ID field

				System.out.println("LIST_ID1: " + listId1 + ", LIST_VALUE1: " + listValue1 + ", LIST_ID2: " + listId2
						+ ", LIST_VALUE2: " + listValue2 + ", A_ID: " + aId);
			}

		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			// Clean up resources
			try {
				if (crs1 != null)
					crs1.close();
				if (crs2 != null)
					crs2.close();
				if (joinRowSet != null)
					joinRowSet.close();
				if (stmt != null)
					stmt.close();
				if (con != null)
					con.close();
			} catch (SQLException se) {
				se.printStackTrace();
			}
		}
	}

	@Test
	public void FilteredRowSetExample() {

		try {
			// Step 1: Create and populate a CachedRowSet
			CachedRowSet cachedRowSet = RowSetProvider.newFactory().createCachedRowSet();
			cachedRowSet.setUrl(connectionUrl);
			cachedRowSet.setUsername(user);
			cachedRowSet.setPassword(password);
			String a = "SELECT CP_ID, PO_NO, CP_DATE, HQ_DIST_CODE, HQ_ITEM_CODE, STATUS, PO_DATE, UNIT_STOCK, FREE_QTY, "
					+ "ORDER_RATE, PDISC, PDISC_AMT, TAX, TAX_AMT, AMOUNT, MRC_NO, ITEM_ITEM_PER_UNIT, CP_TRAN_TYPE, ORDER_QTY, "
					+ "CP_ITEM_NARRATION, MRP, SELLP, NET_ORDER_RATE, MARGIN, CASH_DISC_AMT, CP_FREIGHT_CHRG, SALE_TAX_PER, "
					+ "EXP_DATE, BATCH_NO, COMBINATION_ID, PROFIT, FORMULA_ID, PO_RECD_QTY, SUR_CHARGE_PER, SUR_CHARGE_VALUE, "
					+ "ADDI_TAX_PER, ADDI_TAX_AMT, CESS_PER, CESS_AMT, ED_CESS_PER, ED_CESS_AMT, ADDI_ED_CESS_PER, ADDI_ED_CESS_AMT, "
					+ "EXCISEDUTY_PER, EXCISEDUTY_AMT, EXTRA_CESS_AMT, PACK_AMT, UOM_QTY, UOM_TYPE, CONV_FACTOR, PO_CP_SLNO, "
					+ "ORDER_UOM_RATE, SCHEME_OFFERID, SSDPERCENT, SSDAMT, MDFDISCPER, MDFDISCAMT, DELVRYREBATELTR, DELVRYREBATEAMT, "
					+ "FLATDISCPERQTY, FLATDISCAMT, PDIS, PDISAMT, GSCHDIS, GSCHDISAMT, TOTAL_CP_QTY, TOTAL_PUF_QTY, DC_ID, "
					+ "CP_GST_CODE, CP_SGST_PERC, CP_CGST_PERC, CP_IGST_PERC, CP_CESS_PERC, CP_SGST_AMT, CP_CGST_AMT, CP_IGST_AMT, "
					+ "CP_CESS_AMT, CP_GST_BASEDON " + "FROM hq_cp_hdr " + "WHERE PO_NO > 30";

			cachedRowSet.setCommand(a);
			cachedRowSet.execute();

			// Step 2: Create a FilteredRowSet and set its source
			FilteredRowSet filteredRowSet = RowSetProvider.newFactory().createFilteredRowSet();
			filteredRowSet.populate(cachedRowSet);

			// Step 3: Define filtering criteria
			filteredRowSet.setFilter(new Predicate() {

				@Override
				public boolean evaluate(RowSet rs) {
					try {
						if (filteredRowSet.getInt("PO_NO") > 30) {
							return true;
						}
					} catch (SQLException e) {
						e.printStackTrace();
					}
					return false;
				}

				@Override
				public boolean evaluate(Object value, int column) throws SQLException {

					return false;
				}

				@Override
				public boolean evaluate(Object value, String columnName) throws SQLException {

					return false;
				}
			});

			// Step 4: Iterate through the filtered results
			while (filteredRowSet.next()) {
				int cpId = filteredRowSet.getInt("CP_ID");
				String poNo = filteredRowSet.getString("PO_NO");
				String cpDate = filteredRowSet.getString("CP_DATE");
				String hqDistCode = filteredRowSet.getString("HQ_DIST_CODE");
				String hqItemCode = filteredRowSet.getString("HQ_ITEM_CODE");
				String status = filteredRowSet.getString("STATUS");
				String poDate = filteredRowSet.getString("PO_DATE");
				int unitStock = filteredRowSet.getInt("UNIT_STOCK");
				int freeQty = filteredRowSet.getInt("FREE_QTY");
				double orderRate = filteredRowSet.getDouble("ORDER_RATE");
				double pdisc = filteredRowSet.getDouble("PDISC");
				double pdiscAmt = filteredRowSet.getDouble("PDISC_AMT");
				double tax = filteredRowSet.getDouble("TAX");
				double taxAmt = filteredRowSet.getDouble("TAX_AMT");
				double amount = filteredRowSet.getDouble("AMOUNT");
				String mrcNo = filteredRowSet.getString("MRC_NO");
				int itemItemPerUnit = filteredRowSet.getInt("ITEM_ITEM_PER_UNIT");
				String cpTranType = filteredRowSet.getString("CP_TRAN_TYPE");
				double orderQty = filteredRowSet.getDouble("ORDER_QTY");
				String cpItemNarration = filteredRowSet.getString("CP_ITEM_NARRATION");
				double mrp = filteredRowSet.getDouble("MRP");
				double sellp = filteredRowSet.getDouble("SELLP");
				double netOrderRate = filteredRowSet.getDouble("NET_ORDER_RATE");
				double margin = filteredRowSet.getDouble("MARGIN");
				double cashDiscAmt = filteredRowSet.getDouble("CASH_DISC_AMT");
				double cpFreightChrg = filteredRowSet.getDouble("CP_FREIGHT_CHRG");
				double saleTaxPer = filteredRowSet.getDouble("SALE_TAX_PER");
				String expDate = filteredRowSet.getString("EXP_DATE");
				String batchNo = filteredRowSet.getString("BATCH_NO");
				String combinationId = filteredRowSet.getString("COMBINATION_ID");
				double profit = filteredRowSet.getDouble("PROFIT");
				int formulaId = filteredRowSet.getInt("FORMULA_ID");
				int poRecdQty = filteredRowSet.getInt("PO_RECD_QTY");
				double surChargePer = filteredRowSet.getDouble("SUR_CHARGE_PER");
				double surChargeValue = filteredRowSet.getDouble("SUR_CHARGE_VALUE");
				double addiTaxPer = filteredRowSet.getDouble("ADDI_TAX_PER");
				double addiTaxAmt = filteredRowSet.getDouble("ADDI_TAX_AMT");
				double cessPer = filteredRowSet.getDouble("CESS_PER");
				double cessAmt = filteredRowSet.getDouble("CESS_AMT");
				double edCessPer = filteredRowSet.getDouble("ED_CESS_PER");
				double edCessAmt = filteredRowSet.getDouble("ED_CESS_AMT");
				double addiEdCessPer = filteredRowSet.getDouble("ADDI_ED_CESS_PER");
				double addiEdCessAmt = filteredRowSet.getDouble("ADDI_ED_CESS_AMT");
				double exciseDutyPer = filteredRowSet.getDouble("EXCISEDUTY_PER");
				double exciseDutyAmt = filteredRowSet.getDouble("EXCISEDUTY_AMT");
				double extraCessAmt = filteredRowSet.getDouble("EXTRA_CESS_AMT");
				double packAmt = filteredRowSet.getDouble("PACK_AMT");
				int uomQty = filteredRowSet.getInt("UOM_QTY");
				String uomType = filteredRowSet.getString("UOM_TYPE");
				double convFactor = filteredRowSet.getDouble("CONV_FACTOR");
				int poCpSlno = filteredRowSet.getInt("PO_CP_SLNO");
				double orderUomRate = filteredRowSet.getDouble("ORDER_UOM_RATE");
				int schemeOfferId = filteredRowSet.getInt("SCHEME_OFFERID");
				double ssdPercent = filteredRowSet.getDouble("SSDPERCENT");
				double ssdAmt = filteredRowSet.getDouble("SSDAMT");
				double mdfDiscPer = filteredRowSet.getDouble("MDFDISCPER");
				double mdfDiscAmt = filteredRowSet.getDouble("MDFDISCAMT");
				String delvryRebateLtr = filteredRowSet.getString("DELVRYREBATELTR");
				double delvryRebateAmt = filteredRowSet.getDouble("DELVRYREBATEAMT");
				double flatDiscPerQty = filteredRowSet.getDouble("FLATDISCPERQTY");
				double flatDiscAmt = filteredRowSet.getDouble("FLATDISCAMT");
				double pdis = filteredRowSet.getDouble("PDIS");
				double pdisAmt = filteredRowSet.getDouble("PDISAMT");
				double gschDis = filteredRowSet.getDouble("GSCHDIS");
				double gschDisAmt = filteredRowSet.getDouble("GSCHDISAMT");
				int totalCpQty = filteredRowSet.getInt("TOTAL_CP_QTY");
				int totalPufQty = filteredRowSet.getInt("TOTAL_PUF_QTY");
				int dcId = filteredRowSet.getInt("DC_ID");
				String cpGstCode = filteredRowSet.getString("CP_GST_CODE");
				double cpSgstPerc = filteredRowSet.getDouble("CP_SGST_PERC");
				double cpCgstPerc = filteredRowSet.getDouble("CP_CGST_PERC");
				double cpIgstPerc = filteredRowSet.getDouble("CP_IGST_PERC");
				double cpCessPerc = filteredRowSet.getDouble("CP_CESS_PERC");
				double cpSgstAmt = filteredRowSet.getDouble("CP_SGST_AMT");
				double cpCgstAmt = filteredRowSet.getDouble("CP_CGST_AMT");
				double cpIgstAmt = filteredRowSet.getDouble("CP_IGST_AMT");
				double cpCessAmt = filteredRowSet.getDouble("CP_CESS_AMT");
				String cpGstBasedOn = filteredRowSet.getString("CP_GST_BASEDON");

				// Print all fetched values
				System.out.println("CP_ID: " + cpId + ", PO_NO: " + poNo + ", CP_DATE: " + cpDate + ", HQ_DIST_CODE: "
						+ hqDistCode + ", HQ_ITEM_CODE: " + hqItemCode + ", STATUS: " + status + ", PO_DATE: " + poDate
						+ ", UNIT_STOCK: " + unitStock + ", FREE_QTY: " + freeQty + ", ORDER_RATE: " + orderRate
						+ ", PDISC: " + pdisc + ", PDISC_AMT: " + pdiscAmt + ", TAX: " + tax + ", TAX_AMT: " + taxAmt
						+ ", AMOUNT: " + amount + ", MRC_NO: " + mrcNo + ", ITEM_ITEM_PER_UNIT: " + itemItemPerUnit
						+ ", CP_TRAN_TYPE: " + cpTranType + ", ORDER_QTY: " + orderQty + ", CP_ITEM_NARRATION: "
						+ cpItemNarration + ", MRP: " + mrp + ", SELLP: " + sellp + ", NET_ORDER_RATE: " + netOrderRate
						+ ", MARGIN: " + margin + ", CASH_DISC_AMT: " + cashDiscAmt + ", CP_FREIGHT_CHRG: "
						+ cpFreightChrg + ", SALE_TAX_PER: " + saleTaxPer + ", EXP_DATE: " + expDate + ", BATCH_NO: "
						+ batchNo + ", COMBINATION_ID: " + combinationId + ", PROFIT: " + profit + ", FORMULA_ID: "
						+ formulaId + ", PO_RECD_QTY: " + poRecdQty + ", SUR_CHARGE_PER: " + surChargePer
						+ ", SUR_CHARGE_VALUE: " + surChargeValue + ", ADDI_TAX_PER: " + addiTaxPer + ", ADDI_TAX_AMT: "
						+ addiTaxAmt + ", CESS_PER: " + cessPer + ", CESS_AMT: " + cessAmt + ", ED_CESS_PER: "
						+ edCessPer + ", ED_CESS_AMT: " + edCessAmt + ", ADDI_ED_CESS_PER: " + addiEdCessPer
						+ ", ADDI_ED_CESS_AMT: " + addiEdCessAmt + ", EXCISEDUTY_PER: " + exciseDutyPer
						+ ", EXCISEDUTY_AMT: " + exciseDutyAmt + ", EXTRA_CESS_AMT: " + extraCessAmt + ", PACK_AMT: "
						+ packAmt + ", UOM_QTY: " + uomQty + ", UOM_TYPE: " + uomType + ", CONV_FACTOR: " + convFactor
						+ ", PO_CP_SLNO: " + poCpSlno + ", ORDER_UOM_RATE: " + orderUomRate + ", SCHEME_OFFERID: "
						+ schemeOfferId + ", SSDPERCENT: " + ssdPercent + ", SSDAMT: " + ssdAmt + ", MDFDISCPER: "
						+ mdfDiscPer + ", MDFDISCAMT: " + mdfDiscAmt + ", DELVRYREBATELTR: " + delvryRebateLtr
						+ ", DELVRYREBATEAMT: " + delvryRebateAmt + ", FLATDISCPERQTY: " + flatDiscPerQty
						+ ", FLATDISCAMT: " + flatDiscAmt + ", PDIS: " + pdis + ", PDISAMT: " + pdisAmt + ", GSCHDIS: "
						+ gschDis + ", GSCHDISAMT: " + gschDisAmt + ", TOTAL_CP_QTY: " + totalCpQty
						+ ", TOTAL_PUF_QTY: " + totalPufQty + ", DC_ID: " + dcId + ", CP_GST_CODE: " + cpGstCode
						+ ", CP_SGST_PERC: " + cpSgstPerc + ", CP_CGST_PERC: " + cpCgstPerc + ", CP_IGST_PERC: "
						+ cpIgstPerc + ", CP_CESS_PERC: " + cpCessPerc + ", CP_SGST_AMT: " + cpSgstAmt
						+ ", CP_CGST_AMT: " + cpCgstAmt + ", CP_IGST_AMT: " + cpIgstAmt + ", CP_CESS_AMT: " + cpCessAmt
						+ ", CP_GST_BASEDON: " + cpGstBasedOn);
			}

		} catch (SQLException e) {
			e.printStackTrace();
		}
	}

	@Test
	public void filterRecordsinJDBC() {
		FilteredRowSet filteredRowSet = null;
		try {
			// Create a FilteredRowSet instance
			filteredRowSet = RowSetProvider.newFactory().createFilteredRowSet();

			// Set the database connection details
			filteredRowSet.setUrl(connectionUrl);
			filteredRowSet.setUsername(user);
			filteredRowSet.setPassword(password);

			// Set a SQL command with a WHERE clause to filter records
			filteredRowSet.setCommand("SELECT * FROM hq_cp_hdr WHERE po_no > 30");

			// Execute the query
			filteredRowSet.execute();

			// Iterate through the FilteredRowSet
			while (filteredRowSet.next()) {
				int cpId = filteredRowSet.getInt("CP_ID");
				String poNo = filteredRowSet.getString("PO_NO");
				String cpDate = filteredRowSet.getString("CP_DATE");
				String hqDistCode = filteredRowSet.getString("HQ_DIST_CODE");
				String hqItemCode = filteredRowSet.getString("HQ_ITEM_CODE");
				String status = filteredRowSet.getString("STATUS");
				String poDate = filteredRowSet.getString("PO_DATE");
				int unitStock = filteredRowSet.getInt("UNIT_STOCK");
				int freeQty = filteredRowSet.getInt("FREE_QTY");
				double orderRate = filteredRowSet.getDouble("ORDER_RATE");
				double pdisc = filteredRowSet.getDouble("PDISC");
				double pdiscAmt = filteredRowSet.getDouble("PDISC_AMT");
				double tax = filteredRowSet.getDouble("TAX");
				double taxAmt = filteredRowSet.getDouble("TAX_AMT");
				double amount = filteredRowSet.getDouble("AMOUNT");
				String mrcNo = filteredRowSet.getString("MRC_NO");
				int itemItemPerUnit = filteredRowSet.getInt("ITEM_ITEM_PER_UNIT");
				String cpTranType = filteredRowSet.getString("CP_TRAN_TYPE");
				double orderQty = filteredRowSet.getDouble("ORDER_QTY");
				String cpItemNarration = filteredRowSet.getString("CP_ITEM_NARRATION");
				double mrp = filteredRowSet.getDouble("MRP");
				double sellp = filteredRowSet.getDouble("SELLP");
				double netOrderRate = filteredRowSet.getDouble("NET_ORDER_RATE");
				double margin = filteredRowSet.getDouble("MARGIN");
				double cashDiscAmt = filteredRowSet.getDouble("CASH_DISC_AMT");
				double cpFreightChrg = filteredRowSet.getDouble("CP_FREIGHT_CHRG");
				double saleTaxPer = filteredRowSet.getDouble("SALE_TAX_PER");
				String expDate = filteredRowSet.getString("EXP_DATE");
				String batchNo = filteredRowSet.getString("BATCH_NO");
				String combinationId = filteredRowSet.getString("COMBINATION_ID");
				double profit = filteredRowSet.getDouble("PROFIT");
				int formulaId = filteredRowSet.getInt("FORMULA_ID");
				int poRecdQty = filteredRowSet.getInt("PO_RECD_QTY");
				double surChargePer = filteredRowSet.getDouble("SUR_CHARGE_PER");
				double surChargeValue = filteredRowSet.getDouble("SUR_CHARGE_VALUE");
				double addiTaxPer = filteredRowSet.getDouble("ADDI_TAX_PER");
				double addiTaxAmt = filteredRowSet.getDouble("ADDI_TAX_AMT");
				double cessPer = filteredRowSet.getDouble("CESS_PER");
				double cessAmt = filteredRowSet.getDouble("CESS_AMT");
				double edCessPer = filteredRowSet.getDouble("ED_CESS_PER");
				double edCessAmt = filteredRowSet.getDouble("ED_CESS_AMT");
				double addiEdCessPer = filteredRowSet.getDouble("ADDI_ED_CESS_PER");
				double addiEdCessAmt = filteredRowSet.getDouble("ADDI_ED_CESS_AMT");
				double exciseDutyPer = filteredRowSet.getDouble("EXCISEDUTY_PER");
				double exciseDutyAmt = filteredRowSet.getDouble("EXCISEDUTY_AMT");
				double extraCessAmt = filteredRowSet.getDouble("EXTRA_CESS_AMT");
				double packAmt = filteredRowSet.getDouble("PACK_AMT");
				int uomQty = filteredRowSet.getInt("UOM_QTY");
				String uomType = filteredRowSet.getString("UOM_TYPE");
				double convFactor = filteredRowSet.getDouble("CONV_FACTOR");
				int poCpSlno = filteredRowSet.getInt("PO_CP_SLNO");
				double orderUomRate = filteredRowSet.getDouble("ORDER_UOM_RATE");
				int schemeOfferId = filteredRowSet.getInt("SCHEME_OFFERID");
				double ssdPercent = filteredRowSet.getDouble("SSDPERCENT");
				double ssdAmt = filteredRowSet.getDouble("SSDAMT");
				double mdfDiscPer = filteredRowSet.getDouble("MDFDISCPER");
				double mdfDiscAmt = filteredRowSet.getDouble("MDFDISCAMT");
				String delvryRebateLtr = filteredRowSet.getString("DELVRYREBATELTR");
				double delvryRebateAmt = filteredRowSet.getDouble("DELVRYREBATEAMT");
				double flatDiscPerQty = filteredRowSet.getDouble("FLATDISCPERQTY");
				double flatDiscAmt = filteredRowSet.getDouble("FLATDISCAMT");
				double pdis = filteredRowSet.getDouble("PDIS");
				double pdisAmt = filteredRowSet.getDouble("PDISAMT");
				double gschDis = filteredRowSet.getDouble("GSCHDIS");
				double gschDisAmt = filteredRowSet.getDouble("GSCHDISAMT");
				int totalCpQty = filteredRowSet.getInt("TOTAL_CP_QTY");
				int totalPufQty = filteredRowSet.getInt("TOTAL_PUF_QTY");
				int dcId = filteredRowSet.getInt("DC_ID");
				String cpGstCode = filteredRowSet.getString("CP_GST_CODE");
				double cpSgstPerc = filteredRowSet.getDouble("CP_SGST_PERC");
				double cpCgstPerc = filteredRowSet.getDouble("CP_CGST_PERC");
				double cpIgstPerc = filteredRowSet.getDouble("CP_IGST_PERC");
				double cpCessPerc = filteredRowSet.getDouble("CP_CESS_PERC");
				double cpSgstAmt = filteredRowSet.getDouble("CP_SGST_AMT");
				double cpCgstAmt = filteredRowSet.getDouble("CP_CGST_AMT");
				double cpIgstAmt = filteredRowSet.getDouble("CP_IGST_AMT");
				double cpCessAmt = filteredRowSet.getDouble("CP_CESS_AMT");
				String cpGstBasedOn = filteredRowSet.getString("CP_GST_BASEDON");

				// Print all fetched values
				System.out.println("CP_ID: " + cpId + ", PO_NO: " + poNo + ", CP_DATE: " + cpDate + ", HQ_DIST_CODE: "
						+ hqDistCode + ", HQ_ITEM_CODE: " + hqItemCode + ", STATUS: " + status + ", PO_DATE: " + poDate
						+ ", UNIT_STOCK: " + unitStock + ", FREE_QTY: " + freeQty + ", ORDER_RATE: " + orderRate
						+ ", PDISC: " + pdisc + ", PDISC_AMT: " + pdiscAmt + ", TAX: " + tax + ", TAX_AMT: " + taxAmt
						+ ", AMOUNT: " + amount + ", MRC_NO: " + mrcNo + ", ITEM_ITEM_PER_UNIT: " + itemItemPerUnit
						+ ", CP_TRAN_TYPE: " + cpTranType + ", ORDER_QTY: " + orderQty + ", CP_ITEM_NARRATION: "
						+ cpItemNarration + ", MRP: " + mrp + ", SELLP: " + sellp + ", NET_ORDER_RATE: " + netOrderRate
						+ ", MARGIN: " + margin + ", CASH_DISC_AMT: " + cashDiscAmt + ", CP_FREIGHT_CHRG: "
						+ cpFreightChrg + ", SALE_TAX_PER: " + saleTaxPer + ", EXP_DATE: " + expDate + ", BATCH_NO: "
						+ batchNo + ", COMBINATION_ID: " + combinationId + ", PROFIT: " + profit + ", FORMULA_ID: "
						+ formulaId + ", PO_RECD_QTY: " + poRecdQty + ", SUR_CHARGE_PER: " + surChargePer
						+ ", SUR_CHARGE_VALUE: " + surChargeValue + ", ADDI_TAX_PER: " + addiTaxPer + ", ADDI_TAX_AMT: "
						+ addiTaxAmt + ", CESS_PER: " + cessPer + ", CESS_AMT: " + cessAmt + ", ED_CESS_PER: "
						+ edCessPer + ", ED_CESS_AMT: " + edCessAmt + ", ADDI_ED_CESS_PER: " + addiEdCessPer
						+ ", ADDI_ED_CESS_AMT: " + addiEdCessAmt + ", EXCISEDUTY_PER: " + exciseDutyPer
						+ ", EXCISEDUTY_AMT: " + exciseDutyAmt + ", EXTRA_CESS_AMT: " + extraCessAmt + ", PACK_AMT: "
						+ packAmt + ", UOM_QTY: " + uomQty + ", UOM_TYPE: " + uomType + ", CONV_FACTOR: " + convFactor
						+ ", PO_CP_SLNO: " + poCpSlno + ", ORDER_UOM_RATE: " + orderUomRate + ", SCHEME_OFFERID: "
						+ schemeOfferId + ", SSDPERCENT: " + ssdPercent + ", SSDAMT: " + ssdAmt + ", MDFDISCPER: "
						+ mdfDiscPer + ", MDFDISCAMT: " + mdfDiscAmt + ", DELVRYREBATELTR: " + delvryRebateLtr
						+ ", DELVRYREBATEAMT: " + delvryRebateAmt + ", FLATDISCPERQTY: " + flatDiscPerQty
						+ ", FLATDISCAMT: " + flatDiscAmt + ", PDIS: " + pdis + ", PDISAMT: " + pdisAmt + ", GSCHDIS: "
						+ gschDis + ", GSCHDISAMT: " + gschDisAmt + ", TOTAL_CP_QTY: " + totalCpQty
						+ ", TOTAL_PUF_QTY: " + totalPufQty + ", DC_ID: " + dcId + ", CP_GST_CODE: " + cpGstCode
						+ ", CP_SGST_PERC: " + cpSgstPerc + ", CP_CGST_PERC: " + cpCgstPerc + ", CP_IGST_PERC: "
						+ cpIgstPerc + ", CP_CESS_PERC: " + cpCessPerc + ", CP_SGST_AMT: " + cpSgstAmt
						+ ", CP_CGST_AMT: " + cpCgstAmt + ", CP_IGST_AMT: " + cpIgstAmt + ", CP_CESS_AMT: " + cpCessAmt
						+ ", CP_GST_BASEDON: " + cpGstBasedOn);
			}

		} catch (SQLException e) {
			e.printStackTrace();
		} finally {
			// Ensure the FilteredRowSet is closed to avoid resource leaks
			if (filteredRowSet != null) {
				try {
					filteredRowSet.close();
				} catch (SQLException e) {
					e.printStackTrace();
				}
			}
		}

	}

	@Test
	public void fetchFilteredData() {

		Connection con = null;
		Statement stmt = null;
		FilteredRowSet filteredRowSet = null;

		try {
			// Load JDBC driver

			// Establish connection
			con = DriverManager.getConnection(connectionUrl, user, password);
			stmt = con.createStatement();

			// Create and populate the FilteredRowSet
			filteredRowSet = RowSetProvider.newFactory().createFilteredRowSet();
			String query = "SELECT RETAIL_OUTLET_ID, MRH_NO, DC_ID, MRH_DATE, MRH_PROFILE, HQ_STATUS, MRH_INDENT, "
					+ "MRH_CSLDAYS, MRH_QTYDAYS, TRAN_YEAR, DELIVERY_DATE, EXPIRY_DATE, EXPIRY_STATUS, "
					+ "HQ_SUB_STATUS, HQ_REASON_CODE, HQ_INDENT_TIME, MRH_INDENT_TYPE, MRH_INDENT_RAISE_TYPE, "
					+ "DESTINATION_OUTLET_ID, CRT_BY, TS " + "FROM HQ_INDENT_HDR";
			ResultSet rs = stmt.executeQuery(query);
			filteredRowSet.populate(rs);

			// Apply custom filter to filter rows where PO_NO > 30
			filteredRowSet.setFilter(new IndentNoFilter(500));

			// Process and fetch the filtered data
			while (filteredRowSet.next()) {
				int retailOutletId = filteredRowSet.getInt("RETAIL_OUTLET_ID");
				int mrhNo = filteredRowSet.getInt("MRH_NO");
				int dcId = filteredRowSet.getInt("DC_ID");
				String mrhDate = filteredRowSet.getString("MRH_DATE");
				String mrhProfile = filteredRowSet.getString("MRH_PROFILE");
				String hqStatus = filteredRowSet.getString("HQ_STATUS");
				String mrhIndent = filteredRowSet.getString("MRH_INDENT");
				int mrhCslDays = filteredRowSet.getInt("MRH_CSLDAYS");
				int mrhQtyDays = filteredRowSet.getInt("MRH_QTYDAYS");
				int tranYear = filteredRowSet.getInt("TRAN_YEAR");
				String deliveryDate = filteredRowSet.getString("DELIVERY_DATE");
				String expiryDate = filteredRowSet.getString("EXPIRY_DATE");
				String expiryStatus = filteredRowSet.getString("EXPIRY_STATUS");
				String hqSubStatus = filteredRowSet.getString("HQ_SUB_STATUS");
				String hqReasonCode = filteredRowSet.getString("HQ_REASON_CODE");
				String hqIndentTime = filteredRowSet.getString("HQ_INDENT_TIME");
				String mrhIndentType = filteredRowSet.getString("MRH_INDENT_TYPE");
				String mrhIndentRaiseType = filteredRowSet.getString("MRH_INDENT_RAISE_TYPE");
				int destinationOutletId = filteredRowSet.getInt("DESTINATION_OUTLET_ID");
				String crtBy = filteredRowSet.getString("CRT_BY");
				String ts = filteredRowSet.getString("TS");

				// Print all fetched values
				System.out.println("RETAIL_OUTLET_ID: " + retailOutletId + ", MRH_NO: " + mrhNo + ", DC_ID: " + dcId
						+ ", MRH_DATE: " + mrhDate + ", MRH_PROFILE: " + mrhProfile + ", HQ_STATUS: " + hqStatus
						+ ", MRH_INDENT: " + mrhIndent + ", MRH_CSLDAYS: " + mrhCslDays + ", MRH_QTYDAYS: " + mrhQtyDays
						+ ", TRAN_YEAR: " + tranYear + ", DELIVERY_DATE: " + deliveryDate + ", EXPIRY_DATE: "
						+ expiryDate + ", EXPIRY_STATUS: " + expiryStatus + ", HQ_SUB_STATUS: " + hqSubStatus
						+ ", HQ_REASON_CODE: " + hqReasonCode + ", HQ_INDENT_TIME: " + hqIndentTime
						+ ", MRH_INDENT_TYPE: " + mrhIndentType + ", MRH_INDENT_RAISE_TYPE: " + mrhIndentRaiseType
						+ ", DESTINATION_OUTLET_ID: " + destinationOutletId + ", CRT_BY: " + crtBy + ", TS: " + ts);
			}

		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			// Clean up resources
			try {
				if (filteredRowSet != null)
					filteredRowSet.close();
				if (stmt != null)
					stmt.close();
				if (con != null)
					con.close();
			} catch (SQLException se) {
				se.printStackTrace();
			}
		}
	}

	// Custom filter class to filter rows where PO_NO > specified value
	class IndentNoFilter implements Predicate {
		private int mrhindentnoThreshold;

		public IndentNoFilter(int indentnoThreshold) {
			this.mrhindentnoThreshold = indentnoThreshold;
		}

		@Override
		public boolean evaluate(RowSet rs) {

			try {
				int indentNo = rs.getInt("MRH_NO");
				return indentNo > mrhindentnoThreshold;
			} catch (SQLException e) {
				e.printStackTrace();
				return false;
			}
		}

		@Override
		public boolean evaluate(Object value, int column) {
			return false; // Not used in this case
		}

		@Override
		public boolean evaluate(Object value, String columnName) {
			return false; // Not used in this case
		}
	}

	@Test
	public void aggregateFunctions() {

		String sql = "SELECT SUM(AMOUNT) AS totalpoamt, AVG(TAX_AMT) AS average_taxamt FROM hq_po_hdr";

		try (Connection con = DriverManager.getConnection(connectionUrl, user, password);
				PreparedStatement pstmt = con.prepareStatement(sql);
				ResultSet rs = pstmt.executeQuery()) {

			if (rs.next()) {
				double totalSalary = rs.getDouble("totalpoamt");
				double averageSalary = rs.getDouble("average_taxamt");

				System.out.println("Total Salary: " + totalSalary);
				System.out.println("Average Salary: " + averageSalary);
			}

		} catch (SQLException e) {
			e.printStackTrace();
		}
	}

	@Test
	public void nonNullValueCheck() {
		String sql = "SELECT * FROM ( " + "SELECT * FROM hq_cp_hdr WHERE PO_NO IS NULL ORDER BY CP_ID DESC "
				+ ") WHERE ROWNUM <= 2";

		try (Connection con = DriverManager.getConnection(connectionUrl, user, password);
				PreparedStatement pstmt = con.prepareStatement(sql);
				ResultSet rs = pstmt.executeQuery()) {

			if (rs.next()) {
				System.out.println("At least one or two null values exist in the 'PO_NO' column.");
			} else {
				System.out.println("No null values are present in the 'PO_NO' column.");
			}

		} catch (SQLException e) {
			e.printStackTrace();
		}
	}

	@Test
	public void nullCountCheck() {

		String sql = "SELECT COUNT(*) AS null_count FROM hq_cp_hdr WHERE PO_NO IS NULL";

		try (Connection con = DriverManager.getConnection(connectionUrl, user, password);
				PreparedStatement pstmt = con.prepareStatement(sql);
				ResultSet rs = pstmt.executeQuery()) {

			if (rs.next()) {
				int nullCount = rs.getInt("null_count");
				System.out.println("Number of NULL values in 'PO_NO' column: " + nullCount);
			}

		} catch (SQLException e) {
			e.printStackTrace();
		}

	}

	@Test
	public void nonnullCountCheck() {

		String sql = "SELECT COUNT(*) AS non_null_count FROM hq_cp_hdr WHERE PO_NO IS NOT NULL";

		try (Connection con = DriverManager.getConnection(connectionUrl, user, password);
				PreparedStatement pstmt = con.prepareStatement(sql);
				ResultSet rs = pstmt.executeQuery()) {

			if (rs.next()) {
				int nonnullCount = rs.getInt("non_null_count");
				System.out.println("Number of NULL values in 'PO_NO' column: " + nonnullCount);
			} else {
				System.out.println("All values in the 'PO_NO' column are null.");
			}

		} catch (SQLException e) {
			e.printStackTrace();
		}
	}

	@Test
	public void subQueriesHandling() {

		String sql = "SELECT * FROM hq_cp_hdr WHERE PO_NO IN (SELECT PO_NO FROM hq_po_hdr WHERE SUPPLIER_ID = ?)";

		try (Connection con = DriverManager.getConnection(connectionUrl, user, password);
				PreparedStatement pstmt = con.prepareStatement(sql)) {

			// Set the parameter for the subquery
			pstmt.setString(1, "1N60000052");

			try (ResultSet resultSet = pstmt.executeQuery()) {
				while (resultSet.next()) {
					String cpId = resultSet.getString(1); // CP_ID
					String poNo = resultSet.getString(2); // PO_NO
					String cpDate = resultSet.getString(3); // CP_DATE
					String hqDistCode = resultSet.getString(4); // HQ_DIST_CODE
					String hqItemCode = resultSet.getString(5); // HQ_ITEM_CODE
					String status = resultSet.getString(6); // STATUS
					String poDate = resultSet.getString(7); // PO_DATE
					int unitStock = resultSet.getInt(8); // UNIT_STOCK
					int freeQty = resultSet.getInt(9); // FREE_QTY
					double orderRate = resultSet.getDouble(10); // ORDER_RATE
					double pdisc = resultSet.getDouble(11); // PDISC
					double pdiscAmt = resultSet.getDouble(12); // PDISC_AMT
					double tax = resultSet.getDouble(13); // TAX
					double taxAmt = resultSet.getDouble(14); // TAX_AMT
					double amount = resultSet.getDouble(15); // AMOUNT
					String mrcNo = resultSet.getString(16); // MRC_NO
					int itemItemPerUnit = resultSet.getInt(17); // ITEM_ITEM_PER_UNIT
					String cpTranType = resultSet.getString(18); // CP_TRAN_TYPE
					int orderQty = resultSet.getInt(19); // ORDER_QTY
					String cpItemNarration = resultSet.getString(20); // CP_ITEM_NARRATION
					double mrp = resultSet.getDouble(21); // MRP
					double sellp = resultSet.getDouble(22); // SELLP
					double netOrderRate = resultSet.getDouble(23); // NET_ORDER_RATE
					double margin = resultSet.getDouble(24); // MARGIN
					double cashDiscAmt = resultSet.getDouble(25); // CASH_DISC_AMT
					double cpFreightChrg = resultSet.getDouble(26); // CP_FREIGHT_CHRG
					double saleTaxPer = resultSet.getDouble(27); // SALE_TAX_PER
					String expDate = resultSet.getString(28); // EXP_DATE
					String batchNo = resultSet.getString(29); // BATCH_NO
					String combinationId = resultSet.getString(30); // COMBINATION_ID
					double profit = resultSet.getDouble(31); // PROFIT
					String formulaId = resultSet.getString(32); // FORMULA_ID
					int poRecdQty = resultSet.getInt(33); // PO_RECD_QTY
					double surChargePer = resultSet.getDouble(34); // SUR_CHARGE_PER
					double surChargeValue = resultSet.getDouble(35); // SUR_CHARGE_VALUE
					double addiTaxPer = resultSet.getDouble(36); // ADDI_TAX_PER
					double addiTaxAmt = resultSet.getDouble(37); // ADDI_TAX_AMT
					double cessPer = resultSet.getDouble(38); // CESS_PER
					double cessAmt = resultSet.getDouble(39); // CESS_AMT
					double edCessPer = resultSet.getDouble(40); // ED_CESS_PER
					double edCessAmt = resultSet.getDouble(41); // ED_CESS_AMT
					double addiEdCessPer = resultSet.getDouble(42); // ADDI_ED_CESS_PER
					double addiEdCessAmt = resultSet.getDouble(43); // ADDI_ED_CESS_AMT
					double exciseDutyPer = resultSet.getDouble(44); // EXCISEDUTY_PER
					double exciseDutyAmt = resultSet.getDouble(45); // EXCISEDUTY_AMT
					double extraCessAmt = resultSet.getDouble(46); // EXTRA_CESS_AMT
					double packAmt = resultSet.getDouble(47); // PACK_AMT
					int uomQty = resultSet.getInt(48); // UOM_QTY
					String uomType = resultSet.getString(49); // UOM_TYPE
					double convFactor = resultSet.getDouble(50); // CONV_FACTOR
					String poCpSlno = resultSet.getString(51); // PO_CP_SLNO
					double orderUomRate = resultSet.getDouble(52); // ORDER_UOM_RATE
					String schemeOfferId = resultSet.getString(53); // SCHEME_OFFERID
					double ssdPercent = resultSet.getDouble(54); // SSDPERCENT
					double ssdAmt = resultSet.getDouble(55); // SSDAMT
					double mdfDiscPer = resultSet.getDouble(56); // MDFDISCPER
					double mdfDiscAmt = resultSet.getDouble(57); // MDFDISCAMT
					String delvryRebateLtr = resultSet.getString(58); // DELVRYREBATELTR
					double delvryRebateAmt = resultSet.getDouble(59); // DELVRYREBATEAMT
					double flatDiscPerQty = resultSet.getDouble(60); // FLATDISCPERQTY
					double flatDiscAmt = resultSet.getDouble(61); // FLATDISCAMT
					double pdis = resultSet.getDouble(62); // PDIS
					double pdisAmt = resultSet.getDouble(63); // PDISAMT
					double gschDisc = resultSet.getDouble(64); // GSCHDIS
					double gschDiscAmt = resultSet.getDouble(65); // GSCHDISAMT
					int totalCpQty = resultSet.getInt(66); // TOTAL_CP_QTY
					int totalPufQty = resultSet.getInt(67); // TOTAL_PUF_QTY
					String dcId = resultSet.getString(68); // DC_ID
					String cpGstCode = resultSet.getString(69); // CP_GST_CODE
					double cpSgstPerc = resultSet.getDouble(70); // CP_SGST_PERC
					double cpCgstPerc = resultSet.getDouble(71); // CP_CGST_PERC
					double cpIgstPerc = resultSet.getDouble(72); // CP_IGST_PERC
					double cpCessPerc = resultSet.getDouble(73); // CP_CESS_PERC
					double cpSgstAmt = resultSet.getDouble(74); // CP_SGST_AMT
					double cpCgstAmt = resultSet.getDouble(75); // CP_CGST_AMT
					double cpIgstAmt = resultSet.getDouble(76); // CP_IGST_AMT
					double cpCessAmt = resultSet.getDouble(77); // CP_CESS_AMT
					String cpGstBasedOn = resultSet.getString(78); // CP_GST_BASEDON

					System.out.println("CP_ID: " + cpId + ", " + "PO_NO: " + poNo + ", " + "CP_DATE: " + cpDate + ", "
							+ "HQ_DIST_CODE: " + hqDistCode + ", " + "HQ_ITEM_CODE: " + hqItemCode + ", " + "STATUS: "
							+ status + ", " + "PO_DATE: " + poDate + ", " + "UNIT_STOCK: " + unitStock + ", "
							+ "FREE_QTY: " + freeQty + ", " + "ORDER_RATE: " + orderRate + ", " + "PDISC: " + pdisc
							+ ", " + "PDISC_AMT: " + pdiscAmt + ", " + "TAX: " + tax + ", " + "TAX_AMT: " + taxAmt
							+ ", " + "AMOUNT: " + amount + ", " + "MRC_NO: " + mrcNo + ", " + "ITEM_ITEM_PER_UNIT: "
							+ itemItemPerUnit + ", " + "CP_TRAN_TYPE: " + cpTranType + ", " + "ORDER_QTY: " + orderQty
							+ ", " + "CP_ITEM_NARRATION: " + cpItemNarration + ", " + "MRP: " + mrp + ", " + "SELLP: "
							+ sellp + ", " + "NET_ORDER_RATE: " + netOrderRate + ", " + "MARGIN: " + margin + ", "
							+ "CASH_DISC_AMT: " + cashDiscAmt + ", " + "CP_FREIGHT_CHRG: " + cpFreightChrg + ", "
							+ "SALE_TAX_PER: " + saleTaxPer + ", " + "EXP_DATE: " + expDate + ", " + "BATCH_NO: "
							+ batchNo + ", " + "COMBINATION_ID: " + combinationId + ", " + "PROFIT: " + profit + ", "
							+ "FORMULA_ID: " + formulaId + ", " + "PO_RECD_QTY: " + poRecdQty + ", "
							+ "SUR_CHARGE_PER: " + surChargePer + ", " + "SUR_CHARGE_VALUE: " + surChargeValue + ", "
							+ "ADDI_TAX_PER: " + addiTaxPer + ", " + "ADDI_TAX_AMT: " + addiTaxAmt + ", " + "CESS_PER: "
							+ cessPer + ", " + "CESS_AMT: " + cessAmt + ", " + "ED_CESS_PER: " + edCessPer + ", "
							+ "ED_CESS_AMT: " + edCessAmt + ", " + "ADDI_ED_CESS_PER: " + addiEdCessPer + ", "
							+ "ADDI_ED_CESS_AMT: " + addiEdCessAmt + ", " + "EXCISEDUTY_PER: " + exciseDutyPer + ", "
							+ "EXCISEDUTY_AMT: " + exciseDutyAmt + ", " + "EXTRA_CESS_AMT: " + extraCessAmt + ", "
							+ "PACK_AMT: " + packAmt + ", " + "UOM_QTY: " + uomQty + ", " + "UOM_TYPE: " + uomType
							+ ", " + "CONV_FACTOR: " + convFactor + ", " + "PO_CP_SLNO: " + poCpSlno + ", "
							+ "ORDER_UOM_RATE: " + orderUomRate + ", " + "SCHEME_OFFERID: " + schemeOfferId + ", "
							+ "SSDPERCENT: " + ssdPercent + ", " + "SSDAMT: " + ssdAmt + ", " + "MDFDISCPER: "
							+ mdfDiscPer + ", " + "MDFDISCAMT: " + mdfDiscAmt + ", " + "DELVRYREBATELTR: "
							+ delvryRebateLtr + ", " + "DELVRYREBATEAMT: " + delvryRebateAmt + ", " + "FLATDISCPERQTY: "
							+ flatDiscPerQty + ", " + "FLATDISCAMT: " + flatDiscAmt + ", " + "PDIS: " + pdis + ", "
							+ "PDISAMT: " + pdisAmt + ", " + "GSCHDIS: " + gschDisc + ", " + "GSCHDISAMT: "
							+ gschDiscAmt + ", " + "TOTAL_CP_QTY: " + totalCpQty + ", " + "TOTAL_PUF_QTY: "
							+ totalPufQty + ", " + "DC_ID: " + dcId + ", " + "CP_GST_CODE: " + cpGstCode + ", "
							+ "CP_SGST_PERC: " + cpSgstPerc + ", " + "CP_CGST_PERC: " + cpCgstPerc + ", "
							+ "CP_IGST_PERC: " + cpIgstPerc + ", " + "CP_CESS_PERC: " + cpCessPerc + ", "
							+ "CP_SGST_AMT: " + cpSgstAmt + ", " + "CP_CGST_AMT: " + cpCgstAmt + ", " + "CP_IGST_AMT: "
							+ cpIgstAmt + ", " + "CP_CESS_AMT: " + cpCessAmt + ", " + "CP_GST_BASEDON: "
							+ cpGstBasedOn);
				}
			}

		} catch (SQLException e) {
			e.printStackTrace();
		}
	}

	@Test
	public void groupByQueryHandling() {

		String sql = "SELECT PO_NO, SUM(AMOUNT) AS amount FROM hq_po_hdr GROUP BY PO_NO";

		try (Connection con = DriverManager.getConnection(connectionUrl, user, password);
				PreparedStatement pstmt = con.prepareStatement(sql)) {

			try (ResultSet rs = pstmt.executeQuery()) {
				while (rs.next()) {
					int pono = rs.getInt("PO_NO");
					double amount = rs.getDouble("amount");
					System.out.println("PO NO: " + pono + "Amount :" + amount);
				}
			}

		} catch (SQLException e) {
			e.printStackTrace();
		}
	}

	@Test
	public void havingClauseJDBC() {

		String sql = "SELECT PO_NO, SUM(AMOUNT) AS amount FROM hq_po_hdr GROUP BY PO_NO HAVING SUM(AMOUNT) > 5000 ";

		try (Connection con = DriverManager.getConnection(connectionUrl, user, password);
				PreparedStatement pstmt = con.prepareStatement(sql)) {

			try (ResultSet rs = pstmt.executeQuery()) {
				while (rs.next()) {
					int pono = rs.getInt("PO_NO");
					double amount = rs.getDouble("amount");
					System.out.println("PO NO: " + pono + "Amount :" + amount);
				}
			}

		} catch (SQLException e) {
			e.printStackTrace();
		}
	}

	@Test
	public void uniqueConstraintCheck() {
		String tableName = "HQ_PO_HDR"; // Replace with your table name
		String columnName = "SUPPLIER_ID"; // Replace with your column name

		try (Connection con = DriverManager.getConnection(connectionUrl, user, password)) {
			// Get the database metadata
			DatabaseMetaData dbMetaData = con.getMetaData();

			// Retrieve index information
			try (ResultSet rs = dbMetaData.getIndexInfo(null, null, tableName, true, true)) {
				boolean isUnique = false;

				while (rs.next()) {
					String column = rs.getString("COLUMN_NAME");
					boolean nonUnique = rs.getBoolean("NON_UNIQUE"); // false means unique

					if (columnName.equalsIgnoreCase(column) && !nonUnique) {
						isUnique = true;
						break;
					}
				}

				if (isUnique) {
					System.out.println(
							"The column '" + columnName + "' in table '" + tableName + "' has a unique constraint.");
				} else {
					System.out.println("The column '" + columnName + "' in table '" + tableName
							+ "' does not have a unique constraint.");
				}
			}
		} catch (SQLException e) {
			e.printStackTrace();
		}
	}

	@Test
	public void primaryConstraintCheck() {

		String tableName = "HQ_PO_HDR"; // Replace with your table name
		String columnName = "PO_NO"; // Replace with your column name

		try (Connection con = DriverManager.getConnection(connectionUrl, user, password)) {
			// Get the database metadata
			DatabaseMetaData dbMetaData = con.getMetaData();

			// Retrieve primary key information
			try (ResultSet rs = dbMetaData.getPrimaryKeys(null, "RAYMEDI_HQ", tableName)) {
				boolean isPrimaryKey = false;

				while (rs.next()) {
					String pkColumnName = rs.getString("COLUMN_NAME");

					if (columnName.equalsIgnoreCase(pkColumnName)) {
						isPrimaryKey = true;
						break;
					}
				}

				if (isPrimaryKey) {
					System.out
							.println("The column '" + columnName + "' in table '" + tableName + "' is a primary key.");
				} else {
					System.out.println(
							"The column '" + columnName + "' in table '" + tableName + "' is not a primary key.");
				}
			}
		} catch (SQLException e) {
			e.printStackTrace();
		}
	}

	@Test
	public void primaryConstraint() {

		String tableName = "HQ_CP_HDR";
		String column1 = "CP_ID"; // Replace with the first column name
		String column2 = "PO_NO";

		try (Connection con = DriverManager.getConnection(connectionUrl, user, password)) {
			// Get the database metadata
			DatabaseMetaData dbMetaData = con.getMetaData();

			// Retrieve primary key information
			try (ResultSet rs = dbMetaData.getPrimaryKeys(null, null, tableName)) {
				boolean column1IsPrimaryKey = false;
				boolean column2IsPrimaryKey = false;

				while (rs.next()) {
					String pkColumnName = rs.getString("COLUMN_NAME"); // cp_id

					if (column1.equalsIgnoreCase(pkColumnName)) {
						column1IsPrimaryKey = true;
					}
					if (column2.equalsIgnoreCase(pkColumnName)) {
						column2IsPrimaryKey = true;
					}
				}

				// Check if both columns are part of the primary key
				if (column1IsPrimaryKey && column2IsPrimaryKey) {
					System.out.println(
							"Both columns '" + column1 + "' and '" + column2 + "' are part of the primary key.");
				} else if (column1IsPrimaryKey) {
					System.out.println("Only column '" + column1 + "' is part of the primary key.");
				} else if (column2IsPrimaryKey) {
					System.out.println("Only column '" + column2 + "' is part of the primary key.");
				} else {
					System.out.println("Neither column '" + column1 + "' nor column '" + column2
							+ "' is part of the primary key.");
				}
			}
		} catch (SQLException e) {
			e.printStackTrace();
		}
	}

	@Test
	public void innerJoinExample() {

		Connection con = null;
		Statement stmt = null;
		ResultSet rs = null;

		try {
			// Establish the connection
			con = DriverManager.getConnection(connectionUrl, user, password);

			// Create the SQL query with INNER JOIN
			String sql = "SELECT  HQ_CP_HDR.CP_ID, HQ_CP_HDR.PO_NO,  HQ_CP_HDR.HQ_DIST_CODE,   HQ_CP_HDR.HQ_ITEM_CODE FROM HQ_CP_HDR INNER JOIN HQ_PO_HDR  ON HQ_CP_HDR.PO_NO = HQ_PO_HDR.PO_NO";

			// Create the statement object
			stmt = con.createStatement();

			// Execute the query
			rs = stmt.executeQuery(sql);

			// Process the result set
			while (rs.next()) {
				int cpId = rs.getInt("CP_ID");
				String poNo = rs.getString("PO_NO");
				String hqDistCode = rs.getString("HQ_DIST_CODE");
				String hqItemCode = rs.getString("HQ_ITEM_CODE");

				// Print the column values
				System.out.println("CP_ID: " + cpId);
				System.out.println("PO_NO: " + poNo);
				System.out.println("HQ_DIST_CODE: " + hqDistCode);
				System.out.println("HQ_ITEM_CODE: " + hqItemCode);
				System.out.println("----------------------------");
			}
		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			try {
				if (rs != null)
					rs.close();
				if (stmt != null)
					stmt.close();
				if (con != null)
					con.close();
			} catch (Exception e) {
				e.printStackTrace();
			}
		}
	}

	@Test
	public void columnLengthChecker() {

		String schema = "RAYMEDI_HQ"; // Replace with your schema name (can be null if not needed)
		String tableName = "HQ_ITEMMASTER"; // Replace with your table name
		String columnName = "ITEM_NAME"; // Replace with your column name

		// Step 1: Establish connection to the database
		try (Connection con = DriverManager.getConnection(connectionUrl, user, password)) {
			// Step 2: Get the database metadata
			DatabaseMetaData dbMetaData = con.getMetaData();

			// Step 3: Retrieve column information
			try (ResultSet rs = dbMetaData.getColumns(null, schema, tableName, columnName)) {
				if (rs.next()) {

					// Get the column type and column size
					String columnType = rs.getString("TYPE_NAME");
					int columnSize = rs.getInt("COLUMN_SIZE");

					System.out.println("Column Name: " + columnName);
					System.out.println("Column Type: " + columnType);
					System.out.println("Maximum Length: " + columnSize);

				} else {
					System.out.println("Column not found in the specified table.");
				}
			}
		} catch (SQLException e) {
			e.printStackTrace();
		}

	}

	@Test
	public void foreignKeyConstraint() {
		String pkTableName = "HQ_PO_HDR";
		String fkTableName = "HQ_CP_HDR";
		String primaryKeyColumn = "PO_NO";

		try (Connection con = DriverManager.getConnection(connectionUrl, user, password)) {
			// Step 1: Get the database metadata
			DatabaseMetaData dbMetaData = con.getMetaData();

			// Step 2: Retrieve primary key details from HQ_PO_HDR table
			boolean isPrimaryKeyMatch = false;
			try (ResultSet pkRs = dbMetaData.getPrimaryKeys(null, null, pkTableName)) {
				while (pkRs.next()) {
					String pkColumnName = pkRs.getString("COLUMN_NAME");
					if (pkColumnName.equalsIgnoreCase(primaryKeyColumn)) {
						isPrimaryKeyMatch = true;
						System.out.println("Primary key " + primaryKeyColumn + " found in " + pkTableName + ".");
						break;
					}
				}
			}

			if (!isPrimaryKeyMatch) {
				System.out.println("Primary key " + primaryKeyColumn + " not found in " + pkTableName + ".");
				return;
			}

			// Step 3: Retrieve foreign key details from HQ_CP_HDR table
			boolean isForeignKeyMatch = false;
			try (ResultSet fkRs = dbMetaData.getImportedKeys(null, null, fkTableName)) {
				while (fkRs.next()) {
					String pkTableFromFk = fkRs.getString("PKTABLE_NAME");
					String pkColumnFromFk = fkRs.getString("PKCOLUMN_NAME");
					String fkColumnName = fkRs.getString("FKCOLUMN_NAME");

					// Check if the foreign key references the correct primary key
					if (pkTableFromFk.equalsIgnoreCase(pkTableName) && pkColumnFromFk.equalsIgnoreCase(primaryKeyColumn)
							&& fkColumnName.equalsIgnoreCase(primaryKeyColumn)) {

						isForeignKeyMatch = true;
						System.out.println("Foreign key " + primaryKeyColumn + " in " + fkTableName
								+ " correctly references primary key in " + pkTableName + ".");
						break;
					}
				}
			}

			if (!isForeignKeyMatch) {
				System.out.println("Foreign key " + primaryKeyColumn + " in " + fkTableName
						+ " does not reference primary key in " + pkTableName + " correctly.");
			}

		} catch (SQLException e) {
			e.printStackTrace();
		}

	}

	@Test
	public void tableTruncation() {

		Connection connection = null;
		Statement statement = null;
		ResultSet resultSet = null;

		try {

			// Establish a connection
			connection = DriverManager.getConnection(connectionUrl, user, password);

			// Create a statement
			statement = connection.createStatement();

			// Step 1: Truncate the table
			String truncateSQL = "TRUNCATE TABLE HQ_ITEM_CLASSIFY_DTL";
			statement.executeUpdate(truncateSQL);
			System.out.println("Table HQ_ITEM_CLASSIFY_DTL has been truncated.");

			// Step 2: Fetch data from the table to verify truncation
			String querySQL = "SELECT * FROM HQ_ITEM_CLASSIFY_DTL";
			resultSet = statement.executeQuery(querySQL);

			// Step 3: Check if the table is empty
			if (!resultSet.next()) {
				System.out.println("The table HQ_ITEM_CLASSIFY_DTL is empty after truncation.");
			} else {
				System.out.println("Data still exists in the table.");
			}

		} catch (SQLException e) {
			e.printStackTrace();
		} finally {
			// Step 4: Close resources
			try {
				if (resultSet != null)
					resultSet.close();
				if (statement != null)
					statement.close();
				if (connection != null)
					connection.close();
			} catch (SQLException se) {
				se.printStackTrace();
			}
		}
	}

	@Test
	public void dateHandlingFunctions() {
		Connection conn = null;
		PreparedStatement pstmtSelectAID = null;
		PreparedStatement pstmtInsert = null;
		PreparedStatement pstmtUpdate = null;
		PreparedStatement pstmtSelect = null;
		ResultSet rs = null;

		int aId = 0;
		int listId = 0;

		try {
			// Establish the connection
			conn = DriverManager.getConnection(connectionUrl, user, password);

			// Step 1: Fetch A_ID from hq_item_att_mast
			String selectAIDSQL = "SELECT A_ID FROM hq_item_att_mast WHERE A_ID = ?";
			pstmtSelectAID = conn.prepareStatement(selectAIDSQL);
			pstmtSelectAID.setInt(1, 10); // Set the condition to fetch A_ID
			rs = pstmtSelectAID.executeQuery();

			if (rs.next()) {
				aId = rs.getInt("A_ID"); // Retrieve A_ID from the result set
				System.out.println("A_ID Value: " + aId);
			} else {
				System.out.println("A_ID not found in hq_item_att_mast");
				return; // Exit if no A_ID is found
			}

			// Close the previous PreparedStatement and ResultSet
			closeResources(rs, pstmtSelectAID);

			// Step 2: Insert the record into hq_item_att_list
			String insertSQL = "INSERT INTO hq_item_att_list (A_ID, LIST_VALUE, CRT_BY, CRT_DT_TIME, STATUS, APPLIES_ONLINE, ATT_LIST_VISIBLE) "
					+ "VALUES (?, ?, ?, ?, ?, ?, ?)";
			pstmtInsert = conn.prepareStatement(insertSQL);
			pstmtInsert.setInt(1, aId); // Use fetched A_ID
			pstmtInsert.setString(2, "Almond Food-123"); // LIST_VALUE
			pstmtInsert.setString(3, "Autouser"); // CRT_BY
			Timestamp crtDateTime = new Timestamp(System.currentTimeMillis()); // CRT_DT_TIME
			pstmtInsert.setTimestamp(4, crtDateTime);
			pstmtInsert.setString(5, "Active"); // STATUS
			pstmtInsert.setInt(6, 1); // APPLIES_ONLINE (boolean type in Java)
			pstmtInsert.setInt(7, 1); // ATT_LIST_VISIBLE (boolean type in Java)

			int rowsInserted = pstmtInsert.executeUpdate();
			System.out.println("Rows inserted: " + rowsInserted);

			String selectSQL = "SELECT LIST_ID, LIST_VALUE FROM hq_item_att_list WHERE LIST_VALUE = ?";
			pstmtSelect = conn.prepareStatement(selectSQL);
			pstmtSelect.setString(1, "Almond Food-123"); // The value to search for

			// Execute the query
			rs = pstmtSelect.executeQuery();

			// Process the result set
			if (rs.next()) {
				listId = rs.getInt("LIST_ID");
				System.out.println("Fetched LIST_ID: " + listId);
				// Break the loop (in this case, we're not using a loop but handling the single
				// result directly)
			} else {
				System.out.println("No record found with LIST_VALUE = 'Almond Food-123'");
			}

			// Close the previous PreparedStatement and ResultSet
			closeResources(null, pstmtInsert);

			// Step 3: Update the LIST_VALUE, UPD_BY, and UPD_DT_TIME fields
			String updateSQL = "UPDATE hq_item_att_list SET LIST_VALUE = ?, UPD_BY = ?, UPD_DT_TIME = ? WHERE LIST_ID = ?";
			pstmtUpdate = conn.prepareStatement(updateSQL);
			pstmtUpdate.setString(1, "Updated Almond List Item"); // New LIST_VALUE
			pstmtUpdate.setString(2, "Autouser"); // New UPD_BY
			Timestamp updDateTime = new Timestamp(System.currentTimeMillis()); // UPD_DT_TIME
			pstmtUpdate.setTimestamp(3, updDateTime);
			pstmtUpdate.setInt(4, listId); // LIST_ID

			int rowsUpdated = pstmtUpdate.executeUpdate();
			System.out.println("Rows updated: " + rowsUpdated);

			// Close the previous PreparedStatement
			closeResources(null, pstmtUpdate);

			// Step 4: Fetch the updated record to get CRT_DT_TIME and UPD_DT_TIME
			String fetchSQL = "SELECT CRT_DT_TIME, UPD_DT_TIME FROM hq_item_att_list WHERE LIST_ID = ?";
			pstmtSelectAID = conn.prepareStatement(fetchSQL);
			pstmtSelectAID.setInt(1, listId);
			rs = pstmtSelectAID.executeQuery();

			if (rs.next()) {
				Timestamp fetchedCrtDateTime = rs.getTimestamp("CRT_DT_TIME");
				Timestamp fetchedUpdDateTime = rs.getTimestamp("UPD_DT_TIME");

				System.out.println("Created Date-Time: " + fetchedCrtDateTime);
				System.out.println("Updated Date-Time: " + fetchedUpdDateTime);

				// Compare Created and Updated Date-Time
				if (fetchedCrtDateTime != null && fetchedUpdDateTime != null) {
					if (fetchedCrtDateTime.equals(fetchedUpdDateTime)) {
						System.out.println("Created and Updated Date-Time are the same.");
					} else {
						System.out.println("Created and Updated Date-Time are different.");
					}
				}
			} else {
				System.out.println("No record found after update.");
			}

		} catch (SQLException e) {
			e.printStackTrace();
		} finally {
			// Close resources
			closeResources(rs, pstmtSelectAID);
			if (conn != null) {
				try {
					conn.close();
				} catch (SQLException e) {
					e.printStackTrace();
				}
			}
		}
	}

	private void closeResources(ResultSet rs, PreparedStatement pstmt) {
		try {
			if (rs != null)
				rs.close();
			if (pstmt != null)
				pstmt.close();
		} catch (SQLException e) {
			e.printStackTrace();
		}
	}

	@Test
	public void stringFunctions() {
		Connection conn = null;
		PreparedStatement pstmt = null;
		ResultSet rs = null;

		try {
			// Establish the connection
			conn = DriverManager.getConnection(connectionUrl, user, password);

			// Prepare the SQL query with SQL functions
			String query = "SELECT ITEM_NAME, UPPER(ITEM_NAME) AS ITEM_NAME_UPPER, LOWER(ITEM_NAME) AS ITEM_NAME_LOWER "
					+ "FROM hq_itemmaster WHERE HQ_ITEM_CODE = ?";
			pstmt = conn.prepareStatement(query);
			pstmt.setInt(1, 27); // Set the HQ_ITEM_CODE parameter

			// Execute the query
			rs = pstmt.executeQuery();

			// Process the result set
			if (rs.next()) {
				String itemName = rs.getString("ITEM_NAME");
				String itemNameUpper = rs.getString("ITEM_NAME_UPPER");
				String itemNameLower = rs.getString("ITEM_NAME_LOWER");

				// Calculate the length of ITEM_NAME
				int length = itemName.length();

				// Extract substring (2,5) - Note: Substring indices are 0-based in Java
				String substring = itemName.substring(2, 7); // (2,5) in SQL is (2,7) in Java

				// Print the results
				System.out.println("Item Name: " + itemName);
				System.out.println("Length: " + length);
				System.out.println("Uppercase: " + itemNameUpper);
				System.out.println("Lowercase: " + itemNameLower);
				System.out.println("Substring (2,5): " + substring);
			} else {
				System.out.println("No item found with HQ_ITEM_CODE = 27");
			}
		} catch (SQLException e) {
			e.printStackTrace();
		} finally {
			// Close resources
			try {
				if (rs != null)
					rs.close();
				if (pstmt != null)
					pstmt.close();
				if (conn != null)
					conn.close();
			} catch (SQLException e) {
				e.printStackTrace();
			}
		}
	}

	@Test
	public void NumericFunctionsExample() {
		Connection conn = null;
		PreparedStatement pstmt = null;
		ResultSet rs = null;

		try {
			// Establish the connection
			conn = DriverManager.getConnection(connectionUrl, user, password);

			// SQL query with MAX, MIN, and SUM functions on the AMOUNT field
			String query = "SELECT MAX(AMOUNT) AS max_amount, " + "MIN(AMOUNT) AS min_amount, "
					+ "SUM(AMOUNT) AS sum_amount " + "FROM hq_po_hdr";

			// Prepare the statement
			pstmt = conn.prepareStatement(query);

			// Execute the query
			rs = pstmt.executeQuery();

			// Process the result set
			if (rs.next()) {
				double maxAmount = rs.getDouble("max_amount");
				double minAmount = rs.getDouble("min_amount");
				double sumAmount = rs.getDouble("sum_amount");

				// Print the results
				System.out.println("Max Amount: " + maxAmount);
				System.out.println("Min Amount: " + minAmount);
				System.out.println("Sum Amount: " + sumAmount);
			} else {
				System.out.println("No records found in hq_po_hdr table.");
			}
		} catch (SQLException e) {
			e.printStackTrace();
		} finally {
			// Close resources
			try {
				if (rs != null)
					rs.close();
				if (pstmt != null)
					pstmt.close();
				if (conn != null)
					conn.close();
			} catch (SQLException e) {
				e.printStackTrace();
			}
		}

	}

	@Test
	public void numericFunctions() {
		Connection conn = null;
		PreparedStatement pstmt = null;
		ResultSet rs = null;

		try {
			// Establish the connection
			conn = DriverManager.getConnection(connectionUrl, user, password);

			// Prepare the SQL query using numeric functions on the AMOUNT field
			String query = "SELECT AMOUNT, ABS(AMOUNT) AS abs_amount, " + "ROUND(AMOUNT, 2) AS rounded_amount, "
					+ "CEIL(AMOUNT) AS ceil_amount, " + "FLOOR(AMOUNT) AS floor_amount "
					+ "FROM hq_po_hdr WHERE PO_NO = ?";

			pstmt = conn.prepareStatement(query);
			pstmt.setInt(1, 86); // Set the PO_NO parameter

			// Execute the query
			rs = pstmt.executeQuery();

			// Process the result set
			if (rs.next()) {
				double amount = rs.getDouble("AMOUNT");
				double absAmount = rs.getDouble("abs_amount");
				double roundedAmount = rs.getDouble("rounded_amount");
				double ceilAmount = rs.getDouble("ceil_amount");
				double floorAmount = rs.getDouble("floor_amount");

				// Print the results
				System.out.println("Original Amount: " + amount);
				System.out.println("Absolute Amount: " + absAmount);
				System.out.println("Rounded Amount (2 decimal places): " + roundedAmount);
				System.out.println("Ceil Amount: " + ceilAmount);
				System.out.println("Floor Amount: " + floorAmount);
			} else {
				System.out.println("No record found with PO_NO = 86");
			}
		} catch (SQLException e) {
			e.printStackTrace();
		} finally {
			// Close resources
			try {
				if (rs != null)
					rs.close();
				if (pstmt != null)
					pstmt.close();
				if (conn != null)
					conn.close();
			} catch (SQLException e) {
				e.printStackTrace();
			}
		}

	}

	@Test
	public void PrimaryKeyValidation() {

		try (Connection conn = DriverManager.getConnection(connectionUrl, user, password)) {

			// 1. Check for NULL values in the primary key column
			String nullCheckQuery = "SELECT COUNT(*) AS null_count FROM hq_po_hdr WHERE po_no IS NULL";
			try (PreparedStatement pstmt = conn.prepareStatement(nullCheckQuery); ResultSet rs = pstmt.executeQuery()) {

				if (rs.next()) {
					int nullCount = rs.getInt("null_count");
					if (nullCount > 0) {
						System.out.println("Primary key column contains NULL values: " + nullCount);
					} else {
						System.out.println("No NULL values found in the primary key column.");
					}
				}
			}

			// 2. Check for duplicate values in the primary key column
			String duplicateCheckQuery = "SELECT po_no, COUNT(*) AS count " + "FROM hq_po_hdr " + "GROUP BY po_no "
					+ "HAVING COUNT(*) > 1";

			try (PreparedStatement pstmt = conn.prepareStatement(duplicateCheckQuery);
					ResultSet rs = pstmt.executeQuery()) {

				boolean hasDuplicates = false;
				while (rs.next()) {
					hasDuplicates = true;
					String primaryKeyValue = rs.getString("po_no");
					int count = rs.getInt("count");
					System.out.println(
							"Duplicate found for primary key value: " + primaryKeyValue + " (Count: " + count + ")");
				}

				if (!hasDuplicates) {
					System.out.println("No duplicate values found in the primary key column.");
				}
			}

		} catch (SQLException e) {
			e.printStackTrace();
		}
	}

	@Test
	public void UniqueConstraintValidation() {

		Connection conn = null;
		PreparedStatement pstmt = null;
		ResultSet rs = null;

		try {
			// Establish the connection
			conn = DriverManager.getConnection(connectionUrl, user, password);

			// SQL query to check for duplicates in the unique constraint column
			String duplicateCheckQuery = "SELECT HQ_ITEM_CODE, COUNT(*) AS count FROM  HQ_ITEMMASTER hi GROUP BY HQ_ITEM_CODE HAVING COUNT(*) > 1";

			// Prepare the statement
			pstmt = conn.prepareStatement(duplicateCheckQuery);

			// Execute the query
			rs = pstmt.executeQuery();

			// Flag to check if any duplicates are found
			boolean hasDuplicates = false;

			// Process the result set
			while (rs.next()) {
				hasDuplicates = true;
				String uniqueColumnValue = rs.getString("your_unique_column");
				int count = rs.getInt("count");
				System.out.println("Unique constraint violation found for value: " + uniqueColumnValue + " (Count: "
						+ count + ")");
			}

			// If no duplicates are found
			if (!hasDuplicates) {
				System.out.println("No unique constraint violations found. All records are unique.");
			}

		} catch (SQLException e) {
			e.printStackTrace();
		} finally {
			// Close resources
			try {
				if (rs != null)
					rs.close();
				if (pstmt != null)
					pstmt.close();
				if (conn != null)
					conn.close();
			} catch (SQLException e) {
				e.printStackTrace();
			}
		}
	}

	@Test
	public void checkTypeAssertionsinDB() {
		String insertQuery = "INSERT INTO HQ_PO_OUTLET_SUPPLIER_MAP (RETAIL_OUTLET_ID, DIST_CODE, CREATED_BY, CREATED_DATE) VALUES (?, ?, ?, ?)";
		String fetchQuery = "SELECT * FROM HQ_PO_OUTLET_SUPPLIER_MAP WHERE RETAIL_OUTLET_ID = ?"; // Adjust as needed

		Integer retailOutletId = 102; // Example RETAIL_OUTLET_ID (must be non-null and unique)
		String distCode = "160000011"; // Example DIST_CODE (must be non-null)
		String createdBy = "AUTOUSER"; // Example CREATED_BY
		java.sql.Timestamp createdDate = java.sql.Timestamp.valueOf("2024-09-11 12:00:00"); // Example CREATED_DATE

		if (retailOutletId == null || distCode == null) {
			throw new IllegalArgumentException("RETAIL_OUTLET_ID and DIST_CODE must not be null.");
		}

		try (Connection conn = DriverManager.getConnection(connectionUrl, user, password)) {

			// Check for duplicate RETAIL_OUTLET_ID
			String duplicateCheckQuery = "SELECT COUNT(*) AS count FROM HQ_PO_OUTLET_SUPPLIER_MAP WHERE RETAIL_OUTLET_ID = ?";
			try (PreparedStatement checkStmt = conn.prepareStatement(duplicateCheckQuery)) {
				checkStmt.setInt(1, retailOutletId);
				try (ResultSet rs = checkStmt.executeQuery()) {
					if (rs.next()) {
						int count = rs.getInt("count");
						if (count > 0) {
							throw new SQLException("Duplicate RETAIL_OUTLET_ID detected: " + retailOutletId);
						}
					}
				}
			}

			// Insert values into the table
			try (PreparedStatement pstmt = conn.prepareStatement(insertQuery)) {
				pstmt.setInt(1, retailOutletId); // RETAIL_OUTLET_ID
				pstmt.setString(2, distCode); // DIST_CODE
				pstmt.setString(3, createdBy); // CREATED_BY
				pstmt.setTimestamp(4, createdDate); // CREATED_DATE

				// Execute the insert statement
				pstmt.executeUpdate();
				System.out.println("Record inserted successfully.");
			}

			// Fetch the inserted record
			try (PreparedStatement fetchStmt = conn.prepareStatement(fetchQuery)) {
				fetchStmt.setInt(1, retailOutletId);
				try (ResultSet rs = fetchStmt.executeQuery()) {
					while (rs.next()) {
						int id = rs.getInt("RETAIL_OUTLET_ID");
						String code = rs.getString("DIST_CODE");
						String createdByFetched = rs.getString("CREATED_BY");
						java.sql.Timestamp createdDateFetched = rs.getTimestamp("CREATED_DATE");

						System.out.println("Fetched Record:");
						System.out.println("RETAIL_OUTLET_ID: " + id);
						System.out.println("DIST_CODE: " + code);
						System.out.println("CREATED_BY: " + createdByFetched);
						System.out.println("CREATED_DATE: " + createdDateFetched);
					}
				}
			}

		} catch (SQLException e) {
			e.printStackTrace();
		}
	}

	@Test
	public void ForeignKeyValidation() {
		String fetchPOQuery = "SELECT PO_NO FROM HQ_PO_HDR";

		// Query to check if the fetched PO_NO exists in HQ_CP_HDR
		String checkForeignKeyQuery = "SELECT COUNT(*) AS count FROM HQ_CP_HDR WHERE PO_NO = ?";

		// Try-with-resources block to handle resource management
		try (Connection conn = DriverManager.getConnection(connectionUrl, user, password);
				PreparedStatement pstmtFetchPO = conn.prepareStatement(fetchPOQuery);
				ResultSet rs = pstmtFetchPO.executeQuery()) {

			// Loop through each PO_NO fetched from HQ_PO_HDR
			while (rs.next()) {
				int poNo = rs.getInt("PO_NO");

				// Check if the fetched PO_NO exists in the HQ_CP_HDR table
				try (PreparedStatement pstmtCheckFK = conn.prepareStatement(checkForeignKeyQuery)) {
					pstmtCheckFK.setInt(1, poNo);

					// Execute the foreign key validation query
					try (ResultSet rsCheckFK = pstmtCheckFK.executeQuery()) {
						if (rsCheckFK.next()) {
							int count = rsCheckFK.getInt("count");

							// If count is zero, the foreign key is violated
							if (count == 0) {
								throw new SQLException(
										"Foreign key constraint violated: PO_NO " + poNo + " not found in HQ_CP_HDR");
							} else {
								System.out.println("PO_NO " + poNo + " exists in both HQ_PO_HDR and HQ_CP_HDR.");
							}
						}
					}
				}
			}

		} catch (SQLException e) {
			// Handle any SQL exceptions, such as foreign key violations
			e.printStackTrace();
		}
	}

	@Test
	public void betweenOperatorInSQL() {
		String fetchQuery = "SELECT CP_ID, PO_NO, CP_DATE, HQ_DIST_CODE, HQ_ITEM_CODE, STATUS, PO_DATE, "
				+ "ORDER_RATE, PDISC, PDISC_AMT, TAX, TAX_AMT, AMOUNT, CP_TRAN_TYPE, ORDER_QTY, MRP, "
				+ "SELLP, NET_ORDER_RATE, UOM_QTY, PO_CP_SLNO, ORDER_UOM_RATE, CP_GST_CODE, CP_SGST_PERC, "
				+ "CP_CGST_PERC, CP_IGST_PERC, CP_CESS_PERC, CP_SGST_AMT, CP_CGST_AMT, CP_IGST_AMT, CP_CESS_AMT "
				+ "FROM HQ_CP_HDR WHERE PO_NO BETWEEN 1 AND 90";

		// Try-with-resources block to handle resource management
		try (Connection conn = DriverManager.getConnection(connectionUrl, user, password);
				PreparedStatement pstmt = conn.prepareStatement(fetchQuery);
				ResultSet rs = pstmt.executeQuery()) {

			// Iterate through the ResultSet and print each column
			while (rs.next()) {
				int cpId = rs.getInt("CP_ID");
				int poNo = rs.getInt("PO_NO");
				java.sql.Date cpDate = rs.getDate("CP_DATE");
				String hqDistCode = rs.getString("HQ_DIST_CODE");
				String hqItemCode = rs.getString("HQ_ITEM_CODE");
				String status = rs.getString("STATUS");
				java.sql.Date poDate = rs.getDate("PO_DATE");
				double orderRate = rs.getDouble("ORDER_RATE");
				double pdisc = rs.getDouble("PDISC");
				double pdiscAmt = rs.getDouble("PDISC_AMT");
				double tax = rs.getDouble("TAX");
				double taxAmt = rs.getDouble("TAX_AMT");
				double amount = rs.getDouble("AMOUNT");
				String cpTranType = rs.getString("CP_TRAN_TYPE");
				int orderQty = rs.getInt("ORDER_QTY");
				double mrp = rs.getDouble("MRP");
				double sellPrice = rs.getDouble("SELLP");
				double netOrderRate = rs.getDouble("NET_ORDER_RATE");
				int uomQty = rs.getInt("UOM_QTY");
				int poCpSlNo = rs.getInt("PO_CP_SLNO");
				double orderUomRate = rs.getDouble("ORDER_UOM_RATE");
				String cpGstCode = rs.getString("CP_GST_CODE");
				double cpSgstPerc = rs.getDouble("CP_SGST_PERC");
				double cpCgstPerc = rs.getDouble("CP_CGST_PERC");
				double cpIgstPerc = rs.getDouble("CP_IGST_PERC");
				double cpCessPerc = rs.getDouble("CP_CESS_PERC");
				double cpSgstAmt = rs.getDouble("CP_SGST_AMT");
				double cpCgstAmt = rs.getDouble("CP_CGST_AMT");
				double cpIgstAmt = rs.getDouble("CP_IGST_AMT");
				double cpCessAmt = rs.getDouble("CP_CESS_AMT");

				// Print all column values
				System.out.println("CP_ID: " + cpId + ", PO_NO: " + poNo + ", CP_DATE: " + cpDate + ", HQ_DIST_CODE: "
						+ hqDistCode + ", HQ_ITEM_CODE: " + hqItemCode + ", STATUS: " + status + ", PO_DATE: " + poDate
						+ ", ORDER_RATE: " + orderRate + ", PDISC: " + pdisc + ", PDISC_AMT: " + pdiscAmt + ", TAX: "
						+ tax + ", TAX_AMT: " + taxAmt + ", AMOUNT: " + amount + ", CP_TRAN_TYPE: " + cpTranType
						+ ", ORDER_QTY: " + orderQty + ", MRP: " + mrp + ", SELLP: " + sellPrice + ", NET_ORDER_RATE: "
						+ netOrderRate + ", UOM_QTY: " + uomQty + ", PO_CP_SLNO: " + poCpSlNo + ", ORDER_UOM_RATE: "
						+ orderUomRate + ", CP_GST_CODE: " + cpGstCode + ", CP_SGST_PERC: " + cpSgstPerc
						+ ", CP_CGST_PERC: " + cpCgstPerc + ", CP_IGST_PERC: " + cpIgstPerc + ", CP_CESS_PERC: "
						+ cpCessPerc + ", CP_SGST_AMT: " + cpSgstAmt + ", CP_CGST_AMT: " + cpCgstAmt + ", CP_IGST_AMT: "
						+ cpIgstAmt + ", CP_CESS_AMT: " + cpCessAmt);
			}

		} catch (SQLException e) {
			e.printStackTrace();
		}
	}

	@Test
	public void recordInsertion() {
		// Define maximum length for HHM_HSN_CODE
		final int MAX_HHM_HSN_CODE_LENGTH = 10;

		String hhmHsnCode = "HSN002"; // Example value exceeding the limit
		if (isValidLength(hhmHsnCode, MAX_HHM_HSN_CODE_LENGTH)) {
			// Pass the corrected parameters for insertion
			insertRecord(hhmHsnCode, 5003, "Description of HSN", 1, "AUTOUSER",
					Timestamp.valueOf("2024-09-11 12:00:00"));
		} else {
			System.err.println(
					"Error: HHM_HSN_CODE exceeds maximum length of " + MAX_HHM_HSN_CODE_LENGTH + " characters.");
		}
	}

	// Method to check if the length of HHM_HSN_CODE is valid
	private boolean isValidLength(String value, int maxLength) {
		return value != null && value.length() <= maxLength;
	}

	// Method to insert a record into the database
	private void insertRecord(String hhmHsnCode, int hhmGstCode, String hhmHsnDesc, int hhmHsnStatus, String crtBy,
			Timestamp crtDtTime) {
		String insertQuery = "INSERT INTO hq_hsn_mast (HHM_HSN_CODE, HHM_GST_CODE, HHM_HSN_DESC, HHM_HSN_STATUS, CRT_BY, CRT_DT_TIME) "
				+ "VALUES (?, ?, ?, ?, ?, ?)";

		try (Connection conn = DriverManager.getConnection(connectionUrl, user, password);
				PreparedStatement pstmt = conn.prepareStatement(insertQuery)) {

			// Set parameters for the prepared statement
			pstmt.setString(1, hhmHsnCode);
			pstmt.setInt(2, hhmGstCode);
			pstmt.setString(3, hhmHsnDesc);
			pstmt.setInt(4, hhmHsnStatus); // Fixed the incorrect parameter type
			pstmt.setString(5, crtBy);
			pstmt.setTimestamp(6, crtDtTime);

			// Execute the insert statement
			pstmt.executeUpdate();
			System.out.println("Record inserted successfully.");
			String fetchQuery = "SELECT HHM_HSN_CODE, HHM_GST_CODE, HHM_HSN_DESC, HHM_HSN_STATUS, CRT_BY, CRT_DT_TIME FROM hq_hsn_mast WHERE HHM_HSN_CODE = ?";

			PreparedStatement fetchStmt = conn.prepareStatement(fetchQuery);
			{

				fetchStmt.setString(1, hhmHsnCode); // Use the same HSN code to fetch the record
				try (ResultSet rs = fetchStmt.executeQuery()) {
					// Process the result set
					while (rs.next()) {
						String fetchedHsnCode = rs.getString("HHM_HSN_CODE");
						int gstCode = rs.getInt("HHM_GST_CODE");
						String hsnDesc = rs.getString("HHM_HSN_DESC");
						String status = rs.getString("HHM_HSN_STATUS");
						String createdBy = rs.getString("CRT_BY");
						Timestamp createdDate = rs.getTimestamp("CRT_DT_TIME");

						// Print the fetched values
						System.out.println("Fetched Record:");
						System.out.println("HSN Code: " + fetchedHsnCode);
						System.out.println("GST Code: " + gstCode);
						System.out.println("HSN Description: " + hsnDesc);
						System.out.println("Status: " + status);
						System.out.println("Created By: " + createdBy);
						System.out.println("Created Date: " + createdDate);
					}
				}

			}

		} catch (SQLException e) {
			// Handle SQL exception with specific error handling for data truncation
			System.err.println("SQL Error: " + e.getMessage());
			if (e.getSQLState().startsWith("22")) { // 22001 is the SQL state for data truncation
				System.err.println("Data truncation error: value too large for column.");
			}
		}
	}

	@Test
	public void columnInfoFetcher() {

		try (Connection conn = DriverManager.getConnection(connectionUrl, user, password)) {
			DatabaseMetaData metaData = conn.getMetaData();
			ResultSet columns = metaData.getColumns(null, null, "HQ_HSN_MAST", null);

			int columnCount = 0;
			while (columns.next()) {
				columnCount++;
				String columnName = columns.getString("COLUMN_NAME");
				System.out.println("Column Name: " + columnName);
			}

			System.out.println("Total Number of Columns: " + columnCount);

		} catch (SQLException e) {
			e.printStackTrace();
		}

	}

	@Test
	public void numericColumnValidator() {
		try (Connection conn = DriverManager.getConnection(connectionUrl, user, password)) {
			DatabaseMetaData metaData = conn.getMetaData();
			ResultSet columns = metaData.getColumns(null, null, "HQ_HSN_MAST", "HHM_GST_CODE");

			if (columns.next()) {
				int precision = columns.getInt("COLUMN_SIZE");
				int scale = columns.getInt("DECIMAL_DIGITS");

				System.out.println("Column Precision: " + precision);
				System.out.println("Column Scale: " + scale);

				// Validate values
				validateNumericValue(1234567899L, precision, scale); // Valid example
				validateNumericValue(12345678901L, precision, scale); // Exceeds precision
				validateNumericValue(12345678.90, precision, scale); // Invalid decimal places
			} else {
				System.out.println("Column not found.");
			}

		} catch (SQLException e) {
			e.printStackTrace();
		}
	}

	private static void validateNumericValue(Number value, int precision, int scale) {
		try {
			String valueStr = value.toString();

			// Check if the value is a decimal
			int decimalPointIndex = valueStr.indexOf('.');
			String integerPart = decimalPointIndex != -1 ? valueStr.substring(0, decimalPointIndex) : valueStr;
			String decimalPart = decimalPointIndex != -1 ? valueStr.substring(decimalPointIndex + 1) : "";

			// Validate integer part length (precision check)
			if (integerPart.length() > (precision - scale)) {
				throw new IllegalArgumentException(
						"Value exceeds allowed integer digits (" + (precision - scale) + ").");
			}

			// Validate decimal part length (scale check)
			if (decimalPart.length() > scale) {
				throw new IllegalArgumentException("Value exceeds allowed decimal places (" + scale + ").");
			}

			System.out.println("Value is valid: " + value);
		} catch (IllegalArgumentException e) {
			System.out.println("Invalid value: " + e.getMessage());
		}
	}

	@Test
	public void limitClause() {

		String url = "jdbc:mysql://localhost:3306/sqlshackmergedemo";
		String user = "root";
		String password = "Akilan@12345";

		Connection con = null;
		Statement stmt = null;
		ResultSet rs = null;

		try {
			// Establish the connection
			con = DriverManager.getConnection(url, user, password);

			// Create a statement object
			stmt = con.createStatement();

			// SQL query using LIMIT to achieve the TOP equivalent
			String sql = "SELECT emp_id, emp_name, emp_salary FROM employeesdata ORDER BY emp_salary DESC LIMIT 1";

			// Execute the query
			rs = stmt.executeQuery(sql);

			// Process the result set
			while (rs.next()) {
				int empId = rs.getInt("emp_id");
				String empName = rs.getString("emp_name");
				double empSalary = rs.getDouble("emp_salary");

				System.out.println("Employee ID: " + empId + ", Name: " + empName + ", Salary: " + empSalary);
			}

		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			// Close the ResultSet, Statement, and Connection
			try {
				if (rs != null)
					rs.close();
				if (stmt != null)
					stmt.close();
				if (con != null)
					con.close();
			} catch (Exception e) {
				e.printStackTrace();
			}
		}
	}

	@Test
	public void validateNumericField() {
		try (Connection conn = DriverManager.getConnection(connectionUrl, user, password)) {
			DatabaseMetaData metaData = conn.getMetaData();
			ResultSet columns = metaData.getColumns(null, null, "HQ_PO_HDR", "TAX_AMT");

			if (columns.next()) {
				int precision = columns.getInt("COLUMN_SIZE"); // Total number of digits
				int scale = columns.getInt("DECIMAL_DIGITS"); // Number of digits after the decimal

				System.out.println("Column Precision: " + precision);
				System.out.println("Column Scale: " + scale);

				// Validate sample values
				validateNumericValue(123456.12345, precision, scale); // Valid value
				validateNumericValue(123456789012345678L, precision, scale); // Exceeds precision
				validateNumericValue(123456.12, precision, scale); // Exceeds scale
			} else {
				System.out.println("Column not found.");
			}
		} catch (SQLException e) {
			e.printStackTrace();
		}
	}

	private void validateNumericValue(Double value, int precision, int scale) {
		try {
			String valueStr = value.toString();

			// Split value into integer and decimal parts
			String[] parts = valueStr.split("\\.");
			String integerPart = parts[0];
			String decimalPart = (parts.length > 1) ? parts[1] : "";

			// Validate integer part: precision - scale should be the limit for digits
			// before the decimal
			if (integerPart.length() > (precision - scale)) {
				throw new IllegalArgumentException(
						"Value exceeds allowed precision. Max allowed digits before decimal: " + (precision - scale));
			}

			// Validate decimal part: scale should be the limit for digits after the decimal
			if (decimalPart.length() > scale) {
				throw new IllegalArgumentException("Value exceeds allowed scale. Max allowed decimal places: " + scale);
			}

			System.out.println("Value is valid: " + value);
		} catch (IllegalArgumentException e) {
			System.out.println("Invalid value: " + e.getMessage());
		}
	}

	@Test
	public void numericDataTypes() {
		String tableName = "HQ_PO_HDR"; // Update with your table name
		String columnName = "TAX_AMT"; // Update with your column name

		try (Connection conn = DriverManager.getConnection(connectionUrl, user, password)) {
			DatabaseMetaData metaData = conn.getMetaData();

			// Retrieve column metadata
			ResultSet columns = metaData.getColumns(null, null, tableName.toUpperCase(), columnName.toUpperCase());

			if (columns.next()) {
				String columnNameResult = columns.getString("COLUMN_NAME");
				String dataType = columns.getString("TYPE_NAME"); // The data type name (VARCHAR, NUMBER, etc.)
				int columnSize = columns.getInt("COLUMN_SIZE"); // The size of the column (precision)
				int decimalDigits = columns.getInt("DECIMAL_DIGITS"); // The scale for numeric data types

				// Print column details
				System.out.println("Column Name: " + columnNameResult);
				System.out.println("Data Type: " + dataType);
				System.out.println("Column Size: " + columnSize);

				if (decimalDigits >= 0) {
					System.out.println("Decimal Digits (Scale): " + decimalDigits);
				}
			} else {
				System.out.println("Column not found.");
			}

		} catch (SQLException e) {
			e.printStackTrace();
		}

	}

	@Test
	public void validateNumericFields() {

		try (Connection conn = DriverManager.getConnection(connectionUrl, user, password)) {
			DatabaseMetaData metaData = conn.getMetaData();
			ResultSet columns = metaData.getColumns(null, null, "HQ_CP_HDR", "ORDER_RATE");

			if (columns.next()) {
				int precisionval = columns.getInt("COLUMN_SIZE"); // Total precision: 20 in this case
				int scaleval = columns.getInt("DECIMAL_DIGITS"); // Scale: 4 in this case

				System.out.println("Column Precision: " + precisionval);
				System.out.println("Column Scale: " + scaleval);

				// Validate value
				validateNumericField(new BigDecimal("123456789012345678.1234"), precisionval, scaleval); // Valid case
				// validateNumericValue(12345678901234567.12345, precision, scale); // Invalid
				// case
			} else {
				System.out.println("Column not found.");
			}

		} catch (SQLException e) {
			e.printStackTrace();
		}
	}

	private static void validateNumericField(BigDecimal value, int precision, int scale) {
		try {
			String valueStr = value.toString();

			// Separate integer and decimal parts
			int decimalPointIndex = valueStr.indexOf('.');
			String integerPart = decimalPointIndex != -1 ? valueStr.substring(0, decimalPointIndex) : valueStr;
			String decimalPart = decimalPointIndex != -1 ? valueStr.substring(decimalPointIndex + 1) : "";

			// Ensure no more than (precision - scale) digits before the decimal point
			int maxIntegerDigits = precision - scale;
			if (integerPart.length() > maxIntegerDigits) {
				throw new IllegalArgumentException("Value exceeds allowed integer digits (" + maxIntegerDigits + ").");
			}

			// Ensure no more than 'scale' digits after the decimal point
			if (decimalPart.length() > scale) {
				throw new IllegalArgumentException("Value exceeds allowed decimal places (" + scale + ").");
			}

			System.out.println("Value is valid: " + value);
		} catch (IllegalArgumentException e) {
			System.out.println("Invalid value: " + e.getMessage());
		}
	}

	@Test
	public void TableColumnPrinter() {
		String tableName = "HQ_ITEMMASTER"; // Replace with your table name

		try (Connection conn = DriverManager.getConnection(connectionUrl, user, password)) {
			DatabaseMetaData metaData = conn.getMetaData();

			// Retrieve column metadata for the specified table
			ResultSet columns = metaData.getColumns(null, null, tableName.toUpperCase(), null);

			System.out.println("Column details for table: " + tableName);
			while (columns.next()) {
				String columnName = columns.getString("COLUMN_NAME");
				String dataType = columns.getString("TYPE_NAME"); // The data type name (e.g., VARCHAR2, NUMBER)
				int columnSize = columns.getInt("COLUMN_SIZE"); // The size of the column (e.g., 10 for VARCHAR2(10))
				int decimalDigits = columns.getInt("DECIMAL_DIGITS"); // The scale for numeric data types (e.g., 4 for
																		// NUMBER(10,4))

				// Print the column details
				System.out.println("Column Name: " + columnName);
				System.out.println("Data Type: " + dataType);
				System.out.println("Column Size: " + columnSize);

				if (decimalDigits >= 0) {
					System.out.println("Decimal Digits (Scale): " + decimalDigits);
				}

				System.out.println("------");
			}

		} catch (SQLException e) {
			e.printStackTrace();
		}

	}

	@Test
	public void AllColumnsDataTypeRetriever() {
		String tableName = "HQ_CP_HDR"; // Table name
		String schemaName = null; // Schema name, use null for default schema

		try (Connection conn = DriverManager.getConnection(connectionUrl, user, password)) {
			DatabaseMetaData metaData = conn.getMetaData();

			// Fetch metadata for all columns in the table
			ResultSet columns = metaData.getColumns(null, schemaName, tableName, null);

			// Iterate over all columns in the table
			while (columns.next()) {
				String columnName = columns.getString("COLUMN_NAME"); // Column name
				String columnTypeName = columns.getString("TYPE_NAME"); // Data type name (e.g., VARCHAR, NUMBER)
				int columnSize = columns.getInt("COLUMN_SIZE"); // Precision for numeric types, max length for strings
				int decimalDigits = columns.getInt("DECIMAL_DIGITS"); // Scale (number of digits after decimal)

				// Print the details of the column
				System.out.println("Column Name: " + columnName);
				System.out.println("Column Type: " + columnTypeName);
				System.out.println("Column Size (Precision): " + columnSize);
				System.out.println("Decimal Digits (Scale): " + decimalDigits);

				// Use switch statement to handle different column types
				switch (columnTypeName.toUpperCase()) {
				case "VARCHAR":
				case "VARCHAR2":
					System.out.println("This is a VARCHAR field with max length: " + columnSize);
					break;

				case "NUMBER":
					System.out.println(
							"This is a NUMBER field with precision: " + columnSize + " and scale: " + decimalDigits);
					break;

				case "DATE":
					System.out.println("This is a DATE field.");
					break;

				case "CHAR":
					System.out.println("This is a CHAR field with fixed length: " + columnSize);
					break;

				case "TIMESTAMP":
					System.out.println("This is a TIMESTAMP field.");
					break;

				default:
					System.out.println("Unknown or unhandled data type: " + columnTypeName);
					break;
				}

				System.out.println("-----------------------------------");
			}

		} catch (SQLException e) {
			e.printStackTrace();
		}
	}

	@Test
	public void TopClauseStatements() {
		Connection con = null;
		Statement stmt = null;
		ResultSet rs = null;

		try {
			// Establish the connection
			con = DriverManager.getConnection(connectionUrl, user, password);

			// Create a statement object
			stmt = con.createStatement();

			// Example 1: Fetch the last 4 rows ordered by PO_NO in descending order
			String sqlAvg = "SELECT * FROM (SELECT * FROM HQ_PO_HDR ORDER BY PO_NO DESC) WHERE ROWNUM <= 4 ORDER BY PO_NO ASC";
			rs = stmt.executeQuery(sqlAvg);
			while (rs.next()) {
				int pono = rs.getInt("PO_NO");
				System.out.println("PO NO: " + pono);
			}
			rs.close();

			// Example 2: Fetch the last 2 rows where TAX_AMT > 100, ordered by PO_NO in
			// descending order
			String sqlSum = "SELECT * FROM (SELECT * FROM HQ_PO_HDR WHERE TAX_AMT > 100 ORDER BY PO_NO DESC) WHERE ROWNUM <= 2 ORDER BY PO_NO ASC";
			rs = stmt.executeQuery(sqlSum);
			while (rs.next()) {
				int pono = rs.getInt("PO_NO");
				System.out.println("PO NO: " + pono);
			}
			rs.close();

		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			try {
				if (rs != null)
					rs.close();
				if (stmt != null)
					stmt.close();
				if (con != null)
					con.close();
			} catch (Exception e) {
				e.printStackTrace();
			}
		}
	}

	@Test
	public void fetchRowsWithOffsetAndLimit() {
		Connection con = null;
		Statement stmt = null;
		ResultSet rs = null;

		try {
			// Establish the connection
			con = DriverManager.getConnection(connectionUrl, user, password);

			// Create a statement object
			stmt = con.createStatement();

			// Query to fetch rows with offset and limit
			String sql = "SELECT * FROM (" + "    SELECT h.*, ROW_NUMBER() OVER (ORDER BY PO_NO DESC ) AS rn "
					+ "    FROM hq_cp_hdr h " + ") " + "WHERE rn > 2 AND rn <= 5";

			// Execute the query
			rs = stmt.executeQuery(sql);

			// Process the result set
			while (rs.next()) {
				int poNo = rs.getInt("PO_NO");
				// Retrieve other columns as needed
				System.out.println("PO NO: " + poNo);
			}

		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			try {
				if (rs != null)
					rs.close();
				if (stmt != null)
					stmt.close();
				if (con != null)
					con.close();
			} catch (Exception e) {
				e.printStackTrace();
			}
		}
	}

	@Test
	public void fetchDistinctDistCode() {
		Connection con = null;
		Statement stmt = null;
		ResultSet rs = null;

		try {
			// Establish the connection
			con = DriverManager.getConnection(connectionUrl, user, password);

			// Create a statement object
			stmt = con.createStatement();

			// Execute the query with DISTINCT to get unique HQ_DIST_CODE values
			String query = "SELECT DISTINCT HQ_DIST_CODE FROM hq_cp_hdr WHERE STATUS = 'INDENT_ITEM'";
			rs = stmt.executeQuery(query);

			// Process the ResultSet and print unique HQ_DIST_CODE values
			System.out.println("Unique HQ_DIST_CODE values:");
			while (rs.next()) {
				String distCode = rs.getString("HQ_DIST_CODE");
				System.out.println(distCode);
			}

		} catch (SQLException e) {
			e.printStackTrace();
		} finally {
			try {
				if (rs != null)
					rs.close();
				if (stmt != null)
					stmt.close();
				if (con != null)
					con.close();
			} catch (SQLException e) {
				e.printStackTrace();
			}
		}
	}

	@Test
	public void deleteDuplicatePoNoEntries() {
		Connection con = null;
		Statement stmt = null;

		try {
			// Establish the connection
			con = DriverManager.getConnection(connectionUrl, user, password);

			// Create a statement object
			stmt = con.createStatement();

			// SQL query to delete duplicates based on PO_NO using ROW_NUMBER()
			String deleteDuplicates = "DELETE FROM hq_po_hdr " + "WHERE ROWID IN (" + "  SELECT ROWID FROM ("
					+ "    SELECT ROWID, ROW_NUMBER() OVER (PARTITION BY po_no ORDER BY po_no) AS rn "
					+ "    FROM hq_po_hdr" + "  ) WHERE rn > 1" + ")";

			// Execute the delete query
			int rowsAffected = stmt.executeUpdate(deleteDuplicates);

			System.out.println("Number of duplicate rows deleted: " + rowsAffected);

		} catch (SQLException e) {
			e.printStackTrace();
		} finally {
			try {
				if (stmt != null)
					stmt.close();
				if (con != null)
					con.close();
			} catch (SQLException e) {
				e.printStackTrace();
			}
		}
	}

	@Test
	public void HQPoHdrManager() {
		Connection con = null;
		Statement stmt = null;
		ResultSet rs = null;

		try {
			// Establish the connection
			con = DriverManager.getConnection(connectionUrl, user, password);
			stmt = con.createStatement();

			// Step 1: Delete duplicate PO_NO entries
			String deleteDuplicates = "DELETE FROM hq_po_hdr " + "WHERE ROWID IN (" + "  SELECT ROWID FROM ("
					+ "    SELECT ROWID, ROW_NUMBER() OVER (PARTITION BY po_no ORDER BY po_no) AS rn "
					+ "    FROM hq_po_hdr" + "  ) WHERE rn > 1" + ")";
			int rowsDeleted = stmt.executeUpdate(deleteDuplicates);
			System.out.println("Number of duplicate rows deleted: " + rowsDeleted);

			// Step 2: Check for remaining duplicates
			String checkDuplicates = "SELECT po_no, COUNT(*) AS cnt " + "FROM hq_po_hdr " + "GROUP BY po_no "
					+ "HAVING COUNT(*) > 1";
			rs = stmt.executeQuery(checkDuplicates);

			if (!rs.next()) {
				System.out.println("No duplicate PO_NO values found. All entries are unique.");
			} else {
				System.out.println("Warning: Duplicate PO_NO values still exist.");
				do {
					String poNo = rs.getString("po_no");
					int count = rs.getInt("cnt");
					System.out.println("Duplicate PO_NO: " + poNo + ", Count: " + count);
				} while (rs.next());
			}
			rs.close();

			// Step 3: Fetch and display the remaining PO_NO entries
			String fetchEntries = "SELECT po_no FROM hq_po_hdr ORDER BY po_no";
			rs = stmt.executeQuery(fetchEntries);

			System.out.println("Remaining PO_NO entries after deletion:");
			while (rs.next()) {
				String poNo = rs.getString("po_no");
				System.out.println("PO_NO: " + poNo);
			}

		} catch (SQLException e) {
			System.err.println("SQL Error: " + e.getMessage());
		} finally {
			// Close resources in the finally block
			try {
				if (rs != null)
					rs.close();
				if (stmt != null)
					stmt.close();
				if (con != null)
					con.close();
			} catch (SQLException e) {
				System.err.println("Failed to close resources: " + e.getMessage());
			}
		}

	}

	@Test
	public void SecurityAndAccessControlTesting() {
		Connection con = null;
		Statement stmt = null;
		ResultSet rs = null;
		String query = null;

		try {
			// Establish the connection
			con = DriverManager.getConnection(connectionUrl, user, password);

			// Create a statement object
			stmt = con.createStatement();

			// Access Control Testing
			String[] testUsers = { "RAYMEDI_HQ" }; // List of test users

			for (String user : testUsers) {
				query = "SELECT * FROM USER_TAB_PRIVS WHERE GRANTEE = '" + user + "'";
				rs = stmt.executeQuery(query);

				System.out.println("Privileges for user: " + user);
				while (rs.next()) {
					String tableName = rs.getString("TABLE_NAME");
					String privilege = rs.getString("PRIVILEGE");
					System.out.println("Table: " + tableName + ", Privilege: " + privilege);
				}
				rs.close();
			}

			query = "SELECT * FROM DBA_ROLE_PRIVS WHERE GRANTEE = 'RAYMEDI_HQ'";
			rs = stmt.executeQuery(query);

			System.out.println("Roles for user RAYMEDI_HQ:");
			while (rs.next()) {
				String roleName = rs.getString("GRANTED_ROLE");
				System.out.println("Role: " + roleName);
			}
			rs.close();

			// SQL Injection Testing
			String userInput = "1 OR 1=1"; // Example of a malicious input
			query = "SELECT * FROM HQ_PO_HDR WHERE PO_NO = '" + userInput + "'";
			try {
				rs = stmt.executeQuery(query);

				System.out.println("SQL Injection test results:");
				while (rs.next()) {
					int pono = rs.getInt("PO_NO");
					System.out.println("PO_NO: " + pono);
				}
				rs.close();
			} catch (SQLException e) {
				System.out.println("SQL Injection test failed: " + e.getMessage());
			}

			// List tables owned by a schema
			query = "SELECT * FROM DBA_TABLES WHERE OWNER = 'RAYMEDI_HQ'";
			rs = stmt.executeQuery(query);

			System.out.println("Tables owned by RAYMEDI_HQ:");
			while (rs.next()) {
				String tableName = rs.getString("TABLE_NAME");
				System.out.println("Table: " + tableName);
			}
			rs.close();

		} catch (SQLException e) {
			e.printStackTrace();
		} finally {
			try {
				if (rs != null)
					rs.close();
				if (stmt != null)
					stmt.close();
				if (con != null)
					con.close();
			} catch (SQLException e) {
				e.printStackTrace();
			}
		}
	}

	@Test
	public void dataIntegrityTesting() {
		Connection con = null;
		Statement stmt = null;
		ResultSet rs = null;

		try {
			// Establish the connection
			con = DriverManager.getConnection(connectionUrl, user, password);
			stmt = con.createStatement();

			// Table name for integrity testing
			String tableName = "HQ_PO_HDR";
			String foreignKeyTab = "HQ_CP_HDR";
			// 1. Check Primary Key Constraints
			System.out.println("Checking Primary Key Constraints...");
			DatabaseMetaData metaData = con.getMetaData();
			ResultSet pk = metaData.getPrimaryKeys(null, null, tableName);
			while (pk.next()) {
				String pkColumnName = pk.getString("COLUMN_NAME");
				System.out.println("Primary Key Column: " + pkColumnName);
				// Query to check for duplicates in primary key column
				String checkDuplicates = "SELECT " + pkColumnName + ", COUNT(*) FROM " + tableName + " GROUP BY "
						+ pkColumnName + " HAVING COUNT(*) > 1";
				rs = stmt.executeQuery(checkDuplicates);
				if (rs.next()) {
					System.err.println("Duplicate values found in Primary Key Column: " + pkColumnName);
				}
				rs.close();
			}
			pk.close();

			// 2. Check Foreign Key Constraints
			System.out.println("Checking Foreign Key Constraints...");
			ResultSet fk = metaData.getImportedKeys(null, null, foreignKeyTab);
			while (fk.next()) {
				String fkColumnName = fk.getString("FKCOLUMN_NAME");
				String pkTableName = fk.getString("PKTABLE_NAME");
				String pkColumnName = fk.getString("PKCOLUMN_NAME");
				System.out.println("Foreign Key Column: " + fkColumnName + " referencing " + pkTableName + "("
						+ pkColumnName + ")");
				// Query to check for orphaned records
				String checkOrphans = "SELECT " + fkColumnName + " FROM " + foreignKeyTab + " WHERE " + fkColumnName
						+ " NOT IN (SELECT " + pkColumnName + " FROM " + pkTableName + ")";

				rs = stmt.executeQuery(checkOrphans);
				if (rs.next()) {
					System.err.println("Orphaned records found in Foreign Key Column: " + fkColumnName);
				}
				rs.close();
			}
			fk.close();

			// 3. Check Unique Constraints
			System.out.println("Checking Unique Constraints...");
			ResultSet uniqueColumns = metaData.getIndexInfo(null, null, tableName, true, false);
			while (uniqueColumns.next()) {
				String columnName = uniqueColumns.getString("COLUMN_NAME");
				System.out.println("Unique Column: " + columnName);
				// Query to check for duplicates in unique column
				String checkUniqueDuplicates = "SELECT " + columnName + ", COUNT(*) FROM " + tableName + " GROUP BY "
						+ columnName + " HAVING COUNT(*) > 1";
				rs = stmt.executeQuery(checkUniqueDuplicates);
				if (rs.next()) {
					System.err.println("Duplicate values found in Unique Column: " + columnName);
				}
				rs.close();
			}
			uniqueColumns.close();

			// 4. Check Not Null Constraints
			System.out.println("Checking Not Null Constraints...");
			ResultSet columns = metaData.getColumns(null, null, tableName, null);
			while (columns.next()) {
				String columnName = columns.getString("COLUMN_NAME");
				String isNullable = columns.getString("IS_NULLABLE");
				if ("NO".equals(isNullable)) { //
					System.out.println("Not Null Column: " + columnName);
					// Query to check for null values in NOT NULL column
					String checkNulls = "SELECT COUNT(*) FROM " + tableName + " WHERE " + columnName + " IS NULL";
					rs = stmt.executeQuery(checkNulls);
					if (rs.next() && rs.getInt(1) > 0) {
						System.err.println("Null values found in Not Null Column: " + columnName);
					}
					rs.close();
				}
			}
			columns.close();

			System.out.println("Data Integrity Testing completed.");

		} catch (SQLException e) {
			e.printStackTrace();
		} finally {
			try {
				if (rs != null)
					rs.close();
				if (stmt != null)
					stmt.close();
				if (con != null)
					con.close();
			} catch (SQLException e) {
				e.printStackTrace();
			}
		}

	}

	@Test
	public void IndexInfoCheck() {
		Connection con = null;
		ResultSet rs = null;

		String tableName = "HQ_PO_HDR"; // Replace with your table name

		try {
			// Establish the connection
			con = DriverManager.getConnection(connectionUrl, user, password);

			// Get the database metadata
			DatabaseMetaData metaData = con.getMetaData();

			// Get index information for the table
			rs = metaData.getIndexInfo(null, null, tableName.toUpperCase(), false, false);

			// Process the ResultSet
			boolean hasUniqueIndex = false;
			while (rs.next()) {
				String indexName = rs.getString("INDEX_NAME");
				boolean nonUnique = rs.getBoolean("NON_UNIQUE");

				if (!nonUnique) { // If the index is unique (non_unique is false)
					System.out.println("Unique index found: " + indexName);
					hasUniqueIndex = true;
				}
			}

			if (!hasUniqueIndex) {
				System.out.println("No unique index found for table: " + tableName);
			}

		} catch (SQLException e) {
			e.printStackTrace();
		} finally {
			try {
				if (rs != null)
					rs.close();
				if (con != null)
					con.close();
			} catch (SQLException e) {
				e.printStackTrace();
			}
		}

	}

	@Test
	public void UniqueConstraintCheckSystemViews() {

		Connection con = null;
		Statement stmt = null;
		ResultSet rs = null;

		String tableName = "HQ_PO_HDR"; // Replace with your table name

		try {
			// Establish the connection
			con = DriverManager.getConnection(connectionUrl, user, password);

			// Create a statement object
			stmt = con.createStatement();

			// Query to find unique constraints
			String query = "SELECT constraint_name, column_name " + "FROM all_cons_columns "
					+ "WHERE constraint_name IN (" + "  SELECT constraint_name " + "  FROM all_constraints "
					+ "  WHERE table_name = '" + tableName.toUpperCase() + "' " + "  AND constraint_type = 'U')";

			rs = stmt.executeQuery(query);

			boolean hasUniqueConstraint = false;
			while (rs.next()) {
				String constraintName = rs.getString("CONSTRAINT_NAME");
				String columnName = rs.getString("COLUMN_NAME");
				System.out.println("Unique constraint: " + constraintName + ", Column: " + columnName);
				hasUniqueConstraint = true;
			}

			if (!hasUniqueConstraint) {
				System.out.println("No unique constraints found for table: " + tableName);
			}

		} catch (SQLException e) {
			e.printStackTrace();
		} finally {
			try {
				if (rs != null)
					rs.close();
				if (stmt != null)
					stmt.close();
				if (con != null)
					con.close();
			} catch (SQLException e) {
				e.printStackTrace();
			}
		}
	}

	@Test
	public void SchemaValidationTest() {
		Connection con = null;

		String tableName = "HQ_PO_HDR";
		String columnName = "PO_NO";

		try {
			// Establish the connection
			con = DriverManager.getConnection(connectionUrl, user, password);

			// Get the database metadata
			DatabaseMetaData metaData = con.getMetaData();

			// Retrieve column information from the metadata
			try (ResultSet columns = metaData.getColumns(null, null, tableName.toUpperCase(),
					columnName.toUpperCase())) {
				if (columns.next()) {
					String dataType = columns.getString("TYPE_NAME");
					int columnSize = columns.getInt("COLUMN_SIZE");
					String isNullableStr = columns.getString("IS_NULLABLE");

					// Properly set isNullable: TRUE if the column is nullable ("YES"), FALSE
					// otherwise ("NO")
					boolean isNullable = isNullableStr.equalsIgnoreCase("YES");

					// Validate the data type, size, and non-nullable constraint
					if ("NUMBER".equalsIgnoreCase(dataType) && columnSize == 10 && !isNullable) {
						System.out.println("Column validation passed!");
					} else {
						System.out.println("Column validation failed.");
						System.out.println("Expected: NUMBER(10) NOT NULL");
						System.out.println(
								"Found: " + dataType + "(" + columnSize + ")" + (isNullable ? " NULL" : " NOT NULL"));
					}
				} else {
					System.out.println("Column not found.");
				}
			}
		} catch (SQLException e) {
			e.printStackTrace();
		} finally {
			// Ensure the connection is closed properly
			if (con != null) {
				try {
					con.close();
				} catch (SQLException e) {
					e.printStackTrace();
				}
			}
		}
	}

	@Test
	public void simpleSchemaValidationTest() throws SQLException {
		Connection con = null;

		try {
			// Establish the database connection
			con = DriverManager.getConnection(connectionUrl, user, password);

			// Fetch metadata and validate the schema
			DatabaseMetaData metaData = con.getMetaData();
			validateColumn(metaData, "hq_po_hdr", "SUPPLIER_ID", "VARCHAR2", 30, false);

		} catch (SQLException e) {
			System.out.println("Error occurred during schema validation: " + e.getMessage());
		} finally {
			// Ensure the connection is closed properly
			if (con != null) {
				con.close();
			}
		}
	}

	public static void validateColumn(DatabaseMetaData metaData, String tableName, String columnName,
			String expectedDataType, int expectedSize, boolean isNullableExpected) throws SQLException {
		try (ResultSet columns = metaData.getColumns(null, null, tableName.toUpperCase(), columnName.toUpperCase())) {
			if (columns.next()) {
				String dataType = columns.getString("TYPE_NAME");
				int columnSize = columns.getInt("COLUMN_SIZE");

				String isNullableStr = columns.getString("IS_NULLABLE");
				boolean isNullable = isNullableStr.equalsIgnoreCase("YES");

				if (expectedDataType.equalsIgnoreCase(dataType) && columnSize == expectedSize
						&& isNullable == isNullableExpected) {
					System.out.println("Column validation passed for " + columnName + "!");
				} else {
					System.out.println("Column validation failed for " + columnName + ".");
					System.out.println("Expected: " + expectedDataType + "(" + expectedSize + ")"
							+ (isNullableExpected ? " NOT NULL" : " NULL"));
					System.out.println(
							"Found: " + dataType + "(" + columnSize + ")" + (isNullable ? " NOT NULL" : " NULL"));
				}
			} else {
				System.out.println("Column " + columnName + " not found in table " + tableName + ".");
			}
		}

	}

	@Test
	public void SchemaAllFieldsValidationTest() throws SQLException {
		try (Connection conn = DriverManager.getConnection(connectionUrl, user, password)) {
			validateColumns(conn, "HQ_PO_HDR");
		} catch (SQLException e) {
			e.printStackTrace();
		}
	}

	public static void validateColumns(Connection conn, String tableName) throws SQLException {
		DatabaseMetaData metaData = conn.getMetaData();

		// Validate each column with specific expectations
		validateColumn(metaData, tableName, "PO_NO", "NUMBER", 10, 0, false); // PO_NO: NUMBER(10), non-nullable
		validateColumn(metaData, tableName, "SUPPLIER_ID", "VARCHAR2", 30, 0, false); // SUPPLIER_ID: VARCHAR2(10),
																						// non-nullable
		validateColumn(metaData, tableName, "AMOUNT", "NUMBER", 20, 4, true); // AMOUNT: NUMBER(20,4), nullable
		validateColumn(metaData, tableName, "PO_DATE", "DATE", 7, 0, false); // PO_DATE: DATE, nullable
	}

	public static void validateColumn(DatabaseMetaData metaData, String tableName, String columnName,
			String expectedType, int expectedSize, int expectedDecimalDigits, boolean nullable) throws SQLException {
		try (ResultSet columns = metaData.getColumns(null, null, tableName.toUpperCase(), columnName.toUpperCase())) {
			if (columns.next()) {
				String dataType = columns.getString("TYPE_NAME");
				int columnSize = columns.getInt("COLUMN_SIZE");
				int decimalDigits = columns.getInt("DECIMAL_DIGITS");
				boolean isNullable = columns.getString("IS_NULLABLE").equalsIgnoreCase("YES");

				// Validate the data type, size, decimal digits, and nullable constraint
				if (expectedType.equalsIgnoreCase(dataType) && columnSize == expectedSize
						&& decimalDigits == expectedDecimalDigits && (nullable == isNullable)) {
					System.out.println(columnName + " validation passed!"); // 4==5
				} else {
					System.out.println(columnName + " validation failed."); // 5>0
					System.out.println("Expected: " + expectedType + "(" + expectedSize
							+ (expectedDecimalDigits > 0 ? "," + expectedDecimalDigits : "") + ")"
							+ (nullable ? " NULL" : " NOT NULL"));
					System.out.println(
							"Found: " + dataType + "(" + columnSize + (decimalDigits > 0 ? "," + decimalDigits : "")
									+ ")" + (isNullable ? " NULL" : " NOT NULL"));
				}
			} else {
				System.out.println("Column " + columnName + " not found.");
			}
		}
	}

	@Test
	public void dataValidationTest() {

		Connection con = null;
		Statement stmt = null;
		ResultSet rs = null;
		String tableName = "HQ_PO_HDR";

		try {
			// 1. Establish the connection
			con = DriverManager.getConnection(connectionUrl, user, password);

			// 2. Create a statement object
			stmt = con.createStatement();

			// 3. Execute a query to fetch data from the table
			String query = "SELECT PO_NO, SUPPLIER_ID, TAX_AMT FROM " + tableName;
			rs = stmt.executeQuery(query);

			// 4. Define expected values (for testing purposes)
			Object[][] expectedData = { { 27, "1N60000011", 217.6 }, };

			// 5. Validate the fetched data against expected values
			int rowIndex = 0;
			while (rs.next()) {
				int actualPoNo = rs.getInt("PO_NO");
				String actualSupplierId = rs.getString("SUPPLIER_ID");
				double actualTaxAmt = rs.getDouble("TAX_AMT");

				if (rowIndex < expectedData.length) {
					// Cast expected values properly
					int expectedPoNo = (int) expectedData[rowIndex][0];
					String expectedSupplierId = (String) expectedData[rowIndex][1];
					double expectedTaxAmt = (double) expectedData[rowIndex][2];

					// Compare fetched data with expected values
					if (actualPoNo == expectedPoNo && actualSupplierId.equals(expectedSupplierId)
							&& actualTaxAmt == expectedTaxAmt) {
						System.out.println("Row " + rowIndex + " is valid.");
					} else {
						System.err.println("Data mismatch at row " + rowIndex + ":");
						System.err.println("Expected: PO_NO = " + expectedPoNo + ", SUPPLIER_ID = " + expectedSupplierId
								+ ", TAX_AMT = " + expectedTaxAmt);
						System.err.println("Actual: PO_NO = " + actualPoNo + ", SUPPLIER_ID = " + actualSupplierId
								+ ", TAX_AMT = " + actualTaxAmt);
					}
				} else {
					System.err.println("Unexpected extra row found in database: PO_NO = " + actualPoNo
							+ ", SUPPLIER_ID = " + actualSupplierId + ", TAX_AMT = " + actualTaxAmt);
				}
				rowIndex++;
			}

			// 6. Check if there are fewer rows in the database than expected
			if (rowIndex < expectedData.length) {
				System.err.println("Missing rows in the database.");
			}

			System.out.println("Data validation completed.");

		} catch (SQLException e) {
			e.printStackTrace();
		} finally {
			// 7. Close the result set, statement, and connection
			try {
				if (rs != null)
					rs.close();
				if (stmt != null)
					stmt.close();
				if (con != null)
					con.close();
			} catch (SQLException e) {
				e.printStackTrace();
			}
		}
	}

	@Test
	public void DataComparisonTest() {

		try {
			compareRowWithExpectedData(25, "1N60000011", 67800);
		} catch (SQLException e) {
			e.printStackTrace();
		}
	}

	public void compareRowWithExpectedData(int pono, String expectedSupplierName, double expectedpoamount)
			throws SQLException {
		Connection con = null;
		try {
			// Establish the connection to the Oracle database
			con = DriverManager.getConnection(connectionUrl, user, password);

			// SQL query to fetch the row based on empId
			String sql = "SELECT PO_NO, SUPPLIER_ID ,AMOUNT FROM HQ_PO_HDR WHERE PO_NO = ?";

			try (PreparedStatement pstmt = con.prepareStatement(sql)) {
				pstmt.setInt(1, pono); // Set the empId parameter

				try (ResultSet rs = pstmt.executeQuery()) {
					if (rs.next()) {
						// Fetch actual data from the ResultSet
						int actualPOId = rs.getInt("PO_NO");
						String actualSupplierName = rs.getString("SUPPLIER_ID");
						double actualamount = rs.getDouble("AMOUNT");

						// Compare actual data with expected values
						boolean isPONOMatch = actualPOId == pono;
						boolean isNameMatch = actualSupplierName.equals(expectedSupplierName);
						boolean isSalaryMatch = actualamount == expectedpoamount;

						// Print comparison results
						if (isNameMatch && isSalaryMatch && isPONOMatch) {
							System.out.println("Row data matches expected values.");
						} else {
							System.out.println("Row data does not match expected values.");
							System.out.println("Expected: SUPPLIER_NAME = " + expectedSupplierName + ", POAMOUNT = "
									+ expectedpoamount + ",PO_ID =" + pono);
							System.out.println("ACTUAL: SUPPLIER_NAME = " + actualSupplierName + ", POAMOUNT = "
									+ actualamount + ",PO_ID =" + actualPOId);
						}
					} else {
						System.out.println("No row found with PO_NO = " + pono);
					}
				}
			}
		} finally {
			// Ensure the connection is closed
			if (con != null) {
				con.close();
			}
		}

	}

	@Test
	public void multipleRowsValidationTest() {

		try {
			// Expected data for multiple rows
			List<ExpectedPoHdrData> expectedDataList = Arrays.asList(
					new ExpectedPoHdrData(25, "1N60000011", 67800.0, Date.valueOf("2024-05-13")),
					new ExpectedPoHdrData(27, "1N60000011", 557.6, Date.valueOf("2024-05-15"))
			// new ExpectedPoHdrData(1003, "SUP789", 12000.00, Date.valueOf("2023-03-10"))
			);

			// Perform validation for multiple rows
			validateMultipleRows(expectedDataList);
		} catch (SQLException e) {
			e.printStackTrace();
		}
	}

	// Method to validate data for multiple rows
	public void validateMultipleRows(List<ExpectedPoHdrData> expectedDataList) throws SQLException {
		Connection con = null;
		try {
			// Establish connection to the Oracle database
			con = DriverManager.getConnection(connectionUrl, user, password);

			// Prepare SQL query to fetch data for multiple PO_NO values
			String query = "SELECT PO_NO, SUPPLIER_ID, AMOUNT, PO_DATE FROM HQ_PO_HDR WHERE PO_NO IN (25,27)";
			try (PreparedStatement pstmt = con.prepareStatement(query)) {

				// Execute the query and retrieve the result set
				try (ResultSet rs = pstmt.executeQuery()) {
					// Iterate over the expected data list and result set
					for (ExpectedPoHdrData expectedData : expectedDataList) {
						if (rs.next()) {
							// Fetch actual values from the result set
							int actualPoNo = rs.getInt("PO_NO");
							String actualSupplierId = rs.getString("SUPPLIER_ID");
							double actualAmount = rs.getDouble("AMOUNT");
							System.out.println(actualAmount);
							Date actualPoDate = rs.getDate("PO_DATE");
							System.out.println(actualPoDate);

							// Compare actual data with expected data for each row
							boolean isPoNoValid = actualPoNo == expectedData.getPoNo();
							boolean isSupplierIdValid = actualSupplierId.equals(expectedData.getSupplierId());
							boolean isAmountValid = Math.abs(actualAmount - expectedData.getAmount()) < 0.001; // Tolerance
																												// for
																												// floating-point
																												// numbers
							double a = Math.abs(actualAmount - expectedData.getAmount());
							System.out.println(a);
							boolean isPoDateValid = actualPoDate.equals(expectedData.getPoDate());

							// Log validation results for each row
							if (isPoNoValid && isSupplierIdValid && isAmountValid && isPoDateValid) {
								System.out.println("Data validation passed for PO_NO = " + expectedData.getPoNo());
							} else {
								System.out.println("Data validation failed for PO_NO = " + expectedData.getPoNo());
								System.out.println(
										"Expected: SUPPLIER_ID = " + expectedData.getSupplierId() + ", AMOUNT = "
												+ expectedData.getAmount() + ", PO_DATE = " + expectedData.getPoDate());
								System.out.println("Found: SUPPLIER_ID = " + actualSupplierId + ", AMOUNT = "
										+ actualAmount + ", PO_DATE = " + actualPoDate);
							}
						} else {
							System.out.println("No data found for PO_NO = " + expectedData.getPoNo());
						}
					}
				}
			}

		} finally {
			// Close the database connection
			if (con != null) {
				con.close();
			}
		}
	}

	// POJO to hold expected data for validation
	class ExpectedPoHdrData {
		private int poNo;
		private String supplierId;
		private double amount;
		private Date poDate;

		// Constructor
		public ExpectedPoHdrData(int poNo, String supplierId, double amount, Date poDate) {
			this.poNo = poNo;
			this.supplierId = supplierId;
			this.amount = amount;
			this.poDate = poDate;
		}

		// Getters
		public int getPoNo() {
			return poNo;
		}

		public String getSupplierId() {
			return supplierId;
		}

		public double getAmount() {
			return amount;
		}

		public Date getPoDate() {
			return poDate;
		}

	}

	@Test
	public void displayActiveSessions() {
		String query = "SELECT username, status, osuser FROM v$session WHERE status = 'ACTIVE'";

		try (Connection con = DriverManager.getConnection(connectionUrl, user, password);
				Statement stmt = con.createStatement();
				ResultSet rs = stmt.executeQuery(query)) {

			while (rs.next()) {
				String username = rs.getString("username");
				String status = rs.getString("status");
				String osuser = rs.getString("osuser");
				System.out.println("User: " + username + ", Status: " + status + ", OS User: " + osuser);
			}

		} catch (SQLException e) {
			e.printStackTrace();
		}
	}

	@Test
	public void ResourceUtilization() {
		try (Connection con = DriverManager.getConnection(connectionUrl, user, password);
				Statement stmt = con.createStatement()) {

			// Query tablespace usage
			String query = "SELECT tablespace_name, used_space, tablespace_size FROM dba_tablespace_usage_metrics";
			ResultSet rs = stmt.executeQuery(query);

			while (rs.next()) {
				String tablespaceName = rs.getString("tablespace_name");
				long usedSpace = rs.getLong("used_space");
				long tablespaceSize = rs.getLong("tablespace_size");
				System.out.println("Tablespace: " + tablespaceName + ", Used Space: " + usedSpace + " MB, Total Size: "
						+ tablespaceSize + " MB");
			}
		} catch (SQLException e) {
			e.printStackTrace();
		}
	}

	@Test
	public void BackupStatusCheck() {

		try (Connection con = DriverManager.getConnection(connectionUrl, user, password);
				Statement stmt = con.createStatement()) {

			// Query backup status
			String query = "SELECT BACKUP_TYPE,START_TIME, COMPLETION_TIME, ELAPSED_SECONDS " + "FROM V$BACKUP_SET "
					+ "ORDER BY START_TIME DESC";
			ResultSet rs = stmt.executeQuery(query);

			while (rs.next()) {
				String backupType = rs.getString("BACKUP_TYPE");

				String startTime = rs.getString("START_TIME");
				String completionTime = rs.getString("COMPLETION_TIME");
				double elapsedSeconds = rs.getDouble("ELAPSED_SECONDS");

				System.out.println("Backup Type: " + backupType +

						", Start Time: " + startTime + ", Completion Time: " + completionTime + ", Elapsed Time: "
						+ elapsedSeconds + " seconds");
			}
		} catch (SQLException e) {
			e.printStackTrace();
		}
	}

	@Test
	public void performPerformanceTest() {
		Connection con = null;
		Statement stmt = null;
		ResultSet rs = null;
		long startTime, endTime;
		String tableName = "HQ_ITEMMASTER"; // Update table name to HQ_ITEMMASTER

		try {
			// 1. Establish the connection
			con = DriverManager.getConnection(connectionUrl, user, password);

			// 2. Measure the performance of SELECT query
			String selectQuery = "SELECT COUNT(*) FROM " + tableName;
			startTime = System.currentTimeMillis();
			stmt = con.createStatement();
			rs = stmt.executeQuery(selectQuery);
			if (rs.next()) {
				System.out.println("Total rows: " + rs.getInt(1));
			}
			endTime = System.currentTimeMillis();
			System.out.println("SELECT query execution time: " + (endTime - startTime) + " ms");
			rs.close();

			// 3. Measure the performance of INSERT query
			String insertQuery = "INSERT INTO HQ_ITEMMASTER ( "
					+ "HQ_ITEM_CODE, MAIN_CAT_CODE, STATUS, TRANSACTION_ID, FEATURED, CRT_BY, CRT_DT_TIME, "
					+ "HQ_MFR_CODE, MIGM_GENERIC_CODE, ITEM_NAME, ITEM_PRODUCT_TYPE, MIH_GST_CODE, MAIN_DIST_CODE, "
					+ "ITEM_INCLUSIVETAX, ITEM_PACKING, ITEM_ITEM_PER_UNIT, BE_CONF, PREPARED "
					+ ") VALUES (?, ?, ?, ?, ?, ?, SYSTIMESTAMP, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";

			PreparedStatement pstmt = con.prepareStatement(insertQuery);
			pstmt.setInt(1, 5645); // HQ_ITEM_CODE
			pstmt.setInt(2, 3); // MAIN_CAT_CODE
			pstmt.setString(3, "ACTIVE"); // STATUS
			pstmt.setInt(4, 1); // TRANSACTION_ID
			pstmt.setInt(5, 0); // FEATURED
			pstmt.setString(6, "Autouser"); // CRT_BY
			pstmt.setString(7, "1N5"); // HQ_MFR_CODE
			pstmt.setInt(8, -1); // MIGM_GENERIC_CODE
			pstmt.setString(9, "CHOCO MILK TOES GRAPES"); // ITEM_NAME
			pstmt.setString(10, "1"); // ITEM_PRODUCT_TYPE
			pstmt.setInt(11, 5003); // MIH_GST_CODE
			pstmt.setString(12, "1N60000011"); // MAIN_DIST_CODE
			pstmt.setString(13, "Y"); // ITEM_INCLUSIVETAX
			pstmt.setString(14, "1"); // ITEM_PACKING
			pstmt.setInt(15, 1); // ITEM_ITEM_PER_UNIT
			pstmt.setString(16, "N"); // BE_CONF
			pstmt.setString(17, "T"); // PREPARED

			startTime = System.currentTimeMillis();
			pstmt.executeUpdate();
			endTime = System.currentTimeMillis();
			System.out.println("INSERT query execution time: " + (endTime - startTime) + " ms");

			// 4. Measure the performance of UPDATE query
			String updateQuery = "UPDATE HQ_ITEMMASTER SET ITEM_NAME = ? WHERE HQ_ITEM_CODE = ?";
			pstmt = con.prepareStatement(updateQuery);
			pstmt.setString(1, "UPDATED CHOCO MILK GRAPES"); // New ITEM_NAME
			pstmt.setInt(2, 5645); // New STATUS

			startTime = System.currentTimeMillis();
			pstmt.executeUpdate();
			endTime = System.currentTimeMillis();
			System.out.println("UPDATE query execution time: " + (endTime - startTime) + " ms");

			// 5. Measure the performance of DELETE query
			String deleteQuery = "DELETE FROM HQ_ITEMMASTER WHERE HQ_ITEM_CODE = ?";
			pstmt = con.prepareStatement(deleteQuery);
			pstmt.setInt(1, 5645); // HQ_ITEM_CODE

			startTime = System.currentTimeMillis();
			pstmt.executeUpdate();
			endTime = System.currentTimeMillis();
			System.out.println("DELETE query execution time: " + (endTime - startTime) + " ms");

		} catch (SQLException e) {
			e.printStackTrace();
		} finally {
			// 6. Close resources
			try {
				if (rs != null)
					rs.close();
				if (stmt != null)
					stmt.close();
				if (con != null)
					con.close();
			} catch (SQLException e) {
				e.printStackTrace();
			}
		}
	}

	@Test
	public void performBatchUpdateAndFetchTest() {
		Connection con = null;
		PreparedStatement pstmt = null;
		Statement stmt = null;
		ResultSet rs = null;
		long startTime, endTime;
		int batchSize = 1000; // Adjust the batch size as needed
		int totalRows = 5630; // Total number of rows to update

		try {
			// 1. Establish the connection
			con = DriverManager.getConnection(connectionUrl, user, password);
			con.setAutoCommit(false); // Disable auto-commit for batch processing

			// 2. Create a prepared statement for the batch update
			String updateQuery = "UPDATE HQ_ITEMMASTER SET MIH_GST_CODE = ? WHERE HQ_ITEM_CODE = ?";
			pstmt = con.prepareStatement(updateQuery);

			// 3. Start measuring time
			startTime = System.currentTimeMillis();

			// 4. Add rows to the batch
			for (int i = 1; i <= totalRows; i++) {
				pstmt.setInt(1, 5003); // Update GST code
				pstmt.setInt(2, i); // Assuming HQ_ITEM_CODE is an integer
				pstmt.addBatch();

				// Execute the batch every `batchSize` rows
				if (i % batchSize == 0) {
					pstmt.executeBatch();
					con.commit();
				}
			}

			// Execute remaining rows if any
			pstmt.executeBatch();
			con.commit();

			// 5. End measuring time
			endTime = System.currentTimeMillis();
			System.out.println("Batch update execution time: " + (endTime - startTime) + " ms");

			// 6. Fetch all rows from HQ_ITEMMASTER after update
			String selectQuery = "SELECT HQ_ITEM_CODE, MIH_GST_CODE, ITEM_NAME FROM HQ_ITEMMASTER";
			stmt = con.createStatement();
			rs = stmt.executeQuery(selectQuery);

			// 7. Print the result set
			System.out.println("Updated rows in HQ_ITEMMASTER:");
			while (rs.next()) {
				int itemCode = rs.getInt("HQ_ITEM_CODE");
				int gstCode = rs.getInt("MIH_GST_CODE");
				String itemName = rs.getString("ITEM_NAME");

				System.out.println("Item Code: " + itemCode + ", GST Code: " + gstCode + ", Item Name: " + itemName);
			}

		} catch (SQLException e) {
			e.printStackTrace();
			try {
				if (con != null)
					con.rollback(); // Rollback in case of error
			} catch (SQLException ex) {
				ex.printStackTrace();
			}
		} finally {
			// 8. Close resources
			try {
				if (rs != null)
					rs.close();
				if (stmt != null)
					stmt.close();
				if (pstmt != null)
					pstmt.close();
				if (con != null)
					con.close();
			} catch (SQLException e) {
				e.printStackTrace();
			}
		}
	}

	@Test
	public void performBatchUpdateAndFetchTesT1() {
		Connection con = null;
		PreparedStatement pstmt = null;
		Statement stmt = null;
		ResultSet rs = null;
		long startTime, endTime;
		int batchSize = 1000; // Adjust the batch size as needed
		int totalRows = 5630; // Total number of rows to update

		try {
			// 1. Establish the connection
			con = DriverManager.getConnection(connectionUrl, user, password);
			con.setAutoCommit(false); // Disable auto-commit for batch processing

			// 2. Create a prepared statement for the batch update
			String updateQuery = "UPDATE HQ_ITEMMASTER SET MIH_GST_CODE = ? WHERE HQ_ITEM_CODE = ?";
			pstmt = con.prepareStatement(updateQuery);

			// 3. Start measuring time
			startTime = System.currentTimeMillis();

			// 4. Add rows to the batch
			for (int i = 1; i <= totalRows; i++) {
				pstmt.setInt(1, 5003); // Update GST code
				pstmt.setInt(2, i); // Assuming HQ_ITEM_CODE is an integer
				pstmt.addBatch();

				// Execute the batch every `batchSize` rows
				if (i % batchSize == 0) {
					pstmt.executeBatch();
					con.commit();
				}
			}

			// Execute remaining rows if any
			pstmt.executeBatch();
			con.commit();

			// 5. End measuring time
			endTime = System.currentTimeMillis();
			System.out.println("Batch update execution time: " + (endTime - startTime) + " ms");

			// 6. Fetch all rows from HQ_ITEMMASTER after update
			String selectQuery = "SELECT HQ_ITEM_CODE, MIH_GST_CODE, ITEM_NAME FROM HQ_ITEMMASTER";
			stmt = con.createStatement();

			// Set fetch size to handle large results

			rs = stmt.executeQuery(selectQuery);

			// 7. Write the result set to a file
			try (PrintWriter writer = new PrintWriter(new FileWriter(
					"C:\\Users\\akilan-18633\\Desktop\\WorkSpace\\TESTAUTOMATION\\data\\rsdatawrite.txt"))) {
				System.out.println("Fetching and writing rows to output.txt...");
				while (rs.next()) {
					int itemCode = rs.getInt("HQ_ITEM_CODE");
					int gstCode = rs.getInt("MIH_GST_CODE");
					String itemName = rs.getString("ITEM_NAME");

					writer.println("Item Code: " + itemCode + ", GST Code: " + gstCode + ", Item Name: " + itemName);
				}
			} catch (IOException e) {
				e.printStackTrace();
			}

		} catch (SQLException e) {
			e.printStackTrace();
			try {
				if (con != null)
					con.rollback(); // Rollback in case of error
			} catch (SQLException ex) {
				ex.printStackTrace();
			}
		} finally {
			// 8. Close resources
			try {
				if (rs != null)
					rs.close();
				if (stmt != null)
					stmt.close();
				if (pstmt != null)
					pstmt.close();
				if (con != null)
					con.close();
			} catch (SQLException e) {
				e.printStackTrace();
			}
		}
	}

	@Test
	public void batchInsertTest() {
		try (Connection conn = DriverManager.getConnection(connectionUrl, user, password)) {
			conn.setAutoCommit(false);

			String sql = "INSERT INTO HQ_ITEMMASTER (HQ_ITEM_CODE, MAIN_CAT_CODE, STATUS, TRANSACTION_ID, FEATURED, CRT_BY, CRT_DT_TIME, HQ_MFR_CODE, MIGM_GENERIC_CODE, ITEM_NAME, ITEM_PRODUCT_TYPE, MIH_GST_CODE, MAIN_DIST_CODE, ITEM_INCLUSIVETAX, ITEM_PACKING, ITEM_ITEM_PER_UNIT, BE_CONF, PREPARED) "
					+ "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";

			try (PreparedStatement pstmt = conn.prepareStatement(sql)) {

				long startTime = System.nanoTime(); // Start timing
				int batchSize = 1000; // Set the batch size
				int totalRecords = 10000; // Set the total number of records
				int recordStart = 5630; // Set the starting record ID
				int batchCount = 0; // Track the batch count

				for (int i = recordStart; i <= totalRecords; i++) {
					pstmt.setInt(1, i); // HQ_ITEM_CODE
					pstmt.setInt(2, 3); // MAIN_CAT_CODE
					pstmt.setString(3, "ACTIVE"); // STATUS
					pstmt.setInt(4, 1); // TRANSACTION_ID
					pstmt.setInt(5, 0); // FEATURED
					pstmt.setString(6, "Autosuser"); // CRT_BY
					pstmt.setTimestamp(7, new Timestamp(System.currentTimeMillis())); // CRT_DT_TIME
					pstmt.setString(8, "1N5"); // HQ_MFR_CODE
					pstmt.setInt(9, -1); // MIGM_GENERIC_CODE
					pstmt.setString(10, "CHOCO MILK GRAPES" + i); // ITEM_NAME
					pstmt.setString(11, "1"); // ITEM_PRODUCT_TYPE
					pstmt.setInt(12, 5003); // MIH_GST_CODE
					pstmt.setString(13, "1N60000011"); // MAIN_DIST_CODE
					pstmt.setString(14, "Y"); // ITEM_INCLUSIVETAX
					pstmt.setInt(15, 1); // ITEM_PACKING
					pstmt.setInt(16, 1); // ITEM_ITEM_PER_UNIT
					pstmt.setString(17, "N"); // BE_CONF
					pstmt.setString(18, "T"); // PREPARED

					pstmt.addBatch();
					batchCount++;

					// Execute the batch after every 1000 rows
					if (batchCount == batchSize) {
						pstmt.executeBatch();
						conn.commit(); // Commit after executing the batch
						batchCount = 0; // Reset the batch counter
					}
				}

				// Execute any remaining records that didn't fill a full batch
				if (batchCount > 0) {
					pstmt.executeBatch();
					conn.commit();
				}

				long endTime = System.nanoTime(); // End timing

				// Calculate and print the time taken for the batch insert
				long duration = (endTime - startTime) / 1_000_000; // Convert to milliseconds
				System.out.println("Batch insert completed in " + duration + " ms");

			} catch (Exception e) {
				conn.rollback(); // Rollback in case of error
				e.printStackTrace();
			}

		} catch (Exception e) {
			e.printStackTrace();
		}

	}

	@Test
	public void PerformanceTest() throws InterruptedException {
		final int THREAD_COUNT = 2;
		final int ROWS_PER_THREAD = 1000;
		ExecutorService executor = Executors.newFixedThreadPool(THREAD_COUNT);

		long startTime = System.nanoTime(); // Start timing

		for (int i = 0; i < THREAD_COUNT; i++) {
			int startId = i * ROWS_PER_THREAD + 1;
			int endId = (i + 1) * ROWS_PER_THREAD;
			executor.submit(new DatabaseTask(startId, endId)); // 1,1000
		}

		executor.shutdown();
		executor.awaitTermination(1, TimeUnit.HOURS);

		long endTime = System.nanoTime(); // End timing
		long duration = (endTime - startTime) / 1_000_000; // Convert to milliseconds
		System.out.println("Performance test completed in " + duration + " ms");
	}

	class DatabaseTask implements Runnable {
		private int startId;
		private int endId;

		public DatabaseTask(int startId, int endId) {
			this.startId = startId;
			this.endId = endId;
		}

		@Override
		public void run() {
			System.out.println("Thread " + Thread.currentThread().getName() + " starting. Processing IDs from "
					+ startId + " to " + endId);

			try (Connection conn = DriverManager.getConnection(connectionUrl, user, password)) {
				conn.setAutoCommit(false);
				String sql = "INSERT INTO hq_hsn_mast (HHM_HSN_CODE, HHM_GST_CODE, HHM_HSN_DESC, HHM_HSN_STATUS, CRT_BY, CRT_DT_TIME) "
						+ "VALUES (?, ?, ?, ?, ?, ?)";

				try (PreparedStatement pstmt = conn.prepareStatement(sql)) {
					for (int i = startId; i <= endId; i++) {
						pstmt.setString(1, "100" + i); // HHM_HSN_CODE
						pstmt.setInt(2, 5000 + i); // HHM_GST_CODE
						pstmt.setString(3, "Goods description " + i); // HHM_HSN_DESC
						pstmt.setInt(4, 1); // HHM_HSN_STATUS
						pstmt.setString(5, "Autouser"); // CRT_BY
						pstmt.setTimestamp(6, new Timestamp(System.currentTimeMillis())); // CRT_DT_TIME
						pstmt.addBatch();
					}
					pstmt.executeBatch(); // Execute the batch
					conn.commit(); // Commit the transaction
				}
			} catch (SQLException e) {
				e.printStackTrace();
			}

			System.out.println("Thread " + Thread.currentThread().getName() + " finished. Processed IDs from " + startId
					+ " to " + endId);
		}
	}

	@Test
	public void performTransactionManagement() {
		Connection conn = null;
		PreparedStatement insertStmt = null;
		PreparedStatement updateStmt = null;
		PreparedStatement deleteStmt = null;

		try {
			// Establish connection
			conn = DriverManager.getConnection(connectionUrl, user, password);
			conn.setAutoCommit(false); // Disable auto-commit

			// Prepare statements
			String insertSql = "INSERT INTO hq_hsn_mast (HHM_HSN_CODE, HHM_GST_CODE, HHM_HSN_DESC, HHM_HSN_STATUS, CRT_BY, CRT_DT_TIME) "
					+ "VALUES (?, ?, ?, ?, ?, ?)";
			insertStmt = conn.prepareStatement(insertSql);
			insertStmt.setString(1, "1001");
			insertStmt.setInt(2, 5001);
			insertStmt.setString(3, "Goods description");
			insertStmt.setInt(4, 1);
			insertStmt.setString(5, "Autouser");
			insertStmt.setTimestamp(6, new Timestamp(System.currentTimeMillis()));
			insertStmt.executeUpdate();

			// Prepare update statement
			String updateSql = "UPDATE hq_hsn_mast SET HHM_HSN_DESC = ? WHERE HHM_HSN_CODE = ?";
			updateStmt = conn.prepareStatement(updateSql);
			updateStmt.setString(1, "Updated description");
			updateStmt.setString(2, "1001");
			updateStmt.executeUpdate();

			// Prepare delete statement
			String deleteSql = "DELETE FROM hq_hsn_mast WHERE HHM_HSN_CODE = ?";
			deleteStmt = conn.prepareStatement(deleteSql);
			deleteStmt.setString(1, "1001");
			deleteStmt.executeUpdate();

			// Commit transaction
			conn.commit();
			System.out.println("Transaction committed successfully.");

		} catch (SQLException e) {
			// Rollback in case of an error
			try {
				if (conn != null) {
					conn.rollback();
					System.out.println("Transaction rolled back due to an error: " + e.getMessage());
				}
			} catch (SQLException rollbackEx) {
				rollbackEx.printStackTrace();
			}
		} finally {
			// Clean up resources
			try {
				if (deleteStmt != null)
					deleteStmt.close();
				if (updateStmt != null)
					updateStmt.close();
				if (insertStmt != null)
					insertStmt.close();
				if (conn != null)
					conn.close();
			} catch (SQLException closeEx) {
				closeEx.printStackTrace();
			}
		}
	}

	@Test
	public void savePointTransaction() {
		try (Connection conn = DriverManager.getConnection(connectionUrl, user, password)) {
			conn.setAutoCommit(false); // Disable auto-commit for transaction management

			Savepoint savepoint = null;

			try {
				// Step 1: Insert a record
				String insertSql = "INSERT INTO hq_hsn_mast (HHM_HSN_CODE, HHM_GST_CODE, HHM_HSN_DESC, HHM_HSN_STATUS, CRT_BY, CRT_DT_TIME) "
						+ "VALUES (?, ?, ?, ?, ?, ?)";
				try (PreparedStatement pstmt = conn.prepareStatement(insertSql)) {
					pstmt.setString(1, "1");
					pstmt.setInt(2, 5001);
					pstmt.setString(3, "Goods description");
					pstmt.setInt(4, 1);
					pstmt.setString(5, "Autouser");
					pstmt.setTimestamp(6, new Timestamp(System.currentTimeMillis()));
					pstmt.executeUpdate();
				}

				// Step 2: Set a savepoint
				savepoint = conn.setSavepoint("Savepoint1");

				// Step 3: Update the record
				String updateSql = "UPDATE hq_hsn_mast SET HHM_HSN_DESC = ? WHERE HHM_HSN_CODE = ?";
				try (PreparedStatement pstmt = conn.prepareStatement(updateSql)) {
					pstmt.setString(1, "Test");
					pstmt.setInt(2, 1);
					pstmt.executeUpdate();

				}

				// Step 4: Commit the transaction if everything is fine
				conn.commit();
				System.out.println("Transaction committed successfully.");

			} catch (SQLException e) {
				// Rollback to the savepoint if an error occurs
				if (savepoint != null) {
					conn.rollback(savepoint);
					System.out.println("Rolled back to savepoint due to an error: " + e.getMessage());
				}
				// Optionally, rollback the entire transaction
				conn.rollback();
				System.out.println("Transaction rolled back completely due to an error.");
			}

		} catch (SQLException e) {
			e.printStackTrace();
		}
	}

	@Test
	public void ConcurrencyTest() throws InterruptedException {

		int THREAD_COUNT = 5;
		ExecutorService executor = Executors.newFixedThreadPool(THREAD_COUNT);

		for (int i = 0; i < THREAD_COUNT; i++) {
			executor.submit(new DatabaseThreadTask(i));
		}

		executor.shutdown();
		executor.awaitTermination(1, TimeUnit.HOURS);
	}

	class DatabaseThreadTask implements Runnable {
		private int threadId;

		public DatabaseThreadTask(int threadId) {
			this.threadId = threadId;
		}

		@Override
		public void run() {
			System.out.println("Thread " + threadId + " starting.");

			try (Connection conn = DriverManager.getConnection(connectionUrl, user, password)) {
				conn.setAutoCommit(false);

				// Insert a new record
				String insertSql = "INSERT INTO hq_hsn_mast (HHM_HSN_CODE, HHM_GST_CODE, HHM_HSN_DESC, HHM_HSN_STATUS, CRT_BY, CRT_DT_TIME) "
						+ "VALUES (?, ?, ?, ?, ?, SYSTIMESTAMP)";
				try (PreparedStatement pstmt = conn.prepareStatement(insertSql)) {
					pstmt.setString(1, "HSN" + threadId); // HHM_HSN_CODE
					pstmt.setInt(2, 5000 + threadId); // HHM_GST_CODE
					pstmt.setString(3, "Description " + threadId); // HHM_HSN_DESC
					pstmt.setInt(4, 1); // HHM_HSN_STATUS
					pstmt.setString(5, "Autouser"); // CRT_BY

					pstmt.executeUpdate();
				}

				// Simulate delay
				Thread.sleep(3000);

				// Update an existing record
				String updateSql = "UPDATE hq_hsn_mast SET HHM_HSN_DESC = ? WHERE HHM_HSN_CODE = ?";
				try (PreparedStatement pstmt = conn.prepareStatement(updateSql)) {
					pstmt.setString(1, "Updated Description " + threadId); // New description
					pstmt.setString(2, "HSN" + threadId); // HHM_HSN_CODE to match the inserted record

					pstmt.executeUpdate();
				}

				conn.commit();
				System.out.println("Thread " + threadId + " committed successfully.");
			} catch (SQLException | InterruptedException e) {
				e.printStackTrace();
			}
		}

	}

	@Test
	public void deadlocktest() throws InterruptedException {

		final int THREAD_COUNT = 2;
		ExecutorService executor = Executors.newFixedThreadPool(THREAD_COUNT);

		// Submit tasks for insertion and updating
		executor.submit(new InsertTask());
		executor.submit(new UpdateTask());

		executor.shutdown();
		executor.awaitTermination(1, TimeUnit.HOURS);
	}

	class InsertTask implements Runnable {
		@Override
		public void run() {
			System.out.println("InsertTask starting.");

			try (Connection conn = DriverManager.getConnection(connectionUrl, user, password)) {
				conn.setAutoCommit(false);

				String insertSql = "INSERT INTO hq_hsn_mast (HHM_HSN_CODE, HHM_GST_CODE, HHM_HSN_DESC, HHM_HSN_STATUS, CRT_BY, CRT_DT_TIME) "
						+ "VALUES (?, ?, ?, ?, ?, SYSTIMESTAMP)";

				try (PreparedStatement pstmtInsert = conn.prepareStatement(insertSql)) {
					pstmtInsert.setString(1, "1001");
					pstmtInsert.setInt(2, 5001);
					pstmtInsert.setString(3, "Goods description");
					pstmtInsert.setInt(4, 1);
					pstmtInsert.setString(5, "Autouser");

					pstmtInsert.executeUpdate();
					conn.commit();

					System.out.println("InsertTask committed successfully.");
				}
			} catch (SQLException e) {
				e.printStackTrace();
			}
		}
	}

	class UpdateTask implements Runnable {
		@Override
		public void run() {
			System.out.println("UpdateTask starting.");

			try (Connection conn = DriverManager.getConnection(connectionUrl, user, password)) {
				conn.setAutoCommit(false);

				String updateSql = "UPDATE hq_hsn_mast SET HHM_HSN_DESC = ? WHERE HHM_HSN_CODE = ?";

				try (PreparedStatement pstmtUpdate = conn.prepareStatement(updateSql)) {
					// Wait to ensure InsertTask has time to execute
					Thread.sleep(1000);

					pstmtUpdate.setString(1, "Updated description by UpdateTask");
					pstmtUpdate.setString(2, "1001");

					pstmtUpdate.executeUpdate();
					conn.commit();

					System.out.println("UpdateTask committed successfully.");
				}
			} catch (SQLException | InterruptedException e) {
				e.printStackTrace();
			}
		}

	}

	@Test
	public void DeadlockTest1() throws InterruptedException {
		final int THREAD_COUNT = 2;
		ExecutorService executor = Executors.newFixedThreadPool(THREAD_COUNT);

		for (int i = 0; i < THREAD_COUNT; i++) {
			executor.submit(new DeadlockTask(i));
		}

		executor.shutdown();
		executor.awaitTermination(1, TimeUnit.HOURS);
	}

	class DeadlockTask implements Runnable {
		private int threadId;

		public DeadlockTask(int threadId) {
			this.threadId = threadId;
		}

		@Override
		public void run() {
			System.out.println("Thread " + threadId + " starting.");

			try (Connection conn = DriverManager.getConnection(connectionUrl, user, password)) {
				conn.setAutoCommit(false);

				if (threadId == 0) {
					// Thread 0 inserts and updates in this order
					String insertSql = "INSERT INTO hq_hsn_mast (HHM_HSN_CODE, HHM_GST_CODE, HHM_HSN_DESC, HHM_HSN_STATUS, CRT_BY, CRT_DT_TIME) "
							+ "VALUES (?, ?, ?, ?, ?, SYSTIMESTAMP)";
					String updateSql = "UPDATE hq_hsn_mast SET HHM_HSN_DESC = ? WHERE HHM_HSN_CODE = ?";

					try (PreparedStatement pstmtInsert = conn.prepareStatement(insertSql);
							PreparedStatement pstmtUpdate = conn.prepareStatement(updateSql)) {

						pstmtInsert.setString(1, "1001");
						pstmtInsert.setInt(2, 5001);
						pstmtInsert.setString(3, "Goods description");
						pstmtInsert.setInt(4, 1);
						pstmtInsert.setString(5, "Autouser");

						pstmtInsert.executeUpdate();
						// Simulate delay
						Thread.sleep(1000);

						pstmtUpdate.setString(1, "Updated description by Thread " + threadId);
						pstmtUpdate.setString(2, "1001");

						pstmtUpdate.executeUpdate();
					}
				} else {
					// Thread 1 inserts and updates in the opposite order
					String insertSql = "INSERT INTO hq_hsn_mast (HHM_HSN_CODE, HHM_GST_CODE, HHM_HSN_DESC, HHM_HSN_STATUS, CRT_BY, CRT_DT_TIME) "
							+ "VALUES (?, ?, ?, ?, ?, SYSTIMESTAMP)";
					String updateSql = "UPDATE hq_hsn_mast SET HHM_HSN_DESC = ? WHERE HHM_HSN_CODE = ?";

					try (PreparedStatement pstmtInsert = conn.prepareStatement(insertSql);
							PreparedStatement pstmtUpdate = conn.prepareStatement(updateSql)) {

						pstmtInsert.setString(1, "1002");
						pstmtInsert.setInt(2, 5002);
						pstmtInsert.setString(3, "Goods description");
						pstmtInsert.setInt(4, 1);
						pstmtInsert.setString(5, "Autouser");

						pstmtInsert.executeUpdate();
						// Simulate delay
						Thread.sleep(1000);

						pstmtUpdate.setString(1, "Updated description by Thread " + threadId);
						pstmtUpdate.setString(2, "1002");

						pstmtUpdate.executeUpdate();
					}
				}

				conn.commit();
				System.out.println("Thread " + threadId + " committed successfully.");
			} catch (SQLException | InterruptedException e) {
				e.printStackTrace();
			}
		}

	}

	@Test
	public void SQLSetOperatorsTest() {

		try (Connection conn = DriverManager.getConnection(connectionUrl, user, password)) {
			// Create a Statement object
			Statement stmt = conn.createStatement();

			// UNION Operator
			System.out.println("----- UNION Result -----");
			String unionSQL = "SELECT po_no FROM hq_po_hdr " + "UNION " + "SELECT po_no FROM hq_cp_hdr";
			executeAndPrintResults(stmt, unionSQL);

			// UNION ALL Operator
			System.out.println("----- UNION ALL Result -----");
			String unionAllSQL = "SELECT po_no FROM hq_po_hdr " + "UNION ALL " + "SELECT po_no FROM hq_cp_hdr";
			executeAndPrintResults(stmt, unionAllSQL);

			// INTERSECT Operator
			System.out.println("----- INTERSECT Result -----");
			String intersectSQL = "SELECT po_no FROM hq_po_hdr " + "INTERSECT " + "SELECT po_no FROM hq_cp_hdr";
			executeAndPrintResults(stmt, intersectSQL);

			// MINUS Operator
			System.out.println("----- MINUS Result -----");
			String minusSQL = "SELECT po_no FROM hq_po_hdr " + "MINUS " + "SELECT po_no FROM hq_cp_hdr";
			executeAndPrintResults(stmt, minusSQL);

			// INTERSECT with specific conditions and ordering
			System.out.println("----- INTERSECT with conditions Result -----");
			String intersectWithConditionSQL = "SELECT po_no FROM hq_po_hdr WHERE STATUS = 'PLACED' AND PO_NO = 87 "
					+ "INTERSECT " + "SELECT po_no FROM hq_cp_hdr WHERE STATUS = 'PO' AND PO_NO = 87 "
					+ "ORDER BY po_no DESC";
			executeAndPrintResults(stmt, intersectWithConditionSQL);

		} catch (SQLException e) {
			e.printStackTrace();
		}
	}

	// Method to execute and print the results of a SQL query
	private static void executeAndPrintResults(Statement stmt, String sql) throws SQLException {
		ResultSet rs = stmt.executeQuery(sql);
		while (rs.next()) {
			int poNo = rs.getInt("po_no");
			System.out.println("PO No: " + poNo);
		}
	}

	@Test
	public void JdbcFileQueryExecutor() {

		final String SQL_FILE_PATH = "C:\\Users\\akilan-18633\\Desktop\\WorkSpace\\TESTAUTOMATION\\data\\queries.sql";
		try {
			// Load the JDBC driver (Oracle example)
			Class.forName("oracle.jdbc.driver.OracleDriver");

			// Establish a database connection
			try (Connection conn = DriverManager.getConnection(connectionUrl, user, password)) {
				// Read SQL queries from the file
				String sqlQueries = readSqlFromFile(SQL_FILE_PATH);
				System.out.println(sqlQueries);

				// Execute the SQL queries
				executeSqlQueries(conn, sqlQueries);
			}
		} catch (ClassNotFoundException | SQLException | IOException e) {
			e.printStackTrace();
		}
	}

	private static String readSqlFromFile(String filePath) throws IOException {
		StringBuilder sqlBuilder = new StringBuilder();
		try (BufferedReader reader = new BufferedReader(new FileReader(filePath))) {
			String line;
			while ((line = reader.readLine()) != null) {
				sqlBuilder.append(line).append("\n");
			}
		}
		return sqlBuilder.toString();
	}

	private static void executeSqlQueries(Connection conn, String sqlQueries) throws SQLException {
		try (Statement stmt = conn.createStatement()) {
			// Split the queries by semicolon
			String[] queries = sqlQueries.split(";");
			for (String query : queries) {
				System.out.println("The Query :" + query);
				if (!query.trim().isEmpty()) {
					// Execute the query
					stmt.execute(query.trim());
					System.out.println("Executed: " + query.trim());
				}
			}
		}

	}

	@Test
	public void jdbcqueryexecutor1() {

		final String SQL_FILE_PATH = "C:\\Users\\akilan-18633\\Desktop\\WorkSpace\\TESTAUTOMATION\\data\\queries1.sql";
		try {
			// Load the JDBC driver (Oracle example)
			Class.forName("oracle.jdbc.driver.OracleDriver");

			// Establish a database connection
			try (Connection conn = DriverManager.getConnection(connectionUrl, user, password)) {
				// Read SQL queries from the file
				String sqlQueries = readSqlFromFilePath(SQL_FILE_PATH);

				// Execute the SQL queries
				executeSqlQueries(conn, sqlQueries);
			}
		} catch (ClassNotFoundException | SQLException | IOException e) {
			e.printStackTrace();
		}
	}

	private String readSqlFromFilePath(String filePath) throws IOException {
		// Read all bytes from the file and convert to String
		byte[] bytes = Files.readAllBytes(Paths.get(filePath));
		return new String(bytes);
	}

	@Test
	public void JdbcLogWriterExample() {
		RESULT_FILE_PATH = "C:\\Users\\akilan-18633\\Desktop\\WorkSpace\\TESTAUTOMATION\\data\\logqueriesresponsewrite.txt";

		try {
			// Load the JDBC driver (Oracle example)
			Class.forName("oracle.jdbc.driver.OracleDriver");

			// Establish a database connection
			try (Connection conn = DriverManager.getConnection(connectionUrl, user, password)) {
				logToFile("Connection established successfully");

				// Updated SQL query for HQ_ITEMMASTER insertion
				String sql = "INSERT INTO HQ_ITEMMASTER ("
						+ "HQ_ITEM_CODE, MAIN_CAT_CODE, STATUS, TRANSACTION_ID, FEATURED, "
						+ "CRT_BY, CRT_DT_TIME, HQ_MFR_CODE, MIGM_GENERIC_CODE, ITEM_NAME, "
						+ "ITEM_PRODUCT_TYPE, MIH_GST_CODE, MAIN_DIST_CODE, ITEM_INCLUSIVETAX, "
						+ "ITEM_PACKING, ITEM_ITEM_PER_UNIT, BE_CONF, PREPARED) "
						+ "VALUES (?, ?, ?, ?, ?, ?, SYSTIMESTAMP, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";

				try (PreparedStatement pstmt = conn.prepareStatement(sql)) {
					// Setting parameters
					pstmt.setInt(1, 789317); // HQ_ITEM_CODE
					pstmt.setInt(2, 3); // MAIN_CAT_CODE
					pstmt.setString(3, "ACTIVE"); // STATUS
					pstmt.setInt(4, 1); // TRANSACTION_ID
					pstmt.setInt(5, 0); // FEATURED
					pstmt.setString(6, "Autosuser"); // CRT_BY
					pstmt.setString(7, "1N5"); // HQ_MFR_CODE
					pstmt.setInt(8, -1); // MIGM_GENERIC_CODE
					pstmt.setString(9, "APPLE MILK SHAKES"); // ITEM_NAME
					pstmt.setString(10, "1"); // ITEM_PRODUCT_TYPE
					pstmt.setInt(11, 5003); // MIH_GST_CODE
					pstmt.setString(12, "1N60000011"); // MAIN_DIST_CODE
					pstmt.setString(13, "Y"); // ITEM_INCLUSIVETAX
					pstmt.setString(14, "1"); // ITEM_PACKING
					pstmt.setInt(15, 1); // ITEM_ITEM_PER_UNIT
					pstmt.setString(16, "N"); // BE_CONF
					pstmt.setString(17, "T"); // PREPARED

					// Executing the query
					int rowsAffected = pstmt.executeUpdate();
					logToFile("Executed query: " + sql);
					logToFile("Rows affected: " + rowsAffected);
				}

			} catch (SQLException e) {
				logToFile("SQL Error: " + e.getMessage());
			}

		} catch (ClassNotFoundException e) {
			logToFile("JDBC Driver not found: " + e.getMessage());
		}
	}

	// Method to log information to a file
	private void logToFile(String message) {

		try (FileWriter fw = new FileWriter(RESULT_FILE_PATH, true); // 'true' for appending
				PrintWriter pw = new PrintWriter(fw)) {
			pw.println(message);
		} catch (IOException e) {
			System.err.println("Error writing log to file: " + e.getMessage());
		}
	}

	@Test
	public void JdbcResultWriterExample() {
		RESULT_FILE_PATH = "C:\\Users\\akilan-18633\\Desktop\\WorkSpace\\TESTAUTOMATION\\data\\queryResultsWriter.txt";
		try {
			// Load the JDBC driver
			Class.forName("oracle.jdbc.driver.OracleDriver");

			// Establish a database connection
			try (Connection conn = DriverManager.getConnection(connectionUrl, user, password)) {
				// Perform the insert operation
				insertIntoHQItemMaster(conn);

				// Fetch and log the query results
				logQueryResults(conn);
			}

		} catch (ClassNotFoundException | SQLException | IOException e) {
			e.printStackTrace();
		}
	}

	// Method to perform the insert operation
	private void insertIntoHQItemMaster(Connection conn) throws SQLException, IOException {

		// Insert query for HQ_ITEMMASTER
		String insertQuery = "INSERT INTO HQ_ITEMMASTER ("
				+ "HQ_ITEM_CODE, MAIN_CAT_CODE, STATUS, TRANSACTION_ID, FEATURED, CRT_BY, CRT_DT_TIME, "
				+ "HQ_MFR_CODE, MIGM_GENERIC_CODE, ITEM_NAME, ITEM_PRODUCT_TYPE, MIH_GST_CODE, "
				+ "MAIN_DIST_CODE, ITEM_INCLUSIVETAX, ITEM_PACKING, ITEM_ITEM_PER_UNIT, BE_CONF, PREPARED) "
				+ "VALUES (?, ?, ?, ?, ?, ?, SYSTIMESTAMP, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";

		try (PreparedStatement pstmt = conn.prepareStatement(insertQuery);
				FileWriter fw = new FileWriter(RESULT_FILE_PATH, true); // Append mode
				PrintWriter pw = new PrintWriter(fw)) {

			// Setting parameters
			pstmt.setInt(1, 8892317); // HQ_ITEM_CODE
			pstmt.setInt(2, 3); // MAIN_CAT_CODE
			pstmt.setString(3, "ACTIVE"); // STATUS
			pstmt.setInt(4, 1); // TRANSACTION_ID
			pstmt.setInt(5, 0); // FEATURED
			pstmt.setString(6, "Autosuser"); // CRT_BY
			pstmt.setString(7, "1N5"); // HQ_MFR_CODE
			pstmt.setInt(8, -1); // MIGM_GENERIC_CODE
			pstmt.setString(9, "CHOCO MILK GRAPES"); // ITEM_NAME
			pstmt.setString(10, "1"); // ITEM_PRODUCT_TYPE
			pstmt.setInt(11, 5003); // MIH_GST_CODE
			pstmt.setString(12, "1N60000011"); // MAIN_DIST_CODE
			pstmt.setString(13, "Y"); // ITEM_INCLUSIVETAX
			pstmt.setString(14, "1"); // ITEM_PACKING
			pstmt.setInt(15, 1); // ITEM_ITEM_PER_UNIT
			pstmt.setString(16, "N"); // BE_CONF
			pstmt.setString(17, "T"); // PREPARED

			// Execute insert
			int rowsAffected = pstmt.executeUpdate();

			// Log the insert operation
			pw.println("Executed Insert Query: " + insertQuery);
			pw.println("Rows affected: " + rowsAffected);
		}
	}

	private void logQueryResults(Connection conn) throws SQLException, IOException {
		// Query to fetch data from the HQ_ITEMMASTER table
		String query = "SELECT HQ_ITEM_CODE, MAIN_CAT_CODE, STATUS, TRANSACTION_ID, FEATURED, "
				+ "CRT_BY, CRT_DT_TIME, HQ_MFR_CODE, MIGM_GENERIC_CODE, ITEM_NAME, "
				+ "ITEM_PRODUCT_TYPE, MIH_GST_CODE, MAIN_DIST_CODE, ITEM_INCLUSIVETAX, "
				+ "ITEM_PACKING, ITEM_ITEM_PER_UNIT, BE_CONF, PREPARED " + "FROM HQ_ITEMMASTER";

		try (Statement stmt = conn.createStatement();
				ResultSet rs = stmt.executeQuery(query);
				FileWriter fw = new FileWriter(RESULT_FILE_PATH, true); // Append mode
				PrintWriter pw = new PrintWriter(fw)) {

			// Write column headers to the log file
			pw.println("\nHQ_ITEM_CODE | MAIN_CAT_CODE | STATUS | TRANSACTION_ID | FEATURED | CRT_BY | CRT_DT_TIME | "
					+ "HQ_MFR_CODE | MIGM_GENERIC_CODE | ITEM_NAME | ITEM_PRODUCT_TYPE | MIH_GST_CODE | "
					+ "MAIN_DIST_CODE | ITEM_INCLUSIVETAX | ITEM_PACKING | ITEM_ITEM_PER_UNIT | BE_CONF | PREPARED");
			pw.println(
					"---------------------------------------------------------------------------------------------------------");

			// Write each row of the result set to the file
			while (rs.next()) {
				int hqItemCode = rs.getInt("HQ_ITEM_CODE");
				int mainCatCode = rs.getInt("MAIN_CAT_CODE");
				String status = rs.getString("STATUS");
				int transactionId = rs.getInt("TRANSACTION_ID");
				String featured = rs.getString("FEATURED");
				String crtBy = rs.getString("CRT_BY");
				String crtDtTime = rs.getTimestamp("CRT_DT_TIME").toString();
				String hqMfrCode = rs.getString("HQ_MFR_CODE");
				int migmGenericCode = rs.getInt("MIGM_GENERIC_CODE");
				String itemName = rs.getString("ITEM_NAME");
				String itemProductType = rs.getString("ITEM_PRODUCT_TYPE");
				int mihGstCode = rs.getInt("MIH_GST_CODE");
				String mainDistCode = rs.getString("MAIN_DIST_CODE");
				String itemInclusiveTax = rs.getString("ITEM_INCLUSIVETAX");
				String itemPacking = rs.getString("ITEM_PACKING");
				int itemItemPerUnit = rs.getInt("ITEM_ITEM_PER_UNIT");
				String beConf = rs.getString("BE_CONF");
				String prepared = rs.getString("PREPARED");

				// Write the result set data to the log file
				pw.printf("%d | %d | %s | %d | %s | %s | %s | %s | %d | %s | %s | %d | %s | %s | %s | %d | %s | %s%n",
						hqItemCode, mainCatCode, status, transactionId, featured, crtBy, crtDtTime, hqMfrCode,
						migmGenericCode, itemName, itemProductType, mihGstCode, mainDistCode, itemInclusiveTax,
						itemPacking, itemItemPerUnit, beConf, prepared);
			}
		}
	}

	@Test
	public void DynamicColumnFetchExample() {

		RESULT_FILE_PATH = "C:\\Users\\akilan-18633\\Desktop\\WorkSpace\\TESTAUTOMATION\\data\\queryResultsWriterPost.txt";
		try {
			// Load the JDBC driver
			Class.forName("oracle.jdbc.driver.OracleDriver");

			// Establish a database connection
			try (Connection conn = DriverManager.getConnection(connectionUrl, user, password)) {
				// Fetch and log the query results
				logQueryResults(conn, "hq_itemmaster"); // table name as argument
			}

		} catch (ClassNotFoundException | SQLException | IOException e) {
			e.printStackTrace();
		}
	}

	/**
	 * Method to fetch and log query results dynamically
	 */
	private void logQueryResults(Connection conn, String tableName) throws SQLException, IOException {
		// Query to fetch all data from the specified table
		String query = "SELECT * FROM " + tableName;

		try (Statement stmt = conn.createStatement();
				ResultSet rs = stmt.executeQuery(query);
				FileWriter fw = new FileWriter(RESULT_FILE_PATH, true); // Append mode
				PrintWriter pw = new PrintWriter(fw)) {

			// Get metadata from the result set to fetch column details dynamically
			java.sql.ResultSetMetaData rsmd = rs.getMetaData();
			int columnCount = rsmd.getColumnCount();

			// Print and log the column headers
			StringBuilder columnHeaders = new StringBuilder();
			for (int i = 1; i <= columnCount; i++) {
				String columnName = rsmd.getColumnName(i);
				columnHeaders.append(columnName).append(" | ");
			}

			System.out.println(columnHeaders.toString());
			pw.println(columnHeaders.toString());
			pw.println("-".repeat(columnHeaders.length())); // For formatting

			// Fetch each row from the result set and print it
			while (rs.next()) {
				StringBuilder row = new StringBuilder();
				for (int i = 1; i <= columnCount; i++) {
					// Dynamically fetch each column value
					Object value = rs.getObject(i);
					row.append(value != null ? value.toString() : "NULL").append(" | ");
				}

				// Print the row to console
				System.out.println(row.toString());

				// Log the row to the file
				pw.println(row.toString());
			}

			System.out.println("Query results written to console and " + RESULT_FILE_PATH);
		}
	}

	@Test
	public void csvGenerator() {

		RESULT_FILE_PATH = "C:\\Users\\akilan-18633\\Desktop\\WorkSpace\\TESTAUTOMATION\\data\\hq_itemmasterdata.csv";
		String[] headers = { "HQ_ITEM_CODE", "MAIN_CAT_CODE", "STATUS", "TRANSACTION_ID", "FEATURED", "CRT_BY",
				"CRT_DT_TIME", "HQ_MFR_CODE", "MIGM_GENERIC_CODE", "ITEM_NAME", "ITEM_PRODUCT_TYPE", "MIH_GST_CODE",
				"MAIN_DIST_CODE", "ITEM_INCLUSIVETAX", "ITEM_PACKING", "ITEM_ITEM_PER_UNIT", "BE_CONF", "PREPARED" };

		// CSV Data (corresponding to the fields)
		String[] dataval = { "912378", "3", "ACTIVE", "1", "0", "Autosuser", "SYSTIMESTAMP", "1N5", "-1",
				"CHOCO MILK GRAPES", "1", "5003", "1N60000011", "Y", "1", "1", "N", "T" };
		// Write CSV to file
		try (FileWriter fw = new FileWriter(RESULT_FILE_PATH); PrintWriter pw = new PrintWriter(fw)) {

			// Writing the header
			pw.println(String.join(",", headers));

			// Writing the data
			pw.println(String.join(",", dataval));

			System.out.println("CSV file generated successfully at: " + RESULT_FILE_PATH);

		} catch (IOException e) {
			e.printStackTrace();
		}
		try (BufferedReader br = new BufferedReader(new FileReader(RESULT_FILE_PATH))) {
			String line;

			// Read header line
			String headerLine = br.readLine();
			String[] headerscol = headerLine.split(",");
			System.out.println("Headers: ");
			for (String header : headerscol) {
				System.out.println(header);
			}

			// Read and process data lines
			while ((line = br.readLine()) != null) {
				String[] dataval1 = line.split(",");
				System.out.println("Data: ");
				for (String value : dataval1) {
					System.out.println(value);
				}
			}

		} catch (IOException e) {
			e.printStackTrace();
		}
		try {
			// Load the JDBC driver (for Oracle)
			Class.forName("oracle.jdbc.driver.OracleDriver");

			// Establish a connection to the database
			try (Connection conn = DriverManager.getConnection(connectionUrl, user, password)) {
				// Load data from CSV to Database
				loadCsvDataToDatabase(conn);
			}

		} catch (ClassNotFoundException | SQLException | IOException e) {
			e.printStackTrace();
		}
	}

	private void loadCsvDataToDatabase(Connection conn) throws SQLException, IOException {
		// Updated SQL Insert Query
		String insertSQL = "INSERT INTO HQ_ITEMMASTER ("
				+ "HQ_ITEM_CODE, MAIN_CAT_CODE, STATUS, TRANSACTION_ID, FEATURED, CRT_BY, CRT_DT_TIME, "
				+ "HQ_MFR_CODE, MIGM_GENERIC_CODE, ITEM_NAME, ITEM_PRODUCT_TYPE, MIH_GST_CODE, MAIN_DIST_CODE, "
				+ "ITEM_INCLUSIVETAX, ITEM_PACKING, ITEM_ITEM_PER_UNIT, BE_CONF, PREPARED"
				+ ") VALUES (?, ?, ?, ?, ?, ?, SYSTIMESTAMP, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";

		try (PreparedStatement pstmt = conn.prepareStatement(insertSQL);
				BufferedReader br = new BufferedReader(new FileReader(RESULT_FILE_PATH))) {

			String line;
			br.readLine(); // Skip the header line

			while ((line = br.readLine()) != null) {
				String[] data = line.split(",");

				pstmt.setInt(1, Integer.parseInt(data[0].trim())); // HQ_ITEM_CODE (numeric)
				pstmt.setInt(2, Integer.parseInt(data[1].trim())); // MAIN_CAT_CODE (numeric)
				pstmt.setString(3, data[2].trim()); // STATUS (string)
				pstmt.setInt(4, Integer.parseInt(data[3].trim())); // TRANSACTION_ID (numeric)
				pstmt.setInt(5, Integer.parseInt(data[4].trim())); // FEATURED (numeric)
				pstmt.setString(6, data[5].trim()); // CRT_BY (string)
				// CRT_DT_TIME is replaced with SYSTIMESTAMP in the query
				pstmt.setString(7, data[7].trim()); // HQ_MFR_CODE (string)
				pstmt.setInt(8, Integer.parseInt(data[8].trim())); // MIGM_GENERIC_CODE (numeric)
				pstmt.setString(9, data[9].trim()); // ITEM_NAME (string)
				pstmt.setString(10, data[10].trim()); // ITEM_PRODUCT_TYPE (string)
				pstmt.setInt(11, Integer.parseInt(data[11].trim())); // MIH_GST_CODE (numeric)
				pstmt.setString(12, data[12].trim()); // MAIN_DIST_CODE (string)
				pstmt.setString(13, data[13].trim()); // ITEM_INCLUSIVETAX (string)
				pstmt.setString(14, data[14].trim()); // ITEM_PACKING (string)
				pstmt.setInt(15, Integer.parseInt(data[15].trim())); // ITEM_ITEM_PER_UNIT (numeric)
				pstmt.setString(16, data[16].trim()); // BE_CONF (string)
				pstmt.setString(17, data[17].trim()); // PREPARED (string)

				// Add the row to the batch
				pstmt.addBatch();
			}

			// Execute the batch
			int[] rowsAffected = pstmt.executeBatch();
			System.out.println("Data imported successfully! Rows affected: " + rowsAffected.length);
		}
	}

	@Test
	public void ExportQueryResultsToFile() {
		RESULT_FILE_PATH = "C:\\Users\\akilan-18633\\Desktop\\WorkSpace\\TESTAUTOMATION\\data\\querydataWriting.csv";
		try {
			// Load the JDBC driver (for Oracle)
			Class.forName("oracle.jdbc.driver.OracleDriver");

			// Establish a connection to the database
			try (Connection conn = DriverManager.getConnection(connectionUrl, user, password)) {
				// Execute query and export results to a CSV file
				exportQueryResultsToFile(conn);
			}
		} catch (ClassNotFoundException | SQLException | IOException e) {
			e.printStackTrace();
		}
	}

	private void exportQueryResultsToFile(Connection conn) throws SQLException, IOException {
		// Updated SQL query to fetch data
		String query = "SELECT HQ_ITEM_CODE, MAIN_CAT_CODE, STATUS, TRANSACTION_ID, FEATURED, CRT_BY, CRT_DT_TIME, "
				+ "HQ_MFR_CODE, MIGM_GENERIC_CODE, ITEM_NAME, ITEM_PRODUCT_TYPE, MIH_GST_CODE, MAIN_DIST_CODE, "
				+ "ITEM_INCLUSIVETAX, ITEM_PACKING, ITEM_ITEM_PER_UNIT, BE_CONF, PREPARED " + "FROM HQ_ITEMMASTER";

		try (PreparedStatement pstmt = conn.prepareStatement(query);
				ResultSet rs = pstmt.executeQuery();
				FileWriter fw = new FileWriter(RESULT_FILE_PATH);
				PrintWriter pw = new PrintWriter(fw)) {

			// Write the CSV header
			pw.println("HQ_ITEM_CODE,MAIN_CAT_CODE,STATUS,TRANSACTION_ID,FEATURED,CRT_BY,CRT_DT_TIME,HQ_MFR_CODE,"
					+ "MIGM_GENERIC_CODE,ITEM_NAME,ITEM_PRODUCT_TYPE,MIH_GST_CODE,MAIN_DIST_CODE,ITEM_INCLUSIVETAX,"
					+ "ITEM_PACKING,ITEM_ITEM_PER_UNIT,BE_CONF,PREPARED");

			// Process each row in the ResultSet and write to the CSV file
			while (rs.next()) {
				int hqItemCode = rs.getInt("HQ_ITEM_CODE");
				int mainCatCode = rs.getInt("MAIN_CAT_CODE");
				String status = rs.getString("STATUS");
				int transactionId = rs.getInt("TRANSACTION_ID");
				String featured = rs.getString("FEATURED");
				String createdBy = rs.getString("CRT_BY");
				String createdDate = rs.getString("CRT_DT_TIME");
				String hqMfrCode = rs.getString("HQ_MFR_CODE");
				String migmGenericCode = rs.getString("MIGM_GENERIC_CODE");
				String itemName = rs.getString("ITEM_NAME");
				String itemProductType = rs.getString("ITEM_PRODUCT_TYPE");
				int mihGstCode = rs.getInt("MIH_GST_CODE");
				String mainDistCode = rs.getString("MAIN_DIST_CODE");
				String itemInclusiveTax = rs.getString("ITEM_INCLUSIVETAX");
				String itemPacking = rs.getString("ITEM_PACKING");
				int itemPerUnit = rs.getInt("ITEM_ITEM_PER_UNIT");
				String beConf = rs.getString("BE_CONF");
				String prepared = rs.getString("PREPARED");

				// Write the row to the file (values separated by commas)
				pw.println(hqItemCode + "," + mainCatCode + "," + status + "," + transactionId + "," + featured + ","
						+ createdBy + "," + createdDate + "," + hqMfrCode + "," + migmGenericCode + "," + itemName + ","
						+ itemProductType + "," + mihGstCode + "," + mainDistCode + "," + itemInclusiveTax + ","
						+ itemPacking + "," + itemPerUnit + "," + beConf + "," + prepared);
			}

			System.out.println("Query results exported successfully to: " + RESULT_FILE_PATH);
		}
	}

	@Test
	public void batchProcessing() {

		RESULT_FILE_PATH = "C:\\Users\\akilan-18633\\Desktop\\WorkSpace\\TESTAUTOMATION\\data\\largebatchinsertion.csv";

		try {
			// Load the JDBC driver
			Class.forName("oracle.jdbc.driver.OracleDriver");

			// Establish a connection to the database
			try (Connection conn = DriverManager.getConnection(connectionUrl, user, password)) {
				// Load data from CSV to Database
				loadCsvDataToInsertHugeRecIntoDatabase(conn);
			}

		} catch (ClassNotFoundException | SQLException | IOException e) {
			e.printStackTrace();
		}
	}

	private void loadCsvDataToInsertHugeRecIntoDatabase(Connection conn) throws SQLException, IOException {
		String insertSQL = "INSERT INTO HQ_ITEMMASTER ("
				+ "HQ_ITEM_CODE, MAIN_CAT_CODE, STATUS, TRANSACTION_ID, FEATURED, CRT_BY, CRT_DT_TIME, "
				+ "HQ_MFR_CODE, MIGM_GENERIC_CODE, ITEM_NAME, ITEM_PRODUCT_TYPE, MIH_GST_CODE, MAIN_DIST_CODE, "
				+ "ITEM_INCLUSIVETAX, ITEM_PACKING, ITEM_ITEM_PER_UNIT, BE_CONF, PREPARED"
				+ ") VALUES (?, ?, ?, ?, ?, ?, SYSTIMESTAMP, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";

		try (PreparedStatement pstmt = conn.prepareStatement(insertSQL);
				BufferedReader br = new BufferedReader(new FileReader(RESULT_FILE_PATH))) {

			String line = null;
			int count = 0;
			int BATCH_SIZE = 1000;

			// Read and process the CSV file
			br.readLine(); // Skip header line if present
			while ((line = br.readLine()) != null) {
				String[] data = line.split(",");

				pstmt.setInt(1, Integer.parseInt(data[0].trim())); // HQ_ITEM_CODE (numeric)
				pstmt.setInt(2, Integer.parseInt(data[1].trim())); // MAIN_CAT_CODE (numeric)
				pstmt.setString(3, data[2].trim()); // STATUS (string)
				pstmt.setInt(4, Integer.parseInt(data[3].trim())); // TRANSACTION_ID (numeric)
				pstmt.setInt(5, Integer.parseInt(data[4].trim())); // FEATURED (numeric)
				pstmt.setString(6, data[5].trim()); // CRT_BY (string)
				// CRT_DT_TIME is replaced with SYSTIMESTAMP in the query
				pstmt.setString(7, data[7].trim()); // HQ_MFR_CODE (string)
				pstmt.setInt(8, Integer.parseInt(data[8].trim())); // MIGM_GENERIC_CODE (numeric)
				pstmt.setString(9, data[9].trim()); // ITEM_NAME (string)
				pstmt.setString(10, data[10].trim()); // ITEM_PRODUCT_TYPE (string)
				pstmt.setInt(11, Integer.parseInt(data[11].trim())); // MIH_GST_CODE (numeric)
				pstmt.setString(12, data[12].trim()); // MAIN_DIST_CODE (string)
				pstmt.setString(13, data[13].trim()); // ITEM_INCLUSIVETAX (string)
				pstmt.setString(14, data[14].trim()); // ITEM_PACKING (string)
				pstmt.setInt(15, Integer.parseInt(data[15].trim())); // ITEM_ITEM_PER_UNIT (numeric)
				pstmt.setString(16, data[16].trim()); // BE_CONF (string)
				pstmt.setString(17, data[17].trim());
				// Add the row to the batch
				pstmt.addBatch();

				// Execute the batch when it reaches the specified size
				if (++count % BATCH_SIZE == 0) {
					pstmt.executeBatch();
				}
			}

			// Execute the remaining rows in the batch
			pstmt.executeBatch();
			System.out.println("Data imported successfully!");

		}
	}

	@Test
	public void EtLProcess() {
		RESULT_FILE_PATH = "C:\\Users\\akilan-18633\\Desktop\\WorkSpace\\TESTAUTOMATION\\data\\inputdata.csv";
		LOG_FILE = "C:\\Users\\akilan-18633\\Desktop\\WorkSpace\\TESTAUTOMATION\\data\\etllogfile.txt";
		try (Connection connection = DriverManager.getConnection(connectionUrl, user, password)) {

			// Step 1: Extract data from CSV file
			List<Map<String, String>> extractedData = extractDataFromCSV(RESULT_FILE_PATH);

			// Step 2: Transform the data
			List<Map<String, String>> transformedData = transformData(extractedData);

			// Step 3: Load data into the database
			loadDataToDatabase(connection, transformedData);
			List<String> insertedListValues = new ArrayList<>();
			for (Map<String, String> row : transformedData) {
				insertedListValues.add(row.get("LIST_VALUE"));
			}
			fetchInsertedRecords(connection, insertedListValues);

		} catch (SQLException e) {
			e.printStackTrace();
		} catch (IOException e) {
			e.printStackTrace();
		}
	}

	// Step 1: Extract data from CSV file
	public static List<Map<String, String>> extractDataFromCSV(String filePath) throws IOException {
		List<Map<String, String>> extractedData = new ArrayList<>();
		try (BufferedReader br = new BufferedReader(new FileReader(filePath))) {
			String line;
			String[] headers = br.readLine().split(",");

			while ((line = br.readLine()) != null) {
				String[] fields = line.split(",");
				Map<String, String> row = new HashMap<>();
				for (int i = 0; i < headers.length; i++) {
					row.put(headers[i], fields[i].trim());
				}
				extractedData.add(row);
			}
			System.out.println("Data extraction completed.");
		}
		return extractedData;
	}

	// Step 2: Transform data
	public List<Map<String, String>> transformData(List<Map<String, String>> extractedData) {
		List<Map<String, String>> transformedData = new ArrayList<>();
		for (Map<String, String> row : extractedData) {
			try {
				Map<String, String> validatedRow = new HashMap<>();
				validatedRow.put("LIST_VALUE", validateAndTrim(row.get("LIST_VALUE"), 50, false));
				validatedRow.put("CRT_BY", validateAndTrim(row.get("CRT_BY"), 50, false));
				validatedRow.put("STATUS", validateAndTrim(row.get("STATUS"), 10, false));
				validatedRow.put("APPLIES_ONLINE", validateAndTrim(row.get("APPLIES_ONLINE"), 1, true));
				validatedRow.put("ATT_LIST_VISIBLE", validateAndTrim(row.get("ATT_LIST_VISIBLE"), 1, true));

				transformedData.add(validatedRow);
			} catch (IllegalArgumentException e) {
				logError("Error in row: " + row + " - " + e.getMessage());
			}
		}
		System.out.println("Data transformation completed.");
		return transformedData;
	}

	public static void fetchInsertedRecords(Connection connection, List<String> listValues) throws SQLException {
		if (listValues.isEmpty()) {
			System.out.println("No records to fetch.");
			return;
		}

		String selectSQL = "SELECT A_ID, LIST_VALUE, CRT_BY, STATUS, APPLIES_ONLINE, ATT_LIST_VISIBLE "
				+ "FROM hq_item_att_list WHERE LIST_VALUE IN ("
				+ String.join(",", Collections.nCopies(listValues.size(), "?")) + ")";

		try (PreparedStatement pstmt = connection.prepareStatement(selectSQL)) {
			for (int i = 0; i < listValues.size(); i++) {
				pstmt.setString(i + 1, listValues.get(i));
			}

			try (ResultSet rs = pstmt.executeQuery()) {
				System.out.println("Fetching inserted records:");
				while (rs.next()) {
					System.out.println("A_ID: " + rs.getInt("A_ID") + ", LIST_VALUE: " + rs.getString("LIST_VALUE")
							+ ", CRT_BY: " + rs.getString("CRT_BY") + ", STATUS: " + rs.getString("STATUS")
							+ ", APPLIES_ONLINE: " + rs.getInt("APPLIES_ONLINE") + ", ATT_LIST_VISIBLE: "
							+ rs.getInt("ATT_LIST_VISIBLE"));
				}
			}
		}
	}

	// Step 3: Load data into database
	public static void loadDataToDatabase(Connection connection, List<Map<String, String>> transformedData)
			throws SQLException {
		String insertSQL = "INSERT INTO hq_item_att_list (A_ID, LIST_VALUE, CRT_BY, CRT_DT_TIME, STATUS, APPLIES_ONLINE, ATT_LIST_VISIBLE) "
				+ "VALUES (?, ?, ?, SYSTIMESTAMP, ?, ?, ?)";

		try (PreparedStatement pstmt = connection.prepareStatement(insertSQL)) {
			int batchSize = 0;
			for (Map<String, String> row : transformedData) {
				pstmt.setInt(1, 8); // Hardcoded A_ID as 8
				pstmt.setString(2, row.get("LIST_VALUE"));
				pstmt.setString(3, row.get("CRT_BY"));
				pstmt.setString(4, row.get("STATUS"));
				pstmt.setInt(5, Integer.parseInt(row.get("APPLIES_ONLINE")));
				pstmt.setInt(6, Integer.parseInt(row.get("ATT_LIST_VISIBLE")));

				pstmt.addBatch();
				batchSize++;

				if (batchSize % 500 == 0) {
					pstmt.executeBatch(); // Execute in batches for efficiency
				}
			}
			pstmt.executeBatch(); // Execute remaining records
			System.out.println("Data loaded into the database.");
		}
	}

	// Validate and trim the data
	public static String validateAndTrim(String value, int maxLength, boolean isNumeric) {
		if (value == null || value.trim().isEmpty()) {
			throw new IllegalArgumentException("Field is required.");
		}

		if (value.length() > maxLength) {
			throw new IllegalArgumentException("Value exceeds maximum length of " + maxLength);
		}

		if (isNumeric && !value.matches("\\d+")) {
			throw new IllegalArgumentException("Field must be a valid number.");
		}

		return value.trim();
	}

	// Log errors to a file
	public void logError(String message) {
		try (BufferedWriter bw = new BufferedWriter(new FileWriter(LOG_FILE, true))) {
			bw.write(message);
			bw.newLine();
		} catch (IOException e) {
			e.printStackTrace();
		}
	}

	@Test
	public void etlAutomation() {

		RESULT_FILE_PATH = "C:\\Users\\akilan-18633\\Desktop\\WorkSpace\\TESTAUTOMATION\\data\\hsndata.csv";
		LOG_FILE = "C:\\Users\\akilan-18633\\Desktop\\WorkSpace\\TESTAUTOMATION\\data\\hsnlogfile.txt";
		try {
			Class.forName("oracle.jdbc.driver.OracleDriver");

			// Establish database connection
			try (Connection connection = DriverManager.getConnection(connectionUrl, user, password)) {

				// Step 1: Extract data from CSV
				List<String[]> extractedData = extractDataFromCSVFile(RESULT_FILE_PATH);

				// Step 2: Transform the data (e.g., validation, trimming, etc.)
				List<String[]> transformedData = transformDataVal(extractedData);

				// Step 3: Load the transformed data into the database
				List<String> insertedHSNCodes = loadDataToDatabaseintoTable(connection, transformedData);

				// Step 4: Fetch the inserted records
				fetchInsertedRecordsintoTable(connection, insertedHSNCodes);

				System.out.println("ETL process completed successfully.");

			}
		} catch (Exception e) {
			logError("Error occurred during ETL process: " + e.getMessage());
			e.printStackTrace();
		}
	}

	// Step 1: Extract data from a CSV file
	public List<String[]> extractDataFromCSVFile(String filePath) throws IOException {
		List<String[]> data = new ArrayList<>();
		try (BufferedReader br = new BufferedReader(new FileReader(filePath))) {
			String line;
			boolean isFirstLine = true;
			while ((line = br.readLine()) != null) {
				line = line.trim(); // Remove leading/trailing whitespace
				if (line.isEmpty()) {
					continue; // Skip empty lines
				}
				if (isFirstLine) {
					isFirstLine = false; // Skip the header row
					continue;
				}
				String[] fields = line.split(",");
				if (fields.length > 0) {
					data.add(fields);
				} else {
					logErrorfile("Skipped empty or invalid row: " + line);
				}
			}
			System.out.println("Data extraction completed.");
		}
		return data;
	}

	// Step 2: Transform the data (e.g., data validation, trimming, etc.)
	public List<String[]> transformDataVal(List<String[]> data) {
		List<String[]> transformedData = new ArrayList<>();

		for (String[] row : data) {
			try {
				// Check if the row contains the expected number of columns
				if (row.length < 5) {
					logErrorfile("Row does not contain enough fields: " + Arrays.toString(row));
					continue; // Skip this row
				}

				System.out.println("AKILAN");

				// Validate and transform each field
				String[] transformedRow = new String[5];

				// HHM_HSN_CODE (String)
				transformedRow[0] = validateAndTrimString(row[0].trim(), "HHM_HSN_CODE", 10);

				// HHM_GST_CODE (Integer)
				transformedRow[1] = validateAndTrimInteger(row[1].trim(), "HHM_GST_CODE", 10);

				// HHM_HSN_DESC (String)
				transformedRow[2] = validateAndTrimString(row[2].trim(), "HHM_HSN_DESC", 500);

				// HHM_HSN_STATUS (Integer)
				transformedRow[3] = validateAndTrimInteger(row[3].trim(), "HHM_HSN_STATUS", 1);

				// CRT_BY (String)
				transformedRow[4] = validateAndTrimString(row[4].trim(), "CRT_BY", 80);

				transformedData.add(transformedRow);
			} catch (Exception e) {
				logErrorfile("Error transforming row: " + e.getMessage() + " Row data: " + Arrays.toString(row));
			}
		}

		System.out.println("Data transformation completed.");
		return transformedData;
	}

	// Step 3: Load the transformed data into the database using JDBC batch insert
	public static List<String> loadDataToDatabaseintoTable(Connection connection, List<String[]> data)
			throws SQLException {
		String insertSQL = "INSERT INTO hq_hsn_mast ("
				+ "HHM_HSN_CODE, HHM_GST_CODE, HHM_HSN_DESC, HHM_HSN_STATUS, CRT_BY, CRT_DT_TIME"
				+ ") VALUES (?, ?, ?, ?, ?, SYSTIMESTAMP)";

		List<String> insertedHSNCodes = new ArrayList<>();

		try (PreparedStatement pstmt = connection.prepareStatement(insertSQL)) {
			int count = 0;
			int BATCH_SIZE = 500;
			for (String[] row : data) {
				pstmt.setString(1, row[0]); // HHM_HSN_CODE
				pstmt.setInt(2, Integer.parseInt(row[1])); // HHM_GST_CODE
				pstmt.setString(3, row[2]); // HHM_HSN_DESC
				pstmt.setInt(4, Integer.parseInt(row[3])); // HHM_HSN_STATUS
				pstmt.setString(5, row[4]); // CRT_BY

				pstmt.addBatch();
				insertedHSNCodes.add(row[0]);
				count++;

				if (count % BATCH_SIZE == 0) {
					pstmt.executeBatch(); // Execute batch every BATCH_SIZE rows
				}
			}

			pstmt.executeBatch(); // Execute remaining batch
			System.out.println("Data loading into hq_hsn_mast completed.");
		}
		return insertedHSNCodes;
	}

	// Step 4: Fetch inserted records from the database
	public static void fetchInsertedRecordsintoTable(Connection connection, List<String> hsnCodes) throws SQLException {
		if (hsnCodes.isEmpty()) {
			System.out.println("No HSN codes were inserted, skipping fetch.");
			return;
		}

		// Build the SELECT SQL query dynamically based on the HSN codes
		StringBuilder selectSQL = new StringBuilder(
				"SELECT HHM_HSN_CODE, HHM_HSN_DESC FROM hq_hsn_mast WHERE HHM_HSN_CODE IN (");
		for (int i = 0; i < hsnCodes.size(); i++) {
			selectSQL.append("?");
			if (i < hsnCodes.size() - 1)
				selectSQL.append(", ");
		}
		selectSQL.append(")");

		System.out.println("Executing SQL Query: " + selectSQL.toString());

		try (PreparedStatement pstmt = connection.prepareStatement(selectSQL.toString())) {
			for (int i = 0; i < hsnCodes.size(); i++) {
				pstmt.setString(i + 1, hsnCodes.get(i)); // Set HSN code
			}

			try (ResultSet rs = pstmt.executeQuery()) {
				System.out.println("Fetched inserted records:");
				while (rs.next()) {
					System.out.println("HSN Code: " + rs.getString("HHM_HSN_CODE") + ", HSN Description: "
							+ rs.getString("HHM_HSN_DESC"));
				}
			}
		} catch (SQLException e) {
			System.err.println("Error during fetching records: " + e.getMessage());
			throw e;
		}
	}

	// Logging errors to a log file
	public void logErrorfile(String message) {
		try (BufferedWriter bw = new BufferedWriter(new FileWriter(LOG_FILE, true))) {
			bw.write(message);
			bw.newLine();
		} catch (IOException e) {
			e.printStackTrace();
		}
	}

	// Helper method to validate and trim integer fields
	private static String validateAndTrimInteger(String value, String fieldName, int maxLength)
			throws IllegalArgumentException {
		try {
			if (value.length() > maxLength) {
				throw new IllegalArgumentException(
						"Value for " + fieldName + " exceeds maximum length of " + maxLength);
			}
			Integer.parseInt(value); // Validate integer value
			return value;
		} catch (NumberFormatException e) {
			throw new IllegalArgumentException("Invalid integer value for " + fieldName + ": " + value);
		}
	}

	// Helper method to validate and trim string fields
	private static String validateAndTrimString(String value, String fieldName, int maxLength)
			throws IllegalArgumentException {
		if (value.length() > maxLength) {
			throw new IllegalArgumentException("Value for " + fieldName + " exceeds maximum length of " + maxLength);
		}
		return value;
	}

	@Test
	public void extractLoadTransaction() {
		RESULT_FILE_PATH = "C:\\Users\\akilan-18633\\Desktop\\WorkSpace\\TESTAUTOMATION\\data\\itemmastercsvdata.csv";
		LOG_FILE = "C:\\Users\\akilan-18633\\Desktop\\WorkSpace\\TESTAUTOMATION\\data\\itemmasterlog.txt";

		try {
			Class.forName("oracle.jdbc.driver.OracleDriver");

			// Establish database connection
			try (Connection connection = DriverManager.getConnection(connectionUrl, user, password)) {

				// Step 1: Extract data from CSV
				List<String[]> extractedData = extractDataFromCSVFileAndLoad(RESULT_FILE_PATH);

				// Step 2: Transform the data (e.g., validation, trimming, etc.)
				List<String[]> transformedData = transformDataModel(extractedData);

				// Step 3: Load the transformed data into the database
				List<String> insertedItemCodes = loadDataIntoDatabase(connection, transformedData);

				// Step 4: Fetch inserted records based on item codes
				fetchInsertedRecordsintoTableDB(connection, insertedItemCodes);

				System.out.println("ETL process completed successfully.");

			}
		} catch (Exception e) {
			logError("Error occurred during ETL process: " + e.getMessage());
			e.printStackTrace();
		}
	}

	// Step 1: Extract data from a CSV file
	public List<String[]> extractDataFromCSVFileAndLoad(String filePath) throws IOException {
		List<String[]> data = new ArrayList<>();
		try (BufferedReader br = new BufferedReader(new FileReader(filePath))) {
			String line;
			boolean isFirstLine = true;
			while ((line = br.readLine()) != null) {
				if (isFirstLine) {
					isFirstLine = false; // Skip the header row
					continue;
				}
				String[] fields = line.split(",");
				data.add(fields);
			}
			System.out.println("Data extraction completed.");
		}
		return data;
	}

	// Step 2: Transform the data (e.g., data validation, trimming, etc.)
	public List<String[]> transformDataModel(List<String[]> data) {
		List<String[]> transformedData = new ArrayList<>();

		for (String[] row : data) {
			try {
				String[] transformedRow = new String[17];

				// Validate and transform each field
				transformedRow[0] = validateAndTrimAnInteger(row[0].trim(), "HQ_ITEM_CODE", 10); // HQ_ITEM_CODE
				transformedRow[1] = validateAndTrimAnInteger(row[1].trim(), "MAIN_CAT_CODE", 10); // MAIN_CAT_CODE
				transformedRow[2] = validateAndTrimTheString(row[2].trim(), "STATUS", 80); // STATUS
				transformedRow[3] = validateAndTrimAnInteger(row[3].trim(), "TRANSACTION_ID", 22); // TRANSACTION_ID
				transformedRow[4] = validateAndTrimTheString(row[4].trim(), "FEATURED", 1); // FEATURED
				transformedRow[5] = validateAndTrimTheString(row[5].trim(), "CRT_BY", 80); // CRT_BY
				// transformedRow[6] = ""; // CRT_DT_TIME (handled as SYSTIMESTAMP in the SQL)
				transformedRow[6] = validateAndTrimTheString(row[6].trim(), "HQ_MFR_CODE", 100); // HQ_MFR_CODE
				transformedRow[7] = validateAndTrimAnInteger(row[7].trim(), "MIGM_GENERIC_CODE", 10); // MIGM_GENERIC_CODE
				transformedRow[8] = validateAndTrimTheString(row[8].trim(), "ITEM_NAME", 250); // ITEM_NAME
				transformedRow[9] = validateAndTrimTheString(row[9].trim(), "ITEM_PRODUCT_TYPE", 10); // ITEM_PRODUCT_TYPE
				transformedRow[10] = validateAndTrimAnInteger(row[10].trim(), "MIH_GST_CODE", 10); // MIH_GST_CODE
				transformedRow[11] = validateAndTrimTheString(row[11].trim(), "MAIN_DIST_CODE", 80); // MAIN_DIST_CODE
				transformedRow[12] = validateAndTrimTheString(row[12].trim(), "ITEM_INCLUSIVETAX", 2); // ITEM_INCLUSIVETAX
				transformedRow[13] = validateAndTrimAnInteger(row[13].trim(), "ITEM_PACKING", 10); // ITEM_PACKING
				transformedRow[14] = validateAndTrimAnInteger(row[14].trim(), "ITEM_ITEM_PER_UNIT", 10); // ITEM_ITEM_PER_UNIT
				transformedRow[15] = validateAndTrimTheString(row[15].trim(), "BE_CONF", 2); // BE_CONF
				transformedRow[16] = validateAndTrimTheString(row[16].trim(), "PREPARED", 2); // PREPARED

				transformedData.add(transformedRow);
			} catch (Exception e) {
				logError("Error transforming row: " + e.getMessage());
			}
		}

		System.out.println("Data transformation completed.");
		return transformedData;
	}

	// Step 3: Load the transformed data into the database
	public List<String> loadDataIntoDatabase(Connection connection, List<String[]> data) throws SQLException {
		String insertSQL = "INSERT INTO HQ_ITEMMASTER ("
				+ "HQ_ITEM_CODE, MAIN_CAT_CODE, STATUS, TRANSACTION_ID, FEATURED, CRT_BY, CRT_DT_TIME, "
				+ "HQ_MFR_CODE, MIGM_GENERIC_CODE, ITEM_NAME, ITEM_PRODUCT_TYPE, MIH_GST_CODE, MAIN_DIST_CODE, "
				+ "ITEM_INCLUSIVETAX, ITEM_PACKING, ITEM_ITEM_PER_UNIT, BE_CONF, PREPARED"
				+ ") VALUES (?, ?, ?, ?, ?, ?, SYSTIMESTAMP, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";

		List<String> insertedItemCodes = new ArrayList<>(); // List to track inserted item codes

		try (PreparedStatement pstmt = connection.prepareStatement(insertSQL)) {
			int count = 0;
			int BATCH_SIZE = 500;
			for (String[] row : data) {
				try {
					// Parse the HQ_ITEM_CODE from the row
					int itemCode = Integer.parseInt(row[0]); // HQ_ITEM_CODE

					// Add item code to list for later fetching
					insertedItemCodes.add(String.valueOf(itemCode));

					// Set parameters for PreparedStatement
					pstmt.setInt(1, itemCode); // HQ_ITEM_CODE
					pstmt.setInt(2, Integer.parseInt(row[1])); // MAIN_CAT_CODE
					pstmt.setString(3, row[2]); // STATUS
					pstmt.setInt(4, Integer.parseInt(row[3])); // TRANSACTION_ID
					pstmt.setInt(5, Integer.parseInt(row[4])); // FEATURED
					pstmt.setString(6, row[5]); // CRT_BY
					pstmt.setString(7, row[6]); // HQ_MFR_CODE
					pstmt.setString(8, row[7]); // MIGM_GENERIC_CODE
					pstmt.setString(9, row[8]); // ITEM_NAME
					pstmt.setString(10, row[9]); // ITEM_PRODUCT_TYPE
					pstmt.setInt(11, Integer.parseInt(row[10])); // MIH_GST_CODE
					pstmt.setString(12, row[11]); // MAIN_DIST_CODE
					pstmt.setString(13, row[12]); // ITEM_INCLUSIVETAX
					pstmt.setInt(14, Integer.parseInt(row[13])); // ITEM_PACKING
					pstmt.setInt(15, Integer.parseInt(row[14])); // ITEM_ITEM_PER_UNIT
					pstmt.setString(16, row[15]); // BE_CONF
					pstmt.setString(17, row[16]); // PREPARED

					pstmt.addBatch(); // Add to batch

					count++;
					if (count % BATCH_SIZE == 0) {
						pstmt.executeBatch(); // Execute batch every BATCH_SIZE rows
					}

				} catch (NumberFormatException e) {
					logErrormessage("Error parsing integer fields in row: " + Arrays.toString(row) + ", skipping row.");
				}
			}

			pstmt.executeBatch(); // Execute the remaining batch
			System.out.println("Data loading completed.");
		}

		return insertedItemCodes;
	}

	// Fetch inserted records from the database with better query handling
	public void fetchInsertedRecordsintoTableDB(Connection connection, List<String> itemCodes) throws SQLException {
		if (itemCodes.isEmpty()) {
			System.out.println("No item codes were inserted, skipping fetch.");
			return;
		}

		StringBuilder selectSQL = new StringBuilder(
				"SELECT HQ_ITEM_CODE, ITEM_NAME FROM HQ_ITEMMASTER WHERE HQ_ITEM_CODE IN (");
		for (int i = 0; i < itemCodes.size(); i++) {
			selectSQL.append("?");
			if (i < itemCodes.size() - 1) {
				selectSQL.append(", ");
			}
		}
		selectSQL.append(")");

		try (PreparedStatement pstmt = connection.prepareStatement(selectSQL.toString())) {
			for (int i = 0; i < itemCodes.size(); i++) {
				pstmt.setInt(i + 1, Integer.parseInt(itemCodes.get(i)));
			}

			try (ResultSet rs = pstmt.executeQuery()) {
				while (rs.next()) {
					System.out.println(
							"Inserted item: " + rs.getInt("HQ_ITEM_CODE") + ", Name: " + rs.getString("ITEM_NAME"));
				}
			}
		}

		System.out.println("Inserted records fetched.");
	}

	private String validateAndTrimAnInteger(String value, String fieldName, int maxLength)
			throws IllegalArgumentException {
		try {
			// Validate if the value is within the allowed length
			if (value.length() > maxLength) {
				throw new IllegalArgumentException(
						"Value for " + fieldName + " exceeds maximum length of " + maxLength);
			}

			int intValue = Integer.parseInt(value);
			// Check if the integer value fits within the specified maximum length
			if (String.valueOf(intValue).length() > maxLength) {
				throw new IllegalArgumentException(
						"Value for " + fieldName + " exceeds maximum length of " + maxLength);
			}

			return value;
		} catch (NumberFormatException e) {
			throw new IllegalArgumentException("Invalid integer value for " + fieldName + ": " + value);
		}
	}

	private String validateAndTrimTheString(String value, String fieldName, int maxLength)
			throws IllegalArgumentException {
		if (value.length() > maxLength) {
			throw new IllegalArgumentException("Value for " + fieldName + " exceeds maximum length of " + maxLength);
		}
		return value;
	}

	// Error logging utility
	private void logErrormessage(String message) {
		try (BufferedWriter bw = new BufferedWriter(new FileWriter(LOG_FILE, true))) {
			bw.write(message);
			bw.newLine();
		} catch (IOException e) {
			e.printStackTrace();
		}

	}

	@Test
	public void etlProcess() {
		RESULT_FILE_PATH = "C:\\Users\\akilan-18633\\Desktop\\WorkSpace\\TESTAUTOMATION\\data\\itemmastercsvdata.csv";
		LOG_FILE = "C:\\Users\\akilan-18633\\Desktop\\WorkSpace\\TESTAUTOMATION\\data\\itemmasterlog.txt";

		try (Connection connection = DriverManager.getConnection(connectionUrl, user, password)) {

			// Step 1: Extract Data
			List<Map<String, String>> extractedData = extractDataFromTheCSVFileModel(RESULT_FILE_PATH);

			// Step 2: Transform Data
			List<Map<String, String>> transformedData = transformAndValidateData(extractedData);

			// Step 3: Load Data into Database
			loadDataToDatabaseTable(connection, transformedData);

			// Step 4: Fetch inserted records for verification
			List<String> insertedItemCodes = new ArrayList<>();
			for (Map<String, String> row : transformedData) {
				insertedItemCodes.add(row.get("HQ_ITEM_CODE"));
			}
			fetchInsertedRecordsBasedOnItemCode(connection, insertedItemCodes);

		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	// Extract Data from CSV
	public List<Map<String, String>> extractDataFromTheCSVFileModel(String filePath) throws IOException {
		List<Map<String, String>> extractedData = new ArrayList<>();
		try (BufferedReader br = new BufferedReader(new FileReader(filePath))) {
			String line;
			String[] headers = br.readLine().split(",");

			while ((line = br.readLine()) != null) {
				String[] fields = line.split(",");
				Map<String, String> row = new HashMap<>();
				for (int i = 0; i < headers.length; i++) {
					row.put(headers[i], fields[i].trim());
				}
				extractedData.add(row);
			}
			System.out.println("Data extraction completed.");
		}
		return extractedData;
	}

	// Transform Data with validation
	public List<Map<String, String>> transformAndValidateData(List<Map<String, String>> extractedData) {
		List<Map<String, String>> transformedData = new ArrayList<>();
		for (Map<String, String> row : extractedData) {
			try {
				Map<String, String> validatedRow = new HashMap<>();
				validatedRow.put("HQ_ITEM_CODE", validateAndTrimField(row.get("HQ_ITEM_CODE"), 10, true));
				validatedRow.put("MAIN_CAT_CODE", validateAndTrimField(row.get("MAIN_CAT_CODE"), 5, true));
				validatedRow.put("STATUS", validateAndTrimField(row.get("STATUS"), 10, false));
				validatedRow.put("TRANSACTION_ID", validateAndTrimField(row.get("TRANSACTION_ID"), 5, true));
				validatedRow.put("FEATURED", validateAndTrimField(row.get("FEATURED"), 3, true));
				validatedRow.put("CRT_BY", validateAndTrimField(row.get("CRT_BY"), 50, false));
				validatedRow.put("HQ_MFR_CODE", validateAndTrimField(row.get("HQ_MFR_CODE"), 50, false));
				validatedRow.put("MIGM_GENERIC_CODE", validateAndTrimField(row.get("MIGM_GENERIC_CODE"), 5, true));
				validatedRow.put("ITEM_NAME", validateAndTrimField(row.get("ITEM_NAME"), 255, false));
				validatedRow.put("ITEM_PRODUCT_TYPE", validateAndTrimField(row.get("ITEM_PRODUCT_TYPE"), 10, false));
				validatedRow.put("MIH_GST_CODE", validateAndTrimField(row.get("MIH_GST_CODE"), 5, true));
				validatedRow.put("MAIN_DIST_CODE", validateAndTrimField(row.get("MAIN_DIST_CODE"), 50, false));
				validatedRow.put("ITEM_INCLUSIVETAX", validateAndTrimField(row.get("ITEM_INCLUSIVETAX"), 2, false));
				validatedRow.put("ITEM_PACKING", validateAndTrimField(row.get("ITEM_PACKING"), 3, true));
				validatedRow.put("ITEM_ITEM_PER_UNIT", validateAndTrimField(row.get("ITEM_ITEM_PER_UNIT"), 3, true));
				validatedRow.put("BE_CONF", validateAndTrimField(row.get("BE_CONF"), 1, false));
				validatedRow.put("PREPARED", validateAndTrimField(row.get("PREPARED"), 1, false));

				transformedData.add(validatedRow);
			} catch (IllegalArgumentException e) {
				logErrorToFile("Error in row: " + row + " - " + e.getMessage());
			}
		}
		System.out.println("Data transformation completed.");
		return transformedData;
	}

	// Load data into database
	public void loadDataToDatabaseTable(Connection connection, List<Map<String, String>> transformedData)
			throws SQLException {
		connection.setAutoCommit(false);
		String insertSQL = "INSERT INTO HQ_ITEMMASTER ("
				+ "HQ_ITEM_CODE, MAIN_CAT_CODE, STATUS, TRANSACTION_ID, FEATURED, CRT_BY, CRT_DT_TIME, "
				+ "HQ_MFR_CODE, MIGM_GENERIC_CODE, ITEM_NAME, ITEM_PRODUCT_TYPE, MIH_GST_CODE, MAIN_DIST_CODE, "
				+ "ITEM_INCLUSIVETAX, ITEM_PACKING, ITEM_ITEM_PER_UNIT, BE_CONF, PREPARED"
				+ ") VALUES (?, ?, ?, ?, ?, ?, SYSTIMESTAMP, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?,?)";

		try (PreparedStatement pstmt = connection.prepareStatement(insertSQL)) {
			int batchSize = 0;
			for (Map<String, String> row : transformedData) {
				pstmt.setString(1, row.get("HQ_ITEM_CODE")); // Ensure proper type
				pstmt.setString(2, row.get("MAIN_CAT_CODE")); // Ensure proper type
				pstmt.setString(3, row.get("STATUS"));
				pstmt.setString(4, row.get("TRANSACTION_ID")); // Ensure proper type
				pstmt.setString(5, row.get("FEATURED")); // Ensure proper type
				pstmt.setString(6, row.get("CRT_BY"));
				pstmt.setString(7, row.get("HQ_MFR_CODE"));
				pstmt.setString(8, row.get("MIGM_GENERIC_CODE"));
				pstmt.setString(9, row.get("ITEM_NAME"));
				pstmt.setString(10, row.get("ITEM_PRODUCT_TYPE"));
				pstmt.setString(11, row.get("MIH_GST_CODE")); // Ensure proper type
				pstmt.setString(12, row.get("MAIN_DIST_CODE"));
				pstmt.setString(13, row.get("ITEM_INCLUSIVETAX"));
				pstmt.setString(14, row.get("ITEM_PACKING")); // Ensure proper type
				pstmt.setString(15, row.get("ITEM_ITEM_PER_UNIT")); // Ensure proper type
				pstmt.setString(16, row.get("BE_CONF"));
				pstmt.setString(17, row.get("PREPARED"));

				pstmt.addBatch();
				batchSize++;

				if (batchSize % 500 == 0) {
					pstmt.executeBatch();
				}
			}
			pstmt.executeBatch(); // Execute remaining batch
			connection.commit();
			System.out.println("Data loaded into database.");
		} catch (SQLException e) {
			connection.rollback();
			logErrorToFile("Error loading data into database: " + e.getMessage());
			e.printStackTrace();
		}
	}

	// Fetch inserted records from database
	public void fetchInsertedRecordsBasedOnItemCode(Connection connection, List<String> itemCodes) throws SQLException {
		if (itemCodes.isEmpty()) {
			System.out.println("No records to fetch.");
			return;
		}

		String selectSQL = "SELECT HQ_ITEM_CODE, ITEM_NAME FROM HQ_ITEMMASTER WHERE HQ_ITEM_CODE IN ("
				+ String.join(",", Collections.nCopies(itemCodes.size(), "?")) + ")";

		try (PreparedStatement pstmt = connection.prepareStatement(selectSQL)) {
			for (int i = 0; i < itemCodes.size(); i++) {
				pstmt.setString(i + 1, itemCodes.get(i));
			}

			try (ResultSet rs = pstmt.executeQuery()) {
				while (rs.next()) {
					System.out.println(
							"Item Code: " + rs.getString("HQ_ITEM_CODE") + ", Item Name: " + rs.getString("ITEM_NAME"));
				}
			}
		} catch (SQLException e) {
			logErrorToFile("Error fetching inserted records: " + e.getMessage());
			e.printStackTrace();
		}
	}

	// Validate and trim data
	public static String validateAndTrimField(String value, int maxLength, boolean isNumeric) {
		if (value == null || value.trim().isEmpty()) {
			throw new IllegalArgumentException("Field is required.");
		}

		if (value.length() > maxLength) {
			throw new IllegalArgumentException("Value exceeds maximum length of " + maxLength);
		}

		if (isNumeric && !value.matches("-?\\d+")) {
			throw new IllegalArgumentException("Field must be a valid number.");
		}

		return value.trim();
	}

	// Log errors to file
	public void logErrorToFile(String message) {
		try (BufferedWriter bw = new BufferedWriter(new FileWriter(LOG_FILE, true))) {
			bw.write(message);
			bw.newLine();
		} catch (IOException e) {
			e.printStackTrace();
		}
	}

	@Test
	public void ETLProcessor() {
		RESULT_FILE_PATH = "C:\\Users\\akilan-18633\\Desktop\\WorkSpace\\TESTAUTOMATION\\data\\hqitemdistdtldata.csv";
		LOG_FILE = "C:\\Users\\akilan-18633\\Desktop\\WorkSpace\\TESTAUTOMATION\\data\\itemdistdtllog.txt";

		try (Connection connection = DriverManager.getConnection(connectionUrl, user, password)) {
			// Extract, Transform, Load
			extractTransformLoad(connection, RESULT_FILE_PATH);
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	private void extractTransformLoad(Connection connection, String filePath) throws IOException, SQLException {
		List<Map<String, String>> extractedData = extractDataFromCSVDoc(filePath);
		List<Map<String, String>> transformedData = transformAndValidateColumnData(extractedData);
		importDataToDatabaseTable(connection, transformedData);

		// Fetch inserted records based on HQ_ITEM_CODE
		List<String> insertedItemCodes = new ArrayList<>();
		for (Map<String, String> row : transformedData) {
			insertedItemCodes.add(row.get("HQ_ITEM_CODE"));
		}
		fetchInsertedRecordsBasedOnItemCodesFromTheTable(connection, insertedItemCodes);
	}

	private List<Map<String, String>> extractDataFromCSVDoc(String filePath) throws IOException {
		List<Map<String, String>> extractedData = new ArrayList<>();
		try (BufferedReader br = new BufferedReader(new FileReader(filePath))) {
			String line;
			String[] headers = br.readLine().split(",");

			while ((line = br.readLine()) != null) {
				String[] fields = line.split(",");
				Map<String, String> row = new HashMap<>();
				for (int i = 0; i < headers.length; i++) {
					row.put(headers[i], fields[i].trim());
				}
				extractedData.add(row);
			}
			System.out.println("Data extraction completed.");
		}
		return extractedData;
	}

	private List<Map<String, String>> transformAndValidateColumnData(List<Map<String, String>> extractedData) {
		List<Map<String, String>> transformedData = new ArrayList<>();
		for (Map<String, String> row : extractedData) {
			try {
				Map<String, String> validatedRow = new HashMap<>();
				validatedRow.put("HQ_ITEM_CODE", validateAndTrimField(row.get("HQ_ITEM_CODE"), 10, false, true, null));
				validatedRow.put("HQ_DIST_CODE", validateAndTrimField(row.get("HQ_DIST_CODE"), 30, false, true, null));
				validatedRow.put("MDM_DIST_NAME",
						validateAndTrimField(row.get("MDM_DIST_NAME"), 100, false, true, null));
				validatedRow.put("ITEM_NAME", validateAndTrimField(row.get("ITEM_NAME"), 250, false, true, null));
				validatedRow.put("COST_PRICE",
						validateAndTrimField(row.get("COST_PRICE"), 20, true, true, new int[] { 20, 4 }));
				validatedRow.put("SELLING_PRICE",
						validateAndTrimField(row.get("SELLING_PRICE"), 20, true, true, new int[] { 20, 4 }));
				validatedRow.put("MRP", validateAndTrimField(row.get("MRP"), 20, true, true, new int[] { 20, 4 }));
				validatedRow.put("MARGIN",
						validateAndTrimField(row.get("MARGIN"), 20, true, true, new int[] { 20, 4 }));
				validatedRow.put("VALID_FROM", validateAndTrimField(row.get("VALID_FROM"), 19, false, true, null)); // Datetime
																													// should
																													// be
																													// longer
				validatedRow.put("VALID_TO", validateAndTrimField(row.get("VALID_TO"), 19, false, true, null));
				validatedRow.put("LANDING_COST_FROM",
						validateAndTrimField(row.get("LANDING_COST_FROM"), 20, true, true, new int[] { 20, 4 }));
				validatedRow.put("LANDING_COST_TO",
						validateAndTrimField(row.get("LANDING_COST_TO"), 20, true, true, new int[] { 20, 4 }));
				validatedRow.put("DISC_PER",
						validateAndTrimField(row.get("DISC_PER"), 20, true, true, new int[] { 20, 4 }));
				validatedRow.put("PRODUCTION_COST",
						validateAndTrimField(row.get("PRODUCTION_COST"), 20, true, true, new int[] { 20, 4 }));
				validatedRow.put("PACKING_COST",
						validateAndTrimField(row.get("PACKING_COST"), 20, true, true, new int[] { 20, 4 }));
				validatedRow.put("IS_APPROVED", validateAndTrimField(row.get("IS_APPROVED"), 10, true, true, null));
				validatedRow.put("SUPPLIER_ITEM_CODE",
						validateAndTrimField(row.get("SUPPLIER_ITEM_CODE"), 30, false, true, null));
				transformedData.add(validatedRow);
			} catch (IllegalArgumentException e) {
				logErrorInToFile("Error in row: " + row + " - " + e.getMessage());
			}
		}
		System.out.println("Data transformation completed.");
		return transformedData;
	}

	public void fetchInsertedRecordsBasedOnItemCodesFromTheTable(Connection connection, List<String> itemCodes)
			throws SQLException {
		if (itemCodes.isEmpty()) {
			System.out.println("No records to fetch.");
			return;
		}

		// Step 1: Construct the SQL query dynamically based on the number of item codes
		String selectSQL = "SELECT HQ_ITEM_CODE, HQ_DIST_CODE, MDM_DIST_NAME, ITEM_NAME, COST_PRICE, SELLING_PRICE, MRP, MARGIN, "
				+ "VALID_FROM, VALID_TO, LANDING_COST_FROM, LANDING_COST_TO, DISC_PER, PRODUCTION_COST, PACKING_COST, "
				+ "IS_APPROVED, SUPPLIER_ITEM_CODE " + "FROM HQITEMDISTDTL WHERE HQ_ITEM_CODE IN ("
				+ String.join(",", Collections.nCopies(itemCodes.size(), "?")) + ")";

		try (PreparedStatement pstmt = connection.prepareStatement(selectSQL)) {
			// Step 2: Bind HQ_ITEM_CODE values to the PreparedStatement
			for (int i = 0; i < itemCodes.size(); i++) {
				pstmt.setString(i + 1, itemCodes.get(i));
			}

			// Step 3: Execute the query
			try (ResultSet rs = pstmt.executeQuery()) {
				// Step 4: Process the result set and display the fetched data
				while (rs.next()) {
					String hqItemCode = rs.getString("HQ_ITEM_CODE");
					String hqDistCode = rs.getString("HQ_DIST_CODE");
					String mdmDistName = rs.getString("MDM_DIST_NAME");
					String itemName = rs.getString("ITEM_NAME");
					double costPrice = rs.getDouble("COST_PRICE");
					double sellingPrice = rs.getDouble("SELLING_PRICE");
					double mrp = rs.getDouble("MRP");
					double margin = rs.getDouble("MARGIN");
					Date validFrom = rs.getDate("VALID_FROM");
					Date validTo = rs.getDate("VALID_TO");
					double landingCostFrom = rs.getDouble("LANDING_COST_FROM");
					double landingCostTo = rs.getDouble("LANDING_COST_TO");
					double discPer = rs.getDouble("DISC_PER");
					double productionCost = rs.getDouble("PRODUCTION_COST");
					double packingCost = rs.getDouble("PACKING_COST");
					int isApproved = rs.getInt("IS_APPROVED");
					String supplierItemCode = rs.getString("SUPPLIER_ITEM_CODE");

					// You can print or store these fetched values as per your requirement
					System.out.println("HQ_ITEM_CODE: " + hqItemCode + ", " + "HQ_DIST_CODE: " + hqDistCode + ", "
							+ "MDM_DIST_NAME: " + mdmDistName + ", " + "ITEM_NAME: " + itemName + ", " + "COST_PRICE: "
							+ costPrice + ", " + "SELLING_PRICE: " + sellingPrice + ", " + "MRP: " + mrp + ", "
							+ "MARGIN: " + margin + ", " + "VALID_FROM: " + validFrom + ", " + "VALID_TO: " + validTo
							+ ", " + "LANDING_COST_FROM: " + landingCostFrom + ", " + "LANDING_COST_TO: "
							+ landingCostTo + ", " + "DISC_PER: " + discPer + ", " + "PRODUCTION_COST: "
							+ productionCost + ", " + "PACKING_COST: " + packingCost + ", " + "IS_APPROVED: "
							+ isApproved + ", " + "SUPPLIER_ITEM_CODE: " + supplierItemCode);
				}
			}
		} catch (SQLException e) {
			e.printStackTrace();
			throw e; // Handle exceptions appropriately in production code
		}
	}

	private String validateAndTrimField(String value, int maxLength, boolean isNumeric, boolean isRequired,
			int[] precisionScale) {
		if (isRequired && (value == null || value.trim().isEmpty())) {
			throw new IllegalArgumentException("Field is required.");
		}

		if (value != null && value.length() > maxLength) {
			throw new IllegalArgumentException("Value exceeds maximum length of " + maxLength);
		}

		if (isNumeric && !value.matches("-?\\d+(\\.\\d+)?")) {
			throw new IllegalArgumentException("Field must be a valid number.");
		}

		if (precisionScale != null && value != null) {
			String[] parts = value.split("\\.");
			int integerPartLength = parts[0].length();
			int fractionalPartLength = parts.length > 1 ? parts[1].length() : 0;

			if (integerPartLength + fractionalPartLength > precisionScale[0]
					|| fractionalPartLength > precisionScale[1]) {
				throw new IllegalArgumentException(
						"Field exceeds precision (" + precisionScale[0] + ") and scale (" + precisionScale[1] + ").");
			}
		}

		return value != null ? value.trim() : null;
	}

	private void importDataToDatabaseTable(Connection connection, List<Map<String, String>> transformedData)
			throws SQLException {
		connection.setAutoCommit(false);
		String insertSQL = "INSERT INTO HQITEMDISTDTL ("
				+ "HQ_ITEM_CODE, HQ_DIST_CODE, MDM_DIST_NAME, ITEM_NAME, COST_PRICE, SELLING_PRICE, MRP, MARGIN, "
				+ "VALID_FROM, VALID_TO, LANDING_COST_FROM, LANDING_COST_TO, DISC_PER, PRODUCTION_COST, PACKING_COST, "
				+ "IS_APPROVED, SUPPLIER_ITEM_CODE) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";

		try (PreparedStatement pstmt = connection.prepareStatement(insertSQL)) {
			int batchSize = 0;
			for (Map<String, String> row : transformedData) {
				pstmt.setString(1, row.get("HQ_ITEM_CODE"));
				pstmt.setString(2, row.get("HQ_DIST_CODE"));
				pstmt.setString(3, row.get("MDM_DIST_NAME"));
				pstmt.setString(4, row.get("ITEM_NAME"));
				pstmt.setDouble(5, Double.parseDouble(row.get("COST_PRICE")));
				pstmt.setDouble(6, Double.parseDouble(row.get("SELLING_PRICE")));
				pstmt.setDouble(7, Double.parseDouble(row.get("MRP")));
				pstmt.setDouble(8, Double.parseDouble(row.get("MARGIN")));
				// java.sql.Date.valueOf(row.get("VALID_FROM"))
				pstmt.setDate(9, java.sql.Date.valueOf(row.get("VALID_FROM"))); // Added timestamp conversion function
				pstmt.setDate(10, java.sql.Date.valueOf(row.get("VALID_TO")));
				pstmt.setDouble(11, Double.parseDouble(row.get("LANDING_COST_FROM"))); // Assuming it's a double
				pstmt.setDouble(12, Double.parseDouble(row.get("LANDING_COST_TO")));
				pstmt.setDouble(13, Double.parseDouble(row.get("DISC_PER")));
				pstmt.setDouble(14, Double.parseDouble(row.get("PRODUCTION_COST")));
				pstmt.setDouble(15, Double.parseDouble(row.get("PACKING_COST")));
				pstmt.setInt(16, Integer.parseInt(row.get("IS_APPROVED")));
				pstmt.setString(17, row.get("SUPPLIER_ITEM_CODE"));

				pstmt.addBatch();
				batchSize++;

				if (batchSize % 500 == 0) {
					pstmt.executeBatch();
					pstmt.clearBatch(); // Clear after execution
				}
			}
			pstmt.executeBatch(); // Execute remaining batch
			connection.commit();
			System.out.println("Data loaded into the database.");
		} catch (SQLException e) {
			connection.rollback();
			logErrorInToFile("Error loading data into database: " + e.getMessage());
			e.printStackTrace();
		}
	}

	private void logErrorInToFile(String message) {
		try (BufferedWriter bw = new BufferedWriter(new FileWriter(LOG_FILE, true))) {
			bw.write(message);
			bw.newLine();
		} catch (IOException e) {
			e.printStackTrace();
		}
	}

	@Test
	public void etlTest() {
		RESULT_FILE_PATH = "C:\\Users\\akilan-18633\\Desktop\\WorkSpace\\TESTAUTOMATION\\data\\hqitemdistdtldata.csv";
		LOG_FILE = "C:\\Users\\akilan-18633\\Desktop\\WorkSpace\\TESTAUTOMATION\\data\\itemdistdtllogdata.txt";

		try (Connection conn = DriverManager.getConnection(connectionUrl, user, password)) {

			// Fetch metadata
			Map<String, ColumnMetadata> metadata = fetchMetadata(conn);
			System.out.println(metadata);

			// Extract data from CSV
			List<Map<String, String>> csvData = loadDataFromCSV(RESULT_FILE_PATH);
			System.out.println("The ResultSet Data:" + csvData);

			// Get the list of item codes from the CSV file
			List<String> csvItemCodes = extractItemCodes(csvData);
			// System.out.println("The Item Codes Data:" + csvItemCodes); //[2,1,5]

			// Fetch item details from the database based on CSV item codes
			Map<String, Map<String, String>> dbItemDetails = fetchItemDetailsFromDB(conn, csvItemCodes);
			System.out.println("The Item  Data:" + dbItemDetails);

			// Determine existing and new item codes
			Set<String> existingItemCodes = getExistingItemCodes(conn);
			System.out.println("An Existing Item  Data:" + existingItemCodes);
			List<Map<String, String>> newData = new ArrayList<>();
			List<Map<String, String>> existingData = new ArrayList<>();

			for (Map<String, String> row : csvData) {
				String itemCode = row.get("HQ_ITEM_CODE");
				System.out.println("The Item Code is : " + itemCode);
				if (existingItemCodes.contains(itemCode)) { // check if an existing item Present in the table(DB)
					existingData.add(row); // add the Row From the CSV into the Existing data List Type
				} else {
					newData.add(row); // Those Items Present in the csv but Not Present on the DB that is about to be
										// inserted
				}
			}
			System.out.println("The New Data is : " + newData);
			System.out.println("The Existing Data is : " + existingData);

			// Print fetched records
			System.out.println("Printing fetched records:");
			printFetchedRecords(dbItemDetails);

			// Validate the new data
			validateData(newData, metadata);

			// Load new data into the database
			loadData(conn, newData);

			// Print newly inserted records
			System.out.println("Printing newly inserted records:");
			printFetchedRecords(fetchItemDetailsFromDB(conn, extractItemCodes(newData)));

			// Print all records including existing ones
			System.out.println("Printing all records:");
			printFetchedRecords(fetchItemDetailsFromDB(conn, csvItemCodes));

			System.out.println("ETL process completed successfully.");

		} catch (Exception e) {
			logErrorToFile(e, LOG_FILE);
			e.printStackTrace();
		}
	}

	private static Map<String, ColumnMetadata> fetchMetadata(Connection conn) throws SQLException {
		Map<String, ColumnMetadata> metadata = new HashMap<>();
		DatabaseMetaData dbMeta = conn.getMetaData();
		ResultSet columns = dbMeta.getColumns(null, null, "HQITEMDISTDTL", null);

		while (columns.next()) {
			String columnName = columns.getString("COLUMN_NAME");
			String columnType = columns.getString("TYPE_NAME");
			int columnSize = columns.getInt("COLUMN_SIZE");

			// Check if the column is nullable
			boolean notNull = "NO".equalsIgnoreCase(columns.getString("IS_NULLABLE"));

			int precision = 0; // Default value
			int scale = 0; // Default value

			// If column type is NUMBER, fetch precision and scale like(20,4) etc
			if ("NUMBER".equalsIgnoreCase(columnType)) { // item code is NUMBER
				ResultSet rs = dbMeta.getColumns(null, null, "HQITEMDISTDTL", columnName);
				if (rs.next()) {
					precision = rs.getInt("COLUMN_SIZE"); // Precision
					scale = rs.getInt("DECIMAL_DIGITS"); // Scale
				}
			}

			ColumnMetadata colMeta = new ColumnMetadata(columnType, columnSize, notNull, precision, scale);
			// System.out.println(colMeta);
			metadata.put(columnName, colMeta);
		}
		return metadata;
	}

	private static Map<String, Map<String, String>> fetchItemDetailsFromDB(Connection conn, List<String> csvItemCodes)
			throws SQLException {
		Map<String, Map<String, String>> itemDetailsMap = new HashMap<>();

		// If no item codes are provided, skip fetching from the database
		if (csvItemCodes.isEmpty()) {
			System.out.println("No item codes provided for fetching.");
			return itemDetailsMap;
		}

		String csvItemCodesStr = String.join("','", csvItemCodes);
		String selectSQL = "SELECT HQ_ITEM_CODE, HQ_DIST_CODE, MDM_DIST_NAME, ITEM_NAME, COST_PRICE, "
				+ "SELLING_PRICE, MRP, MARGIN, VALID_FROM, VALID_TO, LANDING_COST_FROM, LANDING_COST_TO, "
				+ "DISC_PER, PRODUCTION_COST, PACKING_COST, IS_APPROVED, SUPPLIER_ITEM_CODE "
				+ "FROM HQITEMDISTDTL WHERE HQ_ITEM_CODE IN ('" + csvItemCodesStr + "')";

		try (Statement stmt = conn.createStatement(); ResultSet rs = stmt.executeQuery(selectSQL)) {

			// ResultSet processing
			if (!rs.isBeforeFirst()) { // Check if the ResultSet is empty
				System.out.println("No records found for the provided item codes.");
			} else {
				while (rs.next()) {
					Map<String, String> rowData = new HashMap<>();
					rowData.put("HQ_ITEM_CODE", rs.getString("HQ_ITEM_CODE"));
					rowData.put("HQ_DIST_CODE", rs.getString("HQ_DIST_CODE"));
					rowData.put("MDM_DIST_NAME", rs.getString("MDM_DIST_NAME"));
					rowData.put("ITEM_NAME", rs.getString("ITEM_NAME"));
					rowData.put("COST_PRICE", rs.getString("COST_PRICE"));
					rowData.put("SELLING_PRICE", rs.getString("SELLING_PRICE"));
					rowData.put("MRP", rs.getString("MRP"));
					rowData.put("MARGIN", rs.getString("MARGIN"));
					rowData.put("VALID_FROM", rs.getString("VALID_FROM"));
					rowData.put("VALID_TO", rs.getString("VALID_TO"));
					rowData.put("LANDING_COST_FROM", rs.getString("LANDING_COST_FROM"));
					rowData.put("LANDING_COST_TO", rs.getString("LANDING_COST_TO"));
					rowData.put("DISC_PER", rs.getString("DISC_PER"));
					rowData.put("PRODUCTION_COST", rs.getString("PRODUCTION_COST"));
					rowData.put("PACKING_COST", rs.getString("PACKING_COST"));
					rowData.put("IS_APPROVED", rs.getString("IS_APPROVED"));
					rowData.put("SUPPLIER_ITEM_CODE", rs.getString("SUPPLIER_ITEM_CODE"));

					itemDetailsMap.put(rs.getString("HQ_ITEM_CODE"), rowData);
				}
			}
		}
		return itemDetailsMap;
	}

	private static List<Map<String, String>> loadDataFromCSV(String filePath) throws IOException {
		List<Map<String, String>> data = new ArrayList<>();
		try (BufferedReader br = new BufferedReader(new FileReader(filePath))) {
			String line;
			String[] headers = br.readLine().split(",");

			while ((line = br.readLine()) != null) {
				String[] fields = line.split(",");
				Map<String, String> row = new HashMap<>();
				for (int i = 0; i < headers.length; i++) {
					row.put(headers[i], fields[i].trim());
				}
				data.add(row);
			}
		}
		return data;
	}

	private static List<String> extractItemCodes(List<Map<String, String>> csvData) {

		List<String> itemCodes = new ArrayList<>();

		for (Map<String, String> row : csvData) {
			itemCodes.add(row.get("HQ_ITEM_CODE"));
		}
		return itemCodes;
	}

	private static Set<String> getExistingItemCodes(Connection conn) throws SQLException {
		Set<String> existingItemCodes = new HashSet<>();
		String fetchExistingSQL = "SELECT HQ_ITEM_CODE FROM HQITEMDISTDTL";
		try (Statement stmt = conn.createStatement(); ResultSet rs = stmt.executeQuery(fetchExistingSQL)) {
			while (rs.next()) {
				existingItemCodes.add(rs.getString("HQ_ITEM_CODE"));
			}
		}
		return existingItemCodes;
	}

	// conn , [2,1,5]

	private static void validateData(List<Map<String, String>> data, Map<String, ColumnMetadata> metadata) {
		for (Map<String, String> row : data) { // fetching that particular Row.
			for (Map.Entry<String, ColumnMetadata> entry : metadata.entrySet()) {
				String column = entry.getKey(); // Fetch the Column HQ_ITEM_CODE etc
				ColumnMetadata colMeta = entry.getValue();
				String value = row.get(column); // HQ_ITEM_CODE

				if (value == null) { // if null it tends to be True
					if (colMeta.isNotNull()) {
						throw new IllegalArgumentException("Column " + column + " cannot be NULL.");
					}
				} else {
					switch (colMeta.getType().toUpperCase()) {
					case "VARCHAR":
					case "VARCHAR2":
						if (value.length() > colMeta.getSize()) {
							throw new IllegalArgumentException("Value for column " + column
									+ " exceeds maximum length of " + colMeta.getSize() + ".");
						}
						break;

					case "DATE":
						try {
							Date.valueOf(value);
						} catch (IllegalArgumentException e) {
							throw new IllegalArgumentException(
									"Invalid date format for column " + column + ": " + value);
						}
						break;

					case "NUMBER":
						// Assuming column metadata contains precision and scale information
						int precision = colMeta.getPrecision();
						int scale = colMeta.getScale();

						try {
							BigDecimal bdValue = new BigDecimal(value); // 67.89765
							// Check precision and scale
							if (bdValue.precision() > precision) {
								throw new IllegalArgumentException("Value for column " + column
										+ " exceeds maximum precision of " + precision + ".");
							}
							if (bdValue.scale() > scale) {
								throw new IllegalArgumentException(
										"Value for column " + column + " exceeds maximum scale of " + scale + ".");
							}
						} catch (NumberFormatException e) {
							throw new IllegalArgumentException(
									"Invalid number format for column " + column + ": " + value);
						}
						break;

					default:
						throw new IllegalArgumentException(
								"Unsupported data type for column " + column + ": " + colMeta.getType());

					}
				}
			}
		}
	}

	private static void loadData(Connection conn, List<Map<String, String>> data) throws SQLException {
		// Prepare to track existing item codes
		Set<String> existingItemCodes = new HashSet<>();

		// Fetch existing item codes
		String fetchExistingSQL = "SELECT HQ_ITEM_CODE FROM HQITEMDISTDTL";
		try (Statement stmt = conn.createStatement(); ResultSet rs = stmt.executeQuery(fetchExistingSQL)) {
			while (rs.next()) {
				existingItemCodes.add(rs.getString("HQ_ITEM_CODE")); // All an Existing Codes from the table.
			}
		}

		// Prepare SQL statement for batch insert
		String insertSQL = "INSERT INTO HQITEMDISTDTL ("
				+ "HQ_ITEM_CODE, HQ_DIST_CODE, MDM_DIST_NAME, ITEM_NAME, COST_PRICE, "
				+ "SELLING_PRICE, MRP, MARGIN, VALID_FROM, VALID_TO, LANDING_COST_FROM, LANDING_COST_TO, "
				+ "DISC_PER, PRODUCTION_COST, PACKING_COST, IS_APPROVED, SUPPLIER_ITEM_CODE) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";

		try (PreparedStatement pstmt = conn.prepareStatement(insertSQL)) {
			for (Map<String, String> row : data) {
				String itemCode = row.get("HQ_ITEM_CODE");

				if (existingItemCodes.contains(itemCode)) { // 1,1
					System.out.println("Skipping existing item code: " + itemCode);
					continue;
				}

				pstmt.setString(1, row.get("HQ_ITEM_CODE"));
				pstmt.setString(2, row.get("HQ_DIST_CODE"));
				pstmt.setString(3, row.get("MDM_DIST_NAME"));
				pstmt.setString(4, row.get("ITEM_NAME"));
				pstmt.setBigDecimal(5, new BigDecimal(row.get("COST_PRICE")));
				pstmt.setBigDecimal(6, new BigDecimal(row.get("SELLING_PRICE")));
				pstmt.setBigDecimal(7, new BigDecimal(row.get("MRP")));
				pstmt.setBigDecimal(8, new BigDecimal(row.get("MARGIN")));
				pstmt.setDate(9, Date.valueOf(row.get("VALID_FROM")));
				pstmt.setDate(10, Date.valueOf(row.get("VALID_TO")));
				pstmt.setBigDecimal(11, new BigDecimal(row.get("LANDING_COST_FROM")));
				pstmt.setBigDecimal(12, new BigDecimal(row.get("LANDING_COST_TO")));
				pstmt.setBigDecimal(13, new BigDecimal(row.get("DISC_PER")));
				pstmt.setBigDecimal(14, new BigDecimal(row.get("PRODUCTION_COST")));
				pstmt.setBigDecimal(15, new BigDecimal(row.get("PACKING_COST")));
				pstmt.setString(16, row.get("IS_APPROVED"));
				pstmt.setString(17, row.get("SUPPLIER_ITEM_CODE"));

				pstmt.addBatch();
			}
			pstmt.executeBatch();
		}
	}

	private static void printFetchedRecords(Map<String, Map<String, String>> itemDetailsMap) {
		for (Map.Entry<String, Map<String, String>> entry : itemDetailsMap.entrySet()) {
			String itemCode = entry.getKey(); // itemcode
			Map<String, String> details = entry.getValue();
			System.out.println("Item Code: " + itemCode);
			details.forEach((k, v) -> System.out.println(k + ": " + v));
			System.out.println("---------------------------");
		}
	}

	private static void logErrorToFile(Exception e, String logFilePath) {
		try (PrintWriter pw = new PrintWriter(new FileWriter(logFilePath, true))) {
			e.printStackTrace(pw);
		} catch (IOException ioException) {
			ioException.printStackTrace();
		}
	}

	// Class to hold column metadata
	static class ColumnMetadata {
		private String type;
		private int size;
		private boolean isNotNull;
		private int precision;
		private int scale;

		public ColumnMetadata(String type, int size, boolean isNotNull, int precision, int scale) {
			this.type = type;
			this.size = size;
			this.isNotNull = isNotNull;
			this.precision = precision;
			this.scale = scale;
		}

		public String getType() {
			return type;
		}

		public int getSize() {
			return size;
		}

		public boolean isNotNull() {
			return isNotNull;
		}

		public int getPrecision() {
			return precision;
		}

		public int getScale() {
			return scale;
		}

		@Override
		public String toString() {
			return "ColumnMetadata {" + "type='" + type + '\'' + ", size=" + size + ", isNotNull=" + isNotNull
					+ ", precision=" + precision + ", scale=" + scale + '}';
		}

	}

	@Test
	public void fetchColumnConstraintsMetaData() {
		String tableName = "HQ_PO_HDR";
		String ownerName = "RAYMEDI_HQ";

		// Step 1: Construct and execute the SELECT query to fetch constraints
		String selectQuery = "SELECT * FROM ALL_CONSTRAINTS WHERE TABLE_NAME = ? AND OWNER = ?";

		try (Connection conn = DriverManager.getConnection(connectionUrl, user, password);
				PreparedStatement pstmt = conn.prepareStatement(selectQuery)) {

			// Set parameters for the prepared statement
			pstmt.setString(1, tableName);
			pstmt.setString(2, ownerName);

			// Execute the query
			try (ResultSet rs = pstmt.executeQuery()) {

				// Step 2: Get ResultSetMetaData
				java.sql.ResultSetMetaData metaData = rs.getMetaData();
				int columnCount = metaData.getColumnCount();

				// Step 3: Print column names
				System.out.println("Columns in ALL_CONSTRAINTS for table " + tableName + ":");
				for (int i = 1; i <= columnCount; i++) { // 10
					System.out.print(metaData.getColumnName(i) + " (" + metaData.getColumnTypeName(i) + "), ");
				}
				System.out.println();

				// Step 4: Iterate through the ResultSet and fetch data
				System.out.println("Data from ALL_CONSTRAINTS for table " + tableName + ":");
				while (rs.next()) {
					for (int i = 1; i <= columnCount; i++) {
						System.out.print(metaData.getColumnName(i) + ": " + rs.getString(i) + ", ");

					}
					System.out.println();
				}
			}
		} catch (SQLException e) {
			e.printStackTrace();
		}

	}

	@Test
	public void fetchDataWithMetaData() {
		String tableName = "HQ_PO_HDR";
		String ownerName = "RAYMEDI_HQ";

		// Step 1: Construct and execute the SELECT query
		String selectQuery = "SELECT * FROM " + ownerName + "." + tableName;

		try (Connection conn = DriverManager.getConnection(connectionUrl, user, password);
				Statement stmt = conn.createStatement();
				ResultSet rs = stmt.executeQuery(selectQuery)) {

			// Step 2: Get ResultSetMetaData
			java.sql.ResultSetMetaData metaData = rs.getMetaData();
			int columnCount = metaData.getColumnCount();

			// Step 3: Print column names
			System.out.println("Columns in table " + tableName + ":");
			for (int i = 1; i <= columnCount; i++) {
				System.out.print(metaData.getColumnName(i) + " (" + metaData.getColumnTypeName(i) + "), ");
			}
			System.out.println();

			// Step 4: Iterate through the ResultSet and fetch data
			System.out.println("Data from table " + tableName + ":");
			while (rs.next()) {
				for (int i = 1; i <= columnCount; i++) {
					System.out.print(metaData.getColumnName(i) + ": " + rs.getString(i) + ", ");
				}
				System.out.println();
			}
		} catch (SQLException e) {
			e.printStackTrace();
		}
	}

	@Test
	public void FetchTableData() {
		String tableName = "HQ_PO_HDR";
		String ownerName = "RAYMEDI_HQ";

		// Step 1: Fetch the columns for the specified table
		String columnQuery = "SELECT COLUMN_NAME FROM ALL_TAB_COLUMNS WHERE TABLE_NAME = ? AND OWNER = ?";
		List<String> columnNames = new ArrayList<>();

		try (Connection conn = DriverManager.getConnection(connectionUrl, user, password);
				PreparedStatement pstmt = conn.prepareStatement(columnQuery)) {

			pstmt.setString(1, tableName);
			pstmt.setString(2, ownerName);

			try (ResultSet rs = pstmt.executeQuery()) {
				while (rs.next()) {
					columnNames.add(rs.getString("COLUMN_NAME"));
				}
			}
		} catch (SQLException e) {
			e.printStackTrace();
		}

		// Step 2: Construct a dynamic SELECT statement
		if (!columnNames.isEmpty()) {
			String selectQuery = "SELECT " + String.join(", ", columnNames) + " FROM " + ownerName + "." + tableName;

			// Step 3: Execute the constructed SELECT statement
			try (Connection conn = DriverManager.getConnection(connectionUrl, user, password);
					Statement stmt = conn.createStatement();
					ResultSet rs = stmt.executeQuery(selectQuery)) {

				// Step 4: Process the ResultSet
				while (rs.next()) {
					for (String columnName : columnNames) {
						System.out.print(columnName + ": " + rs.getString(columnName) + ", ");
					}
					System.out.println();
				}
			} catch (SQLException e) {
				e.printStackTrace();
			}
		} else {
			System.out.println("No columns found for the specified table.");
		}
	}

	@Test
	public void TableConstraintsFetcher() {

		String tableName = "HQ_PO_HDR"; // Update with the table name you want to check
		String owner = "RAYMEDI_HQ";
		String constraintSQL = "SELECT ac.CONSTRAINT_NAME, ac.CONSTRAINT_TYPE, acc.COLUMN_NAME "
				+ "FROM ALL_CONSTRAINTS ac "
				+ "INNER JOIN ALL_CONS_COLUMNS acc ON ac.CONSTRAINT_NAME = acc.CONSTRAINT_NAME "
				+ "WHERE ac.TABLE_NAME = ? AND ac.OWNER = ?";

		try (Connection conn = DriverManager.getConnection(connectionUrl, user, password)) {
			try (PreparedStatement pstmt = conn.prepareStatement(constraintSQL)) {
				pstmt.setString(1, tableName); // Ensure table name is uppercase
				pstmt.setString(2, owner); // Set the owner parameter to uppercase

				try (ResultSet rs = pstmt.executeQuery()) {
					System.out.println("Constraints for table: " + tableName);
					while (rs.next()) {
						String constraintName = rs.getString("CONSTRAINT_NAME");
						String constraintType = rs.getString("CONSTRAINT_TYPE");
						String columnName = rs.getString("COLUMN_NAME");

						String constraintTypeDesc = getConstraintTypeDescription(constraintType);
						System.out.println("Constraint Name: " + constraintName + ", Type: " + constraintTypeDesc
								+ ", Column: " + columnName);
					}
				}
			}
		} catch (SQLException e) {

			e.printStackTrace();
		}

	}

	// Helper method to get a human-readable description of constraint types
	private static String getConstraintTypeDescription(String constraintType) {
		switch (constraintType) {
		case "P":
			return "Primary Key";
		case "R":
			return "Foreign Key";
		case "U":
			return "Unique";
		case "C":
			return "Check";
		default:
			return "Other";
		}
	}

	@Test
	public void SchemaConstraintsChecker() {
		String schemaName = "RAYMEDI_HQ"; // Specify the schema name
		String tableName = "HQ_ITEMMASTER"; // Specify the table name

		try (Connection conn = DriverManager.getConnection(connectionUrl, user, password)) {
			// Fetch constraints for the provided schema and table
			List<Map<String, String>> constraints = fetchSchemaConstraints(conn, schemaName, tableName);
			if (constraints.isEmpty()) {
				System.out.println("No constraints found for schema: " + schemaName + " and table: " + tableName);
			} else {
				System.out.println("Constraints in schema: " + schemaName + " and table: " + tableName);
				for (Map<String, String> constraint : constraints) {
					System.out.println("Constraint Name: " + constraint.get("CONSTRAINT_NAME") + ", Type: "
							+ constraint.get("CONSTRAINT_TYPE") + ", Table: " + constraint.get("TABLE_NAME")
							+ ", Search Condition: " + constraint.get("SEARCH_CONDITION"));
				}
			}
		} catch (SQLException e) {
			e.printStackTrace();
		}
	}

	public static List<Map<String, String>> fetchSchemaConstraints(Connection conn, String schemaName, String tableName)
			throws SQLException {
		List<Map<String, String>> constraintsList = new ArrayList<>();

		// Updated query with parameters for schema (OWNER) and table (TABLE_NAME)
		String constraintSQL = "SELECT CONSTRAINT_NAME, CONSTRAINT_TYPE, TABLE_NAME, SEARCH_CONDITION "
				+ "FROM ALL_CONSTRAINTS " + "WHERE OWNER = ? AND TABLE_NAME = ?";

		try (PreparedStatement pstmt = conn.prepareStatement(constraintSQL)) {
			// Set the parameters for the schema and table
			pstmt.setString(1, schemaName.toUpperCase()); // Ensure schema name is uppercase
			pstmt.setString(2, tableName.toUpperCase()); // Ensure table name is uppercase

			try (ResultSet rs = pstmt.executeQuery()) {
				while (rs.next()) {
					// Collect constraint details in a map
					Map<String, String> constraintData = new HashMap<>();
					constraintData.put("CONSTRAINT_NAME", rs.getString("CONSTRAINT_NAME"));
					constraintData.put("CONSTRAINT_TYPE", rs.getString("CONSTRAINT_TYPE"));
					constraintData.put("TABLE_NAME", rs.getString("TABLE_NAME"));
					constraintData.put("SEARCH_CONDITION", rs.getString("SEARCH_CONDITION")); // Include search
																								// condition
					constraintsList.add(constraintData);
				}
			}
		}

		return constraintsList;
	}

	@Test
	public void ConstraintValidator() {

		String schemaName = "RAYMEDI_HQ";
		String tableName = "HQ_ITEMMASTER";

		try (Connection conn = DriverManager.getConnection(connectionUrl, user, password)) {
			List<Map<String, String>> validConstraints = validateConstraints(conn, schemaName, tableName);
			if (validConstraints.isEmpty()) {
				System.out.println("No valid constraints found for table: " + tableName);
			} else {
				System.out.println("Valid constraints for table: " + tableName);
				for (Map<String, String> constraint : validConstraints) {
					System.out.println("Constraint Name: " + constraint.get("CONSTRAINT_NAME") + ", Type: "
							+ constraint.get("CONSTRAINT_TYPE") + ", Table: " + constraint.get("TABLE_NAME")
							+ ", Search Condition: " + constraint.get("SEARCH_CONDITION"));
				}
			}
		} catch (SQLException e) {
			e.printStackTrace();
		}
	}

	private static boolean isValidConstraint(String constraintName, String constraintType, String tableName,
			String searchCondition) {
		// Check if constraint name is not null or empty
		if (constraintName == null || constraintName.trim().isEmpty()) {
			return false;
		}

		// Check if constraint type is valid (P: Primary Key, C: Check, R: Foreign Key,
		// U: Unique)
		List<String> validConstraintTypes = Arrays.asList("P", "C", "R", "U");
		if (!validConstraintTypes.contains(constraintType)) {
			return false;
		}

		// Check if table name matches the expected table (HQ_ITEMMASTER)
		if (!"HQ_ITEMMASTER".equalsIgnoreCase(tableName)) {
			return false;
		}

		// Check if the search condition follows the expected pattern (e.g., "COLUMN IS
		// NOT NULL")
		if (constraintType.equals("C")) { // Only check for "Check" constraints
			if (searchCondition == null || !searchCondition.matches("\"[A-Z_]+\" IS NOT NULL")) {
				return false;
			}
		}

		return true;
	}

	public static List<Map<String, String>> validateConstraints(Connection conn, String schemaName, String tableName)
			throws SQLException {
		List<Map<String, String>> validConstraints = new ArrayList<>();
		String constraintSQL = "SELECT CONSTRAINT_NAME, CONSTRAINT_TYPE, TABLE_NAME, SEARCH_CONDITION "
				+ "FROM ALL_CONSTRAINTS " + "WHERE OWNER = ? AND TABLE_NAME = ?";

		try (PreparedStatement pstmt = conn.prepareStatement(constraintSQL)) {
			pstmt.setString(1, schemaName.toUpperCase()); // Ensure schema name is uppercase
			pstmt.setString(2, tableName.toUpperCase()); // Ensure table name is uppercase

			try (ResultSet rs = pstmt.executeQuery()) {
				while (rs.next()) {
					String constraintName = rs.getString("CONSTRAINT_NAME");
					String constraintType = rs.getString("CONSTRAINT_TYPE");
					String tableNameFromDB = rs.getString("TABLE_NAME");
					String searchCondition = rs.getString("SEARCH_CONDITION");

					// Perform validation
					if (isValidConstraint(constraintName, constraintType, tableNameFromDB, searchCondition)) {
						// If valid, add to valid constraints list
						Map<String, String> constraintData = new HashMap<>();
						constraintData.put("CONSTRAINT_NAME", constraintName);
						constraintData.put("CONSTRAINT_TYPE", constraintType);
						constraintData.put("TABLE_NAME", tableNameFromDB);
						constraintData.put("SEARCH_CONDITION", searchCondition);
						validConstraints.add(constraintData);
					} else {
						System.out.println("Invalid constraint found: " + constraintName);
					}
				}
			}
		}

		return validConstraints;
	}

	@Test
	public void OracleConnectionPoolingInsert() {
		HikariConfig config = new HikariConfig();
		config.setJdbcUrl(connectionUrl); // Oracle DB URL
		config.setUsername(user); // DB username
		config.setPassword(password); // DB password

		// HikariCP pool configuration
		config.setMaximumPoolSize(20); // Maximum number of connections in the pool
		config.setMinimumIdle(5); // Minimum number of idle connections
		config.setIdleTimeout(30000); // Idle timeout in milliseconds
		config.setMaxLifetime(1800000); // Maximum lifetime of a connection
		config.setConnectionTimeout(30000); // Maximum time to wait for a connection

		// Initialize the datasource
		dataSource = new HikariDataSource(config);
		String insertQuery = "INSERT INTO HQ_ITEMMASTER ("
				+ "HQ_ITEM_CODE, MAIN_CAT_CODE, STATUS, TRANSACTION_ID, FEATURED, CRT_BY, CRT_DT_TIME, "
				+ "HQ_MFR_CODE, MIGM_GENERIC_CODE, ITEM_NAME, ITEM_PRODUCT_TYPE, MIH_GST_CODE, MAIN_DIST_CODE, "
				+ "ITEM_INCLUSIVETAX, ITEM_PACKING, ITEM_ITEM_PER_UNIT, BE_CONF, PREPARED) "
				+ "VALUES (?, ?, ?, ?, ?, ?, SYSTIMESTAMP, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";

		try (Connection connection = dataSource.getConnection();

				PreparedStatement pstmt = connection.prepareStatement(insertQuery)) {

			// Set parameters
			pstmt.setLong(1, 91234);
			pstmt.setInt(2, 3);
			pstmt.setString(3, "ACTIVE");
			pstmt.setInt(4, 1);
			pstmt.setString(5, "0");
			pstmt.setString(6, "Autosuser");
			pstmt.setString(7, "1N5");
			pstmt.setInt(8, -1);
			pstmt.setString(9, "CHOCO MILK GRAPES");
			pstmt.setString(10, "1");
			pstmt.setInt(11, 5003);
			pstmt.setString(12, "1N60000011");
			pstmt.setString(13, "YR");
			pstmt.setInt(14, 1);
			pstmt.setInt(15, 1);
			pstmt.setString(16, "N");
			pstmt.setString(17, "T");

			// Execute the insert statement
			int rowsInserted = pstmt.executeUpdate();

			if (rowsInserted > 0) {
				System.out.println("Successfully inserted into HQ_ITEMMASTER table.");
			}
		} catch (SQLException e) {
			e.printStackTrace();
		}

	}

	@Test
	public void JdbcInsertWithPooling() throws SQLException {

		OracleConnectionPoolDataSource poolDataSource = new OracleConnectionPoolDataSource();

		try {
			// Set the connection details
			poolDataSource.setURL(connectionUrl);
			poolDataSource.setUser(user);
			poolDataSource.setPassword(password);

			// Obtain a connection from the pool
			try (Connection connection = poolDataSource.getConnection()) {
				// Prepare the SQL insert statement
				String insertQuery = "INSERT INTO HQ_ITEMMASTER ("
						+ "HQ_ITEM_CODE, MAIN_CAT_CODE, STATUS, TRANSACTION_ID, FEATURED, CRT_BY, CRT_DT_TIME, "
						+ "HQ_MFR_CODE, MIGM_GENERIC_CODE, ITEM_NAME, ITEM_PRODUCT_TYPE, MIH_GST_CODE, MAIN_DIST_CODE, "
						+ "ITEM_INCLUSIVETAX, ITEM_PACKING, ITEM_ITEM_PER_UNIT, BE_CONF, PREPARED) "
						+ "VALUES (?, ?, ?, ?, ?, ?, SYSTIMESTAMP, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";
				// Create a PreparedStatement
				try (PreparedStatement pstmt = connection.prepareStatement(insertQuery)) {
					// Set the values
					pstmt.setLong(1, 956781);
					pstmt.setInt(2, 3);
					pstmt.setString(3, "ACTIVE");
					pstmt.setInt(4, 1);
					pstmt.setString(5, "0");
					pstmt.setString(6, "Autosuser");
					pstmt.setString(7, "1N5");
					pstmt.setInt(8, -1);
					pstmt.setString(9, "CHOCO MILK GRAPES");
					pstmt.setString(10, "1");
					pstmt.setInt(11, 5003);
					pstmt.setString(12, "1N60000011");
					pstmt.setString(13, "YR");
					pstmt.setInt(14, 1);
					pstmt.setInt(15, 1);
					pstmt.setString(16, "N");
					pstmt.setString(17, "T");

					// Execute the insert operation
					int rowsAffected = pstmt.executeUpdate();
					System.out.println(rowsAffected + " row(s) inserted.");
				}
			}
		} catch (SQLException e) {
			e.printStackTrace();
		}
	}

	@Test
	public void AuthService() throws Exception {
		AUTH_USERNAME = "raymedi_hq";
		AUTH_PASSWORD = hashPassword("raymedi_hq");

		insertItem(user, password); // Test with authorized user
		insertItem("AKILAN", "ZOHO@12345");

	}

	private static String hashPassword(String password) throws NoSuchAlgorithmException {
		MessageDigest md = MessageDigest.getInstance("SHA-256");
		byte[] hash = md.digest(password.getBytes());
		StringBuilder hexString = new StringBuilder();

		for (byte b : hash) {
			hexString.append(String.format("%02x", b));
		}
		return hexString.toString();
	}

	public boolean authenticateAndAuthorize(String username, String password) throws Exception {
		String hashedPassword = hashPassword(password);
		if (AUTH_USERNAME.equals(username) && AUTH_PASSWORD.equals(hashedPassword)) {
			return true; // Grant access to "raymedi_hq"
		}
		return false; // Deny access for all other users
	}

	// Method to perform an operation
	public void insertItem(String username, String password) throws Exception {
		if (authenticateAndAuthorize(username, password)) {
			String insertQuery = "INSERT INTO HQ_ITEMMASTER ("
					+ "HQ_ITEM_CODE, MAIN_CAT_CODE, STATUS, TRANSACTION_ID, FEATURED, CRT_BY, CRT_DT_TIME, "
					+ "HQ_MFR_CODE, MIGM_GENERIC_CODE, ITEM_NAME, ITEM_PRODUCT_TYPE, MIH_GST_CODE, MAIN_DIST_CODE, "
					+ "ITEM_INCLUSIVETAX, ITEM_PACKING, ITEM_ITEM_PER_UNIT, BE_CONF, PREPARED) "
					+ "VALUES (?, ?, ?, ?, ?, ?, SYSTIMESTAMP, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";

			try (Connection conn = DriverManager.getConnection(connectionUrl, user, password);
					PreparedStatement pstmt = conn.prepareStatement(insertQuery)) {

				// Set parameters
				pstmt.setLong(1, 71123458);
				pstmt.setInt(2, 3);
				pstmt.setString(3, "ACTIVE");
				pstmt.setInt(4, 1);
				pstmt.setString(5, "0");
				pstmt.setString(6, "Autosuser");
				pstmt.setString(7, "1N5");
				pstmt.setInt(8, -1);
				pstmt.setString(9, "CHOCO MILK GRAPES");
				pstmt.setString(10, "1");
				pstmt.setInt(11, 5003);
				pstmt.setString(12, "1N60000011");
				pstmt.setString(13, "YR");
				pstmt.setInt(14, 1);
				pstmt.setInt(15, 1);
				pstmt.setString(16, "N");
				pstmt.setString(17, "T");

				// Execute insert
				int rowsAffected = pstmt.executeUpdate();
				System.out.println(rowsAffected + " row(s) inserted successfully.");
			} catch (SQLException e) {
				e.printStackTrace();
			}
		} else {
			System.out.println("Access denied. You do not have permission to perform this operation.");
		}
	}

	@Test
	public void roleBasedAccessControl() {
		String username = "RAYMEDI_HQ"; // Replace with actual username

		try {
			// Check if user is allowed to connect
			if (isUserAllowedToConnect(username)) {
				// Perform DDL operation
				performDDLOperation(username);

				// Perform export/import operation

			} else {
				System.out.println("Connection failed: User is not authorized to connect.");
			}
		} catch (SQLException e) {
			e.printStackTrace();
		}
	}

	public boolean hasRole(String username, String role) throws SQLException {
		String roleCheckQuery = "SELECT granted_role FROM dba_role_privs WHERE grantee = ?";
		try (Connection conn = DriverManager.getConnection(connectionUrl, user, password)) {
			PreparedStatement pstmt = conn.prepareStatement(roleCheckQuery);
			{

				pstmt.setString(1, username.toUpperCase());
				ResultSet rs = pstmt.executeQuery();

				while (rs.next()) {
					String grantedRole = rs.getString("granted_role");
					if (grantedRole.equalsIgnoreCase(role)) {
						return true; // Role is found
					}
				}
			}
			return false; // Role not found
		}
	}

	// Perform DDL operations
	// Method to perform DDL operation (like creating tables or inserting data)
	public void performDDLOperation(String username) throws SQLException {
		if (hasRole(username, "MANAGER_ROLE")) {
			try (Connection conn = DriverManager.getConnection(connectionUrl, user, password)) {
				// Insert operation
				String insertSQL = "INSERT INTO HQ_ITEMMASTER ("
						+ "HQ_ITEM_CODE, MAIN_CAT_CODE, STATUS, TRANSACTION_ID, FEATURED, CRT_BY, CRT_DT_TIME, "
						+ "HQ_MFR_CODE, MIGM_GENERIC_CODE, ITEM_NAME, ITEM_PRODUCT_TYPE, MIH_GST_CODE, "
						+ "MAIN_DIST_CODE, ITEM_INCLUSIVETAX, ITEM_PACKING, ITEM_ITEM_PER_UNIT, BE_CONF, PREPARED) "
						+ "VALUES (?, ?, ?, ?, ?, ?, SYSTIMESTAMP, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";

				try (PreparedStatement pstmt = conn.prepareStatement(insertSQL)) {
					// Set values
					pstmt.setInt(1, 9361233); // HQ_ITEM_CODE
					pstmt.setInt(2, 3); // MAIN_CAT_CODE
					pstmt.setString(3, "ACTIVE"); // STATUS
					pstmt.setInt(4, 1); // TRANSACTION_ID
					pstmt.setString(5, "0"); // FEATURED
					pstmt.setString(6, "Autosuser"); // CRT_BY
					pstmt.setString(7, "1N5"); // HQ_MFR_CODE
					pstmt.setInt(8, -1); // MIGM_GENERIC_CODE
					pstmt.setString(9, "CHOCO MILK GRAPES"); // ITEM_NAME
					pstmt.setString(10, "1"); // ITEM_PRODUCT_TYPE
					pstmt.setInt(11, 5003); // MIH_GST_CODE
					pstmt.setString(12, "1N60000011"); // MAIN_DIST_CODE
					pstmt.setString(13, "YR"); // ITEM_INCLUSIVETAX
					pstmt.setInt(14, 1); // ITEM_PACKING
					pstmt.setInt(15, 1); // ITEM_ITEM_PER_UNIT
					pstmt.setString(16, "N"); // BE_CONF
					pstmt.setString(17, "T"); // PREPARED

					// Execute the insert
					int rowsAffected = pstmt.executeUpdate();
					System.out.println("Insert operation successful. Rows affected: " + rowsAffected);
				}
			} catch (SQLException e) {
				System.err.println("Error during DDL operation: " + e.getMessage());
			}
		} else {
			System.out.println("Unauthorized: User does not have MANAGER_ROLE.");
		}
	}

	// Check if user has CONNECT role
	public boolean isUserAllowedToConnect(String username) throws SQLException {
		if (hasRole(username, "CONNECT")) {
			System.out.println(username + " is allowed to connect to the database.");
			return true;
		} else {
			System.out.println("Unauthorized: User does not have CONNECT role.");
			return false;
		}
	}

	@Test
	public void DatabaseHealthMonitor() {
		Connection conn = null;
		PreparedStatement pstmt = null;
		ResultSet rs = null;

		try {
			// Step 1: Establish Connection
			conn = DriverManager.getConnection(connectionUrl, user, password);
			System.out.println("Connected to the database successfully.");

			// Step 2: Check Database Status
			System.out.println("Step 2: Checking database status...");
			pstmt = conn.prepareStatement("SELECT status FROM v$instance");
			rs = pstmt.executeQuery();
			while (rs.next()) {
				System.out.println("Database Status: " + rs.getString("status"));
			}

			// Step 3: Monitor Resource Utilization
			System.out.println("Step 3: Monitoring resource utilization...");
			pstmt = conn.prepareStatement("SELECT value FROM v$sysstat WHERE name = 'CPU used by this session'");
			rs = pstmt.executeQuery();
			while (rs.next()) {
				System.out.println("CPU Utilization: " + rs.getString("value"));
			}

			// Step 4: Check for Long-Running Queries
			System.out.println("Step 4: Checking for long-running queries...");
			pstmt = conn.prepareStatement(
					"SELECT sql_id, elapsed_time/1000000 as elapsed_seconds FROM v$sql WHERE elapsed_time > 1000000"); // Queries
																														// running
																														// longer
																														// than
																														// 1
																														// second
			rs = pstmt.executeQuery();
			System.out.println("Long-Running Queries:");
			while (rs.next()) {
				System.out.println("SQL ID: " + rs.getString("sql_id") + ", Elapsed Time (seconds): "
						+ rs.getString("elapsed_seconds"));
			}

			String query = "SELECT " + "    t1.tablespace_name, " + "    t1.bytes / 1024 / 1024 AS size_mb, "
					+ "    COALESCE(t2.free_space, 0) / 1024 / 1024 AS free_space_mb " + "FROM " + "    (SELECT "
					+ "        tablespace_name, " + "        SUM(bytes) AS bytes " + "     FROM "
					+ "        dba_data_files " + "     GROUP BY " + "        tablespace_name) t1 " + "LEFT JOIN "
					+ "    (SELECT " + "        tablespace_name, " + "        SUM(bytes) AS free_space " + "     FROM "
					+ "        dba_free_space " + "     GROUP BY " + "        tablespace_name) t2 " + "ON "
					+ "    t1.tablespace_name = t2.tablespace_name";

			// Step 5: Inspect Tablespace Usage
			System.out.println("Step 5: Inspecting tablespace usage...");
			pstmt = conn.prepareStatement(query);
			rs = pstmt.executeQuery();
			System.out.println("Tablespace Usage:");
			while (rs.next()) {
				System.out.println("Tablespace: " + rs.getString("tablespace_name") + ", Size (MB): "
						+ rs.getString("size_mb") + ", Free Space (MB): " + rs.getString("free_space_mb"));
			}

			// Step 6: Evaluate Session and Connection Counts
			System.out.println("Step 6: Evaluating session and connection counts...");
			pstmt = conn.prepareStatement("SELECT COUNT(*) AS active_sessions FROM v$session WHERE status = 'ACTIVE'");
			rs = pstmt.executeQuery();
			if (rs.next()) {
				System.out.println("Active Sessions: " + rs.getString("active_sessions"));
			}

			// Clean up resources
			rs.close();
			pstmt.close();

		} catch (SQLException e) {
			e.printStackTrace();
		} finally {
			try {
				if (conn != null)
					conn.close();
			} catch (SQLException e) {
				e.printStackTrace();
			}
		}
	}

	@Test
	public void SimulateFailureAndCheckRecovery() {
		Connection conn = null;
		PreparedStatement pstmt = null;

		try {
			// Step 1: Establish connection
			conn = DriverManager.getConnection(connectionUrl, user, password);
			conn.setAutoCommit(false); // Begin transaction

			// Step 2: Insert data into the database
			String sql = "INSERT INTO HQ_ITEMMASTER (HQ_ITEM_CODE, MAIN_CAT_CODE, STATUS, TRANSACTION_ID, FEATURED, CRT_BY, CRT_DT_TIME, HQ_MFR_CODE, MIGM_GENERIC_CODE, ITEM_NAME, ITEM_PRODUCT_TYPE, MIH_GST_CODE, MAIN_DIST_CODE, ITEM_INCLUSIVETAX, ITEM_PACKING, ITEM_ITEM_PER_UNIT, BE_CONF, PREPARED) "
					+ "VALUES (?, ?, ?, ?, ?, ?, SYSTIMESTAMP, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";
			pstmt = conn.prepareStatement(sql);
			pstmt.setInt(1, 2312345); // HQ_ITEM_CODE
			pstmt.setInt(2, 3); // MAIN_CAT_CODE
			pstmt.setString(3, "ACTIVE"); // STATUS
			pstmt.setInt(4, 1); // TRANSACTION_ID
			pstmt.setString(5, "0"); // FEATURED
			pstmt.setString(6, "Autosuser"); // CRT_BY
			pstmt.setString(7, "1N5"); // HQ_MFR_CODE
			pstmt.setInt(8, -1); // MIGM_GENERIC_CODE
			pstmt.setString(9, "CHOCO MILK GRAPES"); // ITEM_NAME
			pstmt.setString(10, "1"); // ITEM_PRODUCT_TYPE
			pstmt.setInt(11, 5003); // MIH_GST_CODE
			pstmt.setString(12, "1N60000011"); // MAIN_DIST_CODE
			pstmt.setString(13, "YR"); // ITEM_INCLUSIVETAX
			pstmt.setInt(14, 1); // ITEM_PACKING
			pstmt.setInt(15, 1); // ITEM_ITEM_PER_UNIT
			pstmt.setString(16, "N"); // BE_CONF
			pstmt.setString(17, "T"); // PREPARED

			pstmt.executeUpdate();
			System.out.println("Data inserted but not committed. Simulating failure...");

			// Step 3: Simulate failure by throwing a custom exception
			throw new SQLException("Simulated failure before commit");

			// Normally, you would commit here if it wasn't a simulation.
			// conn.commit(); // Commit operation (which we are simulating as NOT
			// happening).

		} catch (SQLException e) {
			System.out.println("Transaction failed: " + e.getMessage());
			try {
				if (conn != null) {
					conn.rollback(); // Rollback the transaction
					System.out.println("Transaction rolled back due to simulated failure.");
				}
			} catch (SQLException rollbackException) {
				rollbackException.printStackTrace();
			}
		} finally {
			try {
				if (pstmt != null)
					pstmt.close();
				if (conn != null)
					conn.close();
			} catch (SQLException e) {
				e.printStackTrace();
			}
		}

		// Step 4: After recovery - Check if the data was rolled back
		try {
			// Step 4.1: Reconnect to the database
			conn = DriverManager.getConnection(connectionUrl, user, password);

			// Step 4.2: Query the database to check if the data exists
			String selectSQL = "SELECT * FROM HQ_ITEMMASTER WHERE HQ_ITEM_CODE = ?";
			pstmt = conn.prepareStatement(selectSQL);
			pstmt.setInt(1, 2312345); // Check for the previously inserted dummy data
			ResultSet rs = pstmt.executeQuery();

			if (rs.next()) {
				// If the row is found, it means the rollback failed
				System.out.println("Data still exists. Rollback did not occur.");
			} else {
				// If no row is found, the rollback was successful
				System.out.println("Data does not exist. Rollback was successful.");
			}

			// Close the result set
			rs.close();
		} catch (SQLException e) {
			e.printStackTrace();
		} finally {
			try {
				if (pstmt != null)
					pstmt.close();
				if (conn != null)
					conn.close();
			} catch (SQLException e) {
				e.printStackTrace();
			}
		}
	}

	@Test
	public void DataMaskingWithHashingAndRandomization() {

		try (Connection connection = DriverManager.getConnection(connectionUrl, user, password)) {
			// Step 1: Insert test data
			insertTestData(connection);

			// Step 2: Mask sensitive data using hashing and randomization
			maskSensitiveData(connection);

			// Step 3: Verify masking
			verifyDataMasking(connection);

		} catch (SQLException e) {
			e.printStackTrace();
		}
	}

	private static void insertTestData(Connection connection) throws SQLException {
		String insertSQL = "INSERT INTO HQ_ITEMMASTER ("
				+ "HQ_ITEM_CODE, MAIN_CAT_CODE, STATUS, TRANSACTION_ID, FEATURED, CRT_BY, CRT_DT_TIME, "
				+ "HQ_MFR_CODE, MIGM_GENERIC_CODE, ITEM_NAME, ITEM_PRODUCT_TYPE, MIH_GST_CODE, "
				+ "MAIN_DIST_CODE, ITEM_INCLUSIVETAX, ITEM_PACKING, ITEM_ITEM_PER_UNIT, BE_CONF, PREPARED) "
				+ "VALUES (?, ?, ?, ?, ?, ?, SYSTIMESTAMP, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";

		try (PreparedStatement pstmt = connection.prepareStatement(insertSQL)) {
			pstmt.setInt(1, 991793);
			pstmt.setInt(2, 3);
			pstmt.setString(3, "ACTIVE");
			pstmt.setInt(4, 1);
			pstmt.setString(5, "0");
			pstmt.setString(6, "Autosuser");
			pstmt.setString(7, "1N5");
			pstmt.setInt(8, -1);
			pstmt.setString(9, "CHOCO MILK GRAPES");
			pstmt.setString(10, "1");
			pstmt.setInt(11, 5003);
			pstmt.setString(12, "1N60000011");
			pstmt.setString(13, "YR");
			pstmt.setString(14, "1");
			pstmt.setInt(15, 1);
			pstmt.setString(16, "N");
			pstmt.setString(17, "T");

			pstmt.executeUpdate();
			System.out.println("Test data inserted into HQ_ITEMMASTER.");
		}
	}

	private static void maskSensitiveData(Connection connection) throws SQLException {
		// Example of masking ITEM_NAME using hashing and randomization
		String selectSQL = "SELECT HQ_ITEM_CODE, ITEM_NAME FROM HQ_ITEMMASTER WHERE HQ_ITEM_CODE = ?";
		try (PreparedStatement selectStmt = connection.prepareStatement(selectSQL)) {
			selectStmt.setInt(1, 991793);
			try (ResultSet rs = selectStmt.executeQuery()) {
				if (rs.next()) {
					int itemCode = rs.getInt("HQ_ITEM_CODE");
					String itemName = rs.getString("ITEM_NAME");

					// Masking using hashing
					String hashedName = hash(itemName);
					System.out.println("Original Item Name: " + itemName + " | Hashed Item Name: " + hashedName);

					// Masking using randomization
					String randomizedItemName = randomizeItemName(itemName);
					System.out.println(
							"Original Item Name: " + itemName + " | Randomized Item Name: " + randomizedItemName);

					// Update the database with hashed or randomized name
					String updateSQL = "UPDATE HQ_ITEMMASTER SET ITEM_NAME = ? WHERE HQ_ITEM_CODE = ?";
					try (PreparedStatement updateStmt = connection.prepareStatement(updateSQL)) {
						updateStmt.setString(1, hashedName); // Update with hashed name or randomizedItemName
						updateStmt.setInt(2, itemCode);
						updateStmt.executeUpdate();
						System.out.println("Masked sensitive data for item code: " + itemCode);
					}
				}
			}
		}
	}

	private static String hash(String data) {
		try {
			MessageDigest digest = MessageDigest.getInstance("SHA-256");
			byte[] hashBytes = digest.digest(data.getBytes());
			StringBuilder hexString = new StringBuilder();
			for (byte b : hashBytes) {
				hexString.append(String.format("%02x", b));
			}
			return hexString.toString();
		} catch (NoSuchAlgorithmException e) {
			throw new RuntimeException("Error hashing data", e);
		}
	}

	private static String randomizeItemName(String originalName) {
		Random random = new Random();
		// Create a randomized string (length of original name)
		StringBuilder randomizedName = new StringBuilder();
		for (int i = 0; i < originalName.length(); i++) {
			// Replace each character with a random character
			char randomChar = (char) ('A' + random.nextInt(26)); // Random uppercase letter
			randomizedName.append(randomChar);
		}
		return randomizedName.toString();
	}

	private static void verifyDataMasking(Connection connection) throws SQLException {
		String selectSQL = "SELECT HQ_ITEM_CODE, ITEM_NAME FROM HQ_ITEMMASTER WHERE HQ_ITEM_CODE = ?";
		try (PreparedStatement pstmt = connection.prepareStatement(selectSQL)) {
			pstmt.setInt(1, 991793);
			try (ResultSet rs = pstmt.executeQuery()) {
				while (rs.next()) {
					int itemCode = rs.getInt("HQ_ITEM_CODE");
					String itemName = rs.getString("ITEM_NAME"); // Should be masked

					System.out.println("Item Code: " + itemCode);
					System.out.println("Item Name: " + itemName); // Should be hashed or randomized
				}
			}
		}
	}

	@Test
	public void audittrailTesting() throws IOException {

		Connection con = null;
		Statement stmt = null;
		ResultSet rs = null;

		try {
			// Step 1: Load the MySQL JDBC driver
			// Class.forName("com.mysql.cj.jdbc.Driver");
			Class.forName("oracle.jdbc.OracleDriver");

			// Step 2: Establish the connection
			con = DriverManager.getConnection(connectionUrl, audusername, password);

			// Step 3: Create a statement object
			stmt = con.createStatement();
			String query = "SELECT * FROM hq_item_conv_master";
			rs = stmt.executeQuery(query);

			java.sql.ResultSetMetaData metaData = rs.getMetaData();
			int columnCount = metaData.getColumnCount();

			// Print column names
			System.out.println("Column Names:");
			for (int i = 1; i <= columnCount; i++) {
				System.out.print(metaData.getColumnName(i) + "\t");
			}
			System.out.println();

			// Print row data
			System.out.println("Row Data:");
			while (rs.next()) {
				for (int i = 1; i <= columnCount; i++) {
					System.out.print(rs.getString(i) + "\t");
				}
				System.out.println();
			}
		} catch (ClassNotFoundException e) {
			System.out.println("JDBC Driver not found: " + e.getMessage());
		} catch (SQLException e) {
			System.out.println("SQL Error: " + e.getMessage());
		} finally {
			// Step 5: Close the resources
			try {
				if (rs != null)
					rs.close();
				if (stmt != null)
					stmt.close();
				if (con != null)
					con.close();
			} catch (SQLException e) {
				System.out.println("Error closing resources: " + e.getMessage());
			}
		}
	}

	@Test
	public void auditDataInsertion() {

		Connection connection = null;
		PreparedStatement pstmt = null;
		ResultSet rs = null;

		try {
			// Step 1: Establish a connection
			connection = DriverManager.getConnection(connectionUrl, audusername, password);
			System.out.println("Connected to the database.");

			// Step 2: Prepare the query to fetch all columns (SELECT * FROM table_name)
			String query = "SELECT * FROM HQ_ITEMMASTER"; // Replace with your table name
			pstmt = connection.prepareStatement(query);

			// Step 3: Execute the query and fetch the result set
			rs = pstmt.executeQuery();

			// Step 4: Get metadata from ResultSet
			java.sql.ResultSetMetaData rsmd = rs.getMetaData();
			int columnCount = rsmd.getColumnCount();

			// Step 5: Loop through the result set
			while (rs.next()) {
				// Loop through each column in the current row
				for (int i = 1; i <= columnCount; i++) {
					String columnName = rsmd.getColumnName(i);
					Object columnValue = rs.getObject(i);
					System.out.println(columnName + ": " + columnValue);
				}
				System.out.println("---------------------------------");
			}

		} catch (SQLException e) {
			e.printStackTrace();
		} finally {
			// Step 6: Close the resources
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
	public void SchemaValidationExample() {
		Connection connection = null;
		PreparedStatement pstmt = null;
		ResultSet rs = null;

		// Expected schema: Column name and corresponding data type as per your schema
		Map<String, String> expectedSchema = new HashMap<>();
		expectedSchema.put("HHM_HSN_CODE", "VARCHAR2");
		expectedSchema.put("HHM_GST_CODE", "NUMBER");
		expectedSchema.put("HHM_HSN_DESC", "VARCHAR2");
		expectedSchema.put("HHM_HSN_STATUS", "NUMBER");
		expectedSchema.put("HHM_TAX_SLAB_CODE", "NUMBER");
		expectedSchema.put("CRT_BY", "VARCHAR2");
		expectedSchema.put("CRT_DT_TIME", "DATE");
		expectedSchema.put("UPD_BY", "VARCHAR2");
		expectedSchema.put("UPD_DT_TIME", "DATE");

		try {
			// Step 1: Establish a connection
			connection = DriverManager.getConnection(connectionUrl, user, password);
			System.out.println("Connected to the database.");

			// Step 2: Query to fetch all columns (SELECT * FROM table_name)
			String query = "SELECT * FROM hq_hsn_mast WHERE ROWNUM = 1"; // Limit result set to 1 row
			pstmt = connection.prepareStatement(query);
			rs = pstmt.executeQuery();

			// Step 3: Get metadata from ResultSet
			java.sql.ResultSetMetaData rsmd = rs.getMetaData();
			int columnCount = rsmd.getColumnCount();

			// Step 4: Loop through each column and verify its data type
			boolean schemaMatched = true;
			for (int i = 1; i <= columnCount; i++) {
				String columnName = rsmd.getColumnName(i);
				String columnType = rsmd.getColumnTypeName(i); // Fetch the data type of the column

				// Check if the column exists in the expected schema
				if (expectedSchema.containsKey(columnName)) {
					String expectedType = expectedSchema.get(columnName);

					// Compare the fetched column type with the expected type
					if (columnType.equalsIgnoreCase(expectedType)) {
						System.out.println(
								"Data type match for column '" + columnName + "': Expected and found " + columnType);
					} else {
						System.out.println("Data type mismatch for column '" + columnName + "': Expected "
								+ expectedType + ", but found " + columnType);
						schemaMatched = false;
					}
				} else {
					System.out.println("Unexpected column found: " + columnName);
					schemaMatched = false;
				}
			}

			if (schemaMatched) {
				System.out.println("Schema validation passed. All columns match the expected data types.");
			} else {
				System.out.println("Schema validation failed. Some columns have mismatched data types.");
			}

		} catch (SQLException e) {
			e.printStackTrace();
		} finally {
			// Step 5: Close the resources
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
	public void tablestats() {
		String schemaName = "RAYMEDI_HQ";
		String tableName = "HQ_ITEMMASTER";

		try (Connection connection = DriverManager.getConnection(connectionUrl, user, password)) {
			// Check if the table exists
			String checkTableSQL = "SELECT COUNT(*) FROM all_tables WHERE owner = ? AND table_name = ?";
			try (PreparedStatement preparedStatement = connection.prepareStatement(checkTableSQL)) {
				preparedStatement.setString(1, schemaName.toUpperCase());
				preparedStatement.setString(2, tableName.toUpperCase());

				ResultSet resultSet = preparedStatement.executeQuery();
				resultSet.next();
				int count = resultSet.getInt(1);

				if (count > 0) {
					System.out.println("Table " + tableName + " exists under owner " + schemaName + ".");

					// Fetch column names and their values from all_tables
					String selectSQL = "SELECT * FROM all_tables WHERE table_name = ? AND owner = ?";
					try (PreparedStatement selectStatement = connection.prepareStatement(selectSQL)) {
						selectStatement.setString(1, tableName.toUpperCase());
						selectStatement.setString(2, schemaName.toUpperCase());

						try (ResultSet rs = selectStatement.executeQuery()) {
							// Get metadata for column names
							java.sql.ResultSetMetaData metaData = rs.getMetaData();
							int columnCount = metaData.getColumnCount();

							while (rs.next()) {
								for (int i = 1; i <= columnCount; i++) {
									String columnName = metaData.getColumnName(i);
									Object columnValue = rs.getObject(i);
									System.out.printf("%s: %s%n", columnName, columnValue);
								}
								System.out.println("---------------------------------");
							}
						}
					}
				} else {
					System.out.println("Table " + tableName + " does not exist under owner " + schemaName + ".");
				}
			}
		} catch (SQLException e) {
			e.printStackTrace();
		}

	}
	 @Test
	    public void callStoredProcedure() {
	        Connection connection = null;
	        CallableStatement callableStatement = null;

	        try {
	            // Load Oracle JDBC Driver
	            Class.forName("oracle.jdbc.driver.OracleDriver");

	            // Connect to the database
	            connection = DriverManager.getConnection(connectionUrl, user, password);

	            // Prepare the stored procedure call
	            String callProcedure = "{CALL RAYMEDI_HQ.SP_POS_SALES_ORDER_ADVICE_HDR(?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)}";
	            callableStatement = connection.prepareCall(callProcedure);

	            // Expected number of parameters
	            int parameterCount = 48;

	            // Set input parameters
	            for (int i = 1; i <= parameterCount; i++) {
	                try {
	                    switch (i) {
	                        case 1:
	                            callableStatement.setString(i, "I"); // PRM_INS_MODE
	                            break;
	                        case 2:
	                            callableStatement.registerOutParameter(i, Types.NUMERIC); // PRM_SOAH_ORD_NO (OUT parameter)
	                            break;
	                        case 3:
	                            callableStatement.setInt(i, 12345); // PRM_SOAH_ORD_CUST_CODE
	                            break;
	                        case 4:
	                            callableStatement.setInt(i, 101); // PRM_RETAIL_OUTLET_ID
	                            break;
	                        case 5:
	                            callableStatement.setInt(i, 10); // PRM_SOAH_NO_ITEMS
	                            break;
	                        case 6:
	                            callableStatement.setInt(i, 5000); // PRM_SOAH_ORD_AMOUNT
	                            break;
	                        case 7:
	                            callableStatement.setInt(i, 10); // PRM_SOAH_ROUND_AMOUNT
	                            break;
	                        case 8:
	                            callableStatement.setInt(i, 450); // PRM_SOAH_TAX_AMOUNT
	                            break;
	                        case 9:
	                            callableStatement.setInt(i, 50); // PRM_SOAH_BILL_DIS_AMOUNT
	                            break;
	                        case 10:
	                            callableStatement.setInt(i, 5000); // PRM_SOAH_GROSS_BILL_AMOUNT
	                            break;
	                        case 11:
	                            callableStatement.setString(i, ""); // PRM_SOAH_ORD_PREFIX
	                            break;
	                        case 12:
	                            callableStatement.setString(i, ""); // PRM_SOAH_PAY_TERMS
	                            break;
	                        case 13:
	                            callableStatement.setString(i, ""); // PRM_SOAH_ORD_TAG
	                            break;
	                        case 14:
	                            callableStatement.setString(i, ""); // PRM_SOAH_ORD_TYPE
	                            break;
	                        case 15:
	                            callableStatement.setInt(i, 11223); // PRM_SOAH_DEL_EMP_CODE
	                            break;
	                        case 16:
	                            callableStatement.setString(i, ""); // PRM_SOAH_DEL_ADD1
	                            break;
	                        case 17:
	                            callableStatement.setString(i, ""); // PRM_SOAH_DEL_ADD2
	                            break;
	                        case 18:
	                            callableStatement.setString(i, ""); // PRM_SOAH_DEL_ADD3
	                            break;
	                        case 19:
	                            callableStatement.setString(i, ""); // PRM_SOAH_DEL_CITY
	                            break;
	                        case 20:
	                            callableStatement.setString(i, ""); // PRM_SOAH_DEL_STATE
	                            break;
	                        case 21:
	                            callableStatement.setString(i, ""); // PRM_SOAH_DEL_COUNTRY
	                            break;
	                        case 22:
	                            callableStatement.setString(i, ""); // PRM_SOAH_DEL_LAND_MARK
	                            break;
	                        case 23:
	                            callableStatement.setInt(i, 30); // PRM_SOAH_CREDIT_DAYS
	                            break;
	                        case 24:
	                            callableStatement.setString(i, ""); // PRM_SOAH_SOH_ACK_STATUS
	                            break;
	                        case 25:
	                            callableStatement.setInt(i, 1); // PRM_HQ_SO_STATUS
	                            break;
	                        case 26:
	                            callableStatement.setString(i, ""); // PRM_SOAH_SPECIAL_NOTES
	                            break;
	                        case 27:
	                            callableStatement.setString(i, ""); // PRM_SOAH_COMMENT
	                            break;
	                        case 28:
	                            callableStatement.setDate(i, new java.sql.Date(System.currentTimeMillis())); // PRM_SOAH_DEL_DATE
	                            break;
	                        case 29:
	                            callableStatement.setString(i, ""); // PRM_SOAH_OPERATOR
	                            break;
	                        case 30:
	                            callableStatement.setString(i, ""); // PRM_SOAH_PHONE_NO
	                            break;
	                        case 31:
	                            callableStatement.setString(i, ""); // PRM_SOAH_CUSTOMER_TYPE
	                            break;
	                        case 32:
	                            callableStatement.setInt(i, 100); // PRM_DISCOUNT_AMOUNT
	                            break;
	                        case 33:
	                            callableStatement.setInt(i, 10); // PRM_DISCOUNT_PERC
	                            break;
	                        case 34:
	                            callableStatement.setInt(i, 50); // PRM_SERV_CHARGE
	                            break;
	                        case 35:
	                            callableStatement.setString(i, ""); // PRM_COUPON_INFO
	                            break;
	                        case 36:
	                            callableStatement.setString(i, ""); // PRM_SOAH_LOCAL_PHONE_NO
	                            break;
	                        case 37:
	                            callableStatement.setInt(i, 98765); // PRM_STREET_ID
	                            break;
	                        case 38:
	                            callableStatement.setString(i, ""); // PRM_TYPE_OF_CARD
	                            break;
	                        case 39:
	                            callableStatement.setString(i, ""); // PRM_CREDIT_CARD_NO
	                            break;
	                        case 40:
	                            callableStatement.setString(i, ""); // PRM_CARD_HOLDER_NAME
	                            break;
	                        case 41:
	                            callableStatement.setString(i, ""); // PRM_EXPIRY_DATE
	                            break;
	                        case 42:
	                            callableStatement.setInt(i, 100001); // PRM_RETAIL_SO_NO
	                            break;
	                        case 43:
	                            callableStatement.setString(i, ""); // PRM_CID
	                            break;
	                        case 44:
	                            callableStatement.setString(i, ""); // PRM_SOAH_PO_NO
	                            break;
	                        case 45:
	                            callableStatement.setDate(i, new java.sql.Date(System.currentTimeMillis())); // PRM_SOAH_PO_DATE
	                            break;
	                        case 46:
	                            callableStatement.setInt(i, 50); // PRM_SOAH_ADVANCE_AMT
	                            break;
	                        case 47:
	                            callableStatement.setString(i, ""); // PRM_SOAH_REF1
	                            break;
	                        case 48:
	                            callableStatement.setString(i, ""); // PRM_SOAH_REF2
	                            break;
	                       
	                        default:
	                            throw new SQLException("Unexpected parameter index: " + i);
	                    }
	                    System.out.println("Set parameter " + i + " successfully.");
	                } catch (SQLException e) {
	                    System.err.println("Error setting parameter " + i + ": " + e.getMessage());
	                    e.printStackTrace();
	                }
	            }

	            // Execute the stored procedure
	            callableStatement.execute();

	            // Retrieve the OUT parameter value
	            int orderNumber = callableStatement.getInt(2); // PRM_SOAH_ORD_NO (OUT parameter)
	            System.out.println("Generated Order Number: " + orderNumber);

	        } catch (SQLException e) {
	            // Check for specific ORA-01403 error
	            if ("ORA-01403".equals(e.getSQLState())) {
	                System.err.println("No data found: " + e.getMessage());
	            } else {
	                System.err.println("SQL Exception: " + e.getMessage());
	            }
	            e.printStackTrace();
	        } catch (ClassNotFoundException e) {
	            System.err.println("JDBC Driver not found: " + e.getMessage());
	            e.printStackTrace();
	        } finally {
	            // Close resources
	            try {
	                if (callableStatement != null) {
	                    callableStatement.close();
	                }
	                if (connection != null) {
	                    connection.close();
	                }
	            } catch (SQLException e) {
	                System.err.println("Error closing resources: " + e.getMessage());
	                e.printStackTrace();
	            }
	        }
	    }
    }

