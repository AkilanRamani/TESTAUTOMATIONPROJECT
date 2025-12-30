package jsondataparser;

import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

import org.json.JSONArray;
import org.json.JSONObject;

public class ParseJSON3 {
	
	static JSONArray jsonArray;
	public static void main(String[] args) {
		
		
		String jsonObject =  " {\"data\":{\"parentItemList\":[\"Akilan\"],\"allowLessSp\":false,\"outlets\":\"6,4,5,7\",\"csListItem\":[{\"newSP\":\"0.0\",\"itemCode\":\"29\",\"batchNum\":\"NA\",\"oldSP\":\"81\",\"purchasePrice\":\"59.9853\",\"changeId\":\"0\",\"oldMRP\":\"81\",\"additionalAmt\":\"\",\"newMRP\":\"81\",\"subValueSP\":0,\"itemName\":\"AAVIN CURD 1 LTRS\",\"newMinSPCC\":\"0\",\"compId\":\"\",\"eanCode\":\"\",\"subValueMRP\":0,\"newMinSP\":\"0\"}]},\"message\":\"Change Selling Data Fetched successfully\",\"status\":\"success\"}\r\n"
				+ "";
				
		
		JSONObject jsonOb = new JSONObject(jsonObject);
		System.out.println(jsonOb);
		parseJson(jsonOb);
	}

		

		public static void parseJson(JSONObject jsonOb) {
			if (null != jsonOb) { // true

				Iterator<String> keys = jsonOb.keys();
				while (keys.hasNext()) {
					String key = keys.next();
					if (jsonOb.get(key) instanceof JSONObject) {
						parseJson((JSONObject) jsonOb.get(key));
					}
					if (jsonOb.get(key) instanceof JSONArray) {
						jsonArray = (JSONArray) jsonOb.get(key);
					}
					
				
					List<Object> list = 	jsonArray.toList();
					boolean b = list.isEmpty(); // true
					if(b) {
						checkFormatOfJSONKey(key, jsonOb.get(key), jsonOb);
					}
					else {
						
						for (int i = 0; i <jsonArray.length(); i++) { //i<=0
							Object jsonObj = jsonArray.get(i);
							if (jsonObj instanceof JSONObject) {
								parseJson((JSONObject) jsonObj);
							}
							if (jsonObj instanceof String) {
								checkFormatOfJSONKey(key, jsonOb.get(key), jsonOb);
							}
							if (jsonObj instanceof ArrayList) {
								parseJson((JSONObject) jsonObj);
							}
							
							checkFormatOfJSONKey(key, jsonOb.get(key), jsonOb);
						}
						// System.out.println(key);

					}
					
					checkFormatOfJSONKey(key, jsonOb.get(key), jsonOb);
				} // End Of JsonArray

			} // while Loop.
		}
		

		
		public static void checkFormatOfJSONKey(String key, Object obj, JSONObject jsonObject) {

			if (obj instanceof String) {
				System.out.println("key is  :" + key + " and value is :" + jsonObject.getString(key));

			}

			if (obj instanceof Boolean) {
				System.out.println("key is :" + key + " and value is :" + jsonObject.getBoolean(key));
			}
			if (obj instanceof Integer) {
				System.out.println("key is  :" + key + " and value is :" + jsonObject.getInt(key));
			}
			if (obj instanceof Long) {
				System.out.println("key is :" + key + " and value is :" + jsonObject.getLong(key));
			}
			if (obj instanceof BigDecimal) {
				System.out.println("key is :" + key + " and value is :" + jsonObject.getBigDecimal(key));
			}
			if (obj instanceof BigInteger) {
				System.out.println("key is :" + key + " and value is :" + jsonObject.getBigInteger(key));
			}

			
			 // if (obj instanceof Number) { 
				//  System.out.println("key is :" + key +  " and value is :" + jsonObject.getNumber(key)); }
			 

			if (obj instanceof Double) {
				System.out.println("key is  :" + key + " and value is :" + jsonObject.getDouble(key));
			}

		}
	}

