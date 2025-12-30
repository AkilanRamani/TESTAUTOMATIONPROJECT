package javascriptexecutordemo;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import org.json.JSONArray;
import org.json.JSONObject;

public class StringToListArray {

	public static void main(String[] args) {

		/*
		 * String s = ""; String[] array = s.split(""); System.out.println(array[0]);
		 * //E Refers to the Type of an Element that is to be passed on to the of method
		 * List<String> list = List.of(array); System.out.println(list);
		 * 
		 * List<String> List = new ArrayList<String>(Arrays.asList(s.split("")));
		 * System.out.println(List);
		 */

		String a = " {\r\n"
				+ "    \"Name\": \"crunchify.com\",\r\n"
				+ "    \"Author\": \"App Shah\",\r\n"
				+ "    \"Company List\": [\"a\" , \"b\"]\r\n"
				+ "}";

		JSONObject jsonobject = new JSONObject(a);
		JSONArray jsonarray = (JSONArray) jsonobject.get("Company List");
		List<Object> list = jsonarray.toList();
		System.out.println(list);
		boolean b = list.isEmpty();
		System.out.println(b);
		
		if(b) {
			System.out.println("Test");
		}
		else {

			System.out.println("Not a Test");
			
			
		}
	
		
	}

}
