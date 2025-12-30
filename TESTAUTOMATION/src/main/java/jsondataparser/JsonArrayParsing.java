package jsondataparser;

import java.io.IOException;
import java.util.Arrays;
import java.util.List;

import com.fasterxml.jackson.databind.ObjectMapper;

public class JsonArrayParsing {

	public static void main(String[] args) {
		 String json = "[\"string1\", \"string2\", \"string3\"]";

	        ObjectMapper objectMapper = new ObjectMapper();

	        try {
	            // Deserialize JSON array of strings
	            List<String> strings = Arrays.asList(objectMapper.readValue(json, String[].class));

	            // Now you can use 'strings' list which contains the parsed strings
	            for (String str : strings) {
	                System.out.println(str);
	            }
	        } catch (IOException e) {
	            e.printStackTrace();
	        }
	    }

	}


