package javascriptexecutordemo;

import java.io.File;
import java.io.IOException;

import com.fasterxml.jackson.core.JsonGenerationException;
import com.fasterxml.jackson.databind.JsonMappingException;
import com.fasterxml.jackson.databind.ObjectMapper;

public class GFG {

	public static void main(String[] args) {
		 ObjectMapper mapper = new ObjectMapper();
		 
	        // creates an employee instance.
	        Employee employee = generateEmployee();
	 
	        // java object to json
	 
	        // Try block to check for exceptions
	        try {
	 
	            // Serializes the java object to json and
	            // creates a file in src/main/resources
	        
	            mapper.writeValue(
	                new File(
	                    "C:\\Users\\akilan-18633\\Desktop\\WorkSpace\\TESTAUTOMATION\\data\\emp.json"),
	                employee);
	 
	            // Creating a json string
	            String empJson
	                = mapper.writeValueAsString(employee);
	 
	            // Print and display
	            System.out.println(empJson);
	 
	            // Pretty print
	            String empJsonPrettyPrint
	                = mapper.writerWithDefaultPrettyPrinter()
	                      .writeValueAsString(employee);
	 
	            System.out.println("Pretty print format");
	            System.out.println(empJsonPrettyPrint);
	        }
	 
	        // Catch block 2
	        // Catch block to handle exceptions
	        // related to json generation
	        catch (JsonGenerationException e) {
	 
	            // Print the exception along with line number
	            // using printStackTrace() method
	            e.printStackTrace();
	        }
	 
	        // Catch block 2
	        // Catch block to handle exceptions
	        // related to json mapping
	        catch (JsonMappingException e) {
	            e.printStackTrace();
	        }
	 
	        // Catch block 3
	        // Catch block to handle basic exceptions
	        catch (IOException e) {
	            e.printStackTrace();
	        }
	 
	       
	    }
	 
	    private static Employee generateEmployee()
	    {
	 
	        Employee employee = new Employee();
	        employee.setId("e01010");
	        employee.setName("Jane");
	        employee.setDeptName("Sales");
	        employee.setSalary(100000.00);
	 
	        return employee;
	    }

	}


