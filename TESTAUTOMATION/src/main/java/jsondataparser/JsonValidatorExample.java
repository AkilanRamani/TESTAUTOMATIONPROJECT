package jsondataparser;


import java.io.FileInputStream;
import java.io.InputStream;
import java.util.Set;

import org.everit.json.schema.Schema;
import org.everit.json.schema.loader.SchemaLoader;
import org.json.JSONObject;
import org.json.JSONTokener;




public class JsonValidatorExample  {
	
	 public static void main(String[] args) throws Exception {
	        // Load JSON schema from file
	        try ( FileInputStream schemaInputStream = new FileInputStream("C:\\Users\\akilan-18633\\Desktop\\WorkSpace\\TESTAUTOMATION\\data\\dataschema.json")) {
	            JSONObject rawSchema = new JSONObject(new JSONTokener(schemaInputStream));
	            Schema schema = SchemaLoader.load(rawSchema);

	            // Load JSON data from file
	            try (InputStream dataInputStream = new FileInputStream("C:\\Users\\akilan-18633\\Desktop\\WorkSpace\\TESTAUTOMATION\\data\\data.json")) {
	                JSONObject jsonData = new JSONObject(new JSONTokener(dataInputStream));

	                // Validate JSON against schema
	                schema.validate(jsonData);
	                System.out.println("Validation successful!");

	}
	    
	        }
	 }
}

	
	

