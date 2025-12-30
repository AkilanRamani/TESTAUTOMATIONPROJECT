package tests;

import org.json.JSONObject;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.node.ObjectNode;

public class StringValArrayPrint {

	public static void main(String[] args) {
	/*	String[] keyValue = null ;
		 String[] array = {
				  "catValueCode="};
		for (String pair : array) {
            // Split the pair into key and value
            keyValue = pair.split("=", 2);

	}
		for (String value : keyValue) {
            System.out.println(value);
        }

		JSONObject jsonObject = new JSONObject();

		// Add elements to the JSONObject using put
		jsonObject.put("key1", "value1");
		jsonObject.put("key2", 123);
		jsonObject.put("key3", true);
		
		System.out.println(jsonObject); */
		
		ObjectMapper mapper = new ObjectMapper();

        // Create an ObjectNode to build JSON object 
        ObjectNode jsonNode = mapper.createObjectNode();
		String s1="Category= ";
	String a[]=	s1.split("=", 2);
	int length = a.length;
	System.out.println(length);
	if(length==2) {
		 jsonNode.put(a[0], a[1]);
		for(String w:a){  
			System.out.println(w);  
			}  
}
	System.out.println(jsonNode.toString());
}
}