package jsondataparser;

import java.util.Iterator;

import org.json.JSONArray;
import org.json.JSONObject;

public class ParseString {

	public static void main(String[] args) {
		String json = " {\r\n"
				+ "   \"phoneNumbers\":[\r\n"
				+ "      \"akilan\",\r\n"
				+ "      \"akshaya\"\r\n"
				+ "   ]\r\n"
				+ "}";
		JSONObject jsonOb = new JSONObject(json);
		//System.out.println(jsonOb);
		parseStringArray(jsonOb);
		
	}
		public  static  void parseStringArray(JSONObject jsonobject) {
		if (null != jsonobject) {

			Iterator<String> keys = jsonobject.keys();
			while (keys.hasNext()) {
				String key = keys.next();
			//	System.out.println(key);
				if (jsonobject.get(key) instanceof JSONArray) {
					JSONArray jsonArray = (JSONArray)	jsonobject.get(key);
					for (int i = 0; i < jsonArray.length(); i++) {
						String obj = (String)jsonArray.get(i);
						//System.out.println(obj);
						checkFormat(key , obj);
						
				

	}
}
			}
		}
		}
	public static void checkFormat(String key , String Object ) {
			
			if (key instanceof Object) {
				System.out.println("key is  :" + key + " and value is :" + Object);

	
			}
	}
}
			
		
		