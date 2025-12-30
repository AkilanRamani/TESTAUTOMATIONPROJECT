package jsondataparser;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class OracleCon {

	public static void main(String[] args) throws ClassNotFoundException {
		
		try (
		         
		         Connection conn = DriverManager.getConnection(
		               "jdbc:mysql://localhost:3306/sqlshackmergedemo?allowPublicKeyRetrieval=true&useSSL=false&serverTimezone=UTC",
		               "root", "root");
		               
		 
		         // Step 2: Construct a 'Statement' object called 'stmt' inside the Connection created
		         Statement stmt = conn.createStatement();
		      ) {
		         // Step 3: Write a SQL query string. Execute the SQL query via the 'Statement'.
		         //  The query result is returned in a 'ResultSet' object called 'rset'.
		         String strSelect = "select ProductID from sourceproducts";
		         System.out.println("The L statement is: " + strSelect + "\n"); // Echo For debugging
		 
		         ResultSet rset = stmt.executeQuery(strSelect);
		 
		         // Step 4: Process the 'ResultSet' by scrolling the cursor forward via next().
		         //  For each row, retrieve the contents of the cells with getXxx(columnName).
		         System.out.println("The records selected are:");
		        
		         
		            int title = rset.getInt("ProductID");  // retrieve a 'String'-cell in the row
		            double price = rset.getDouble("Price");  // retrieve a 'double'-cell in the row
		            String    qty   = rset.getString("ProductName");       // retrieve a 'int'-cell in the row
		            System.out.println(title + ", " + price + ", " + qty);
		           
		         }
		 catch(SQLException ex) {
	         ex.printStackTrace();
		       
		      } 
		      }  // Step 5: Close conn and stmt - Done automatically by try-with-resources (JDK 7)
		
			}  

	


