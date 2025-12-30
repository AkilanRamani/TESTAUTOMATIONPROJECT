package jsondataparser;

import java.math.BigDecimal;
import java.math.BigInteger;

import java.util.Iterator;
import java.util.List;

import org.json.JSONArray;
import org.json.JSONObject;

public class Main1 {
	
	static Integer integer;
	
	
	public static void main(String[] args) {

		String jsonObject = "{\r\n"
				+ "    \"permanent\": true,\r\n"
				+ "    \"name\": \"Pankaj Kumar\",\r\n"
				+ "    \"id\": 123,\r\n"
				+ "    \"address\": {\r\n"
				+ "        \"zipcode\": 95014,\r\n"
				+ "        \"city\": \"San Jose\",\r\n"
				+ "        \"Street\": \"El Camino Real\"\r\n"
				+ "    },\r\n"
				+ "        \"role\": \"Developer\",\r\n"
				+ "        \"data\": {\r\n"
				+ "    \"phoneNumbers\": [\"Akshay\" , \"Akilan\"],\r\n"
				+ "\r\n"
				+ "    },\r\n"
				+ "    \"previous\": [\r\n"
				+ "        {\r\n"
				+ "            \"name\": \"xyz\",\r\n"
				+ "            \"years\": 2\r\n"
				+ "        },\r\n"
				+ "        {\r\n"
				+ "            \"name\": \"avf\",\r\n"
				+ "            \"years\": 3\r\n"
				+ "        }\r\n"
				+ "    ]\r\n"
				+ "    }\r\n"
				+ "}\r\n"
				+ "}";
		JSONObject jsonOb = new JSONObject(jsonObject);
		System.out.println(jsonOb);
		parseJson(jsonOb);
		parseStringArray(jsonOb);
		parseEmptyArrayData(jsonOb);
		parseEmptyArrayDataFromArray(jsonOb);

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
					JSONArray jsonArray = (JSONArray) jsonOb.get(key);
					for (int i = 0; i < jsonArray.length(); i++) {
						Object jsonObj = jsonArray.get(i);
						if (jsonObj instanceof JSONObject) {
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

	public static void parseStringArray(JSONObject jsonobject) {
		if (null != jsonobject) {

			Iterator<String> keys = jsonobject.keys();
			while (keys.hasNext()) {
				String key = keys.next();
				// System.out.println(key);
				if (jsonobject.get(key) instanceof JSONArray) {
					JSONArray jsonArray = (JSONArray) jsonobject.get(key);
					// int a = jsonArray.length();
					for (int i = 0; i <jsonArray.length(); i++) { // 0 < =0
						Object obj = jsonArray.get(i);
						// System.out.println(obj);

						checkFormatOfJsonArray(key, obj);

					}
				}
			}
		}
	}

	public static void parseEmptyArrayDataFromArray(JSONObject jsonobject) {
		if (null != jsonobject) {

			Iterator<String> keys = jsonobject.keys();
			while (keys.hasNext()) {
				String key = keys.next();

				// System.out.println(key);

				if (jsonobject.get(key) instanceof JSONArray) {

					JSONArray jsonArray = (JSONArray) jsonobject.get(key);
					//List<Object> object = jsonArray.toList();
					//ArrayList<Object> obj = new ArrayList<Object>();

					//if (object == obj) {
					 //for (int i = 0; i <jsonArray.length(); i++) {
						// Object object = jsonArray.get(i);

						// System.out.println("key is :" + key + " and value is :" + jsonArray);

						// System.out.println("key is :" + key + " and value is :" + object);
						checkFormat(key, jsonArray, jsonobject);

					}

				}
			}
		}
	public static void parseEmptyArrayData(JSONObject jsonobject) {
		if (null != jsonobject) {

			Iterator<String> keys = jsonobject.keys();
			while (keys.hasNext()) {
				String key = keys.next();

				//System.out.println(key);
				Object object = jsonobject.get(key);
				//System.out.println(object);

				if (jsonobject.get(key) instanceof JSONObject) {

					JSONObject o = (JSONObject) jsonobject.get(key);

					// System.out.println(o);
					Iterator<String> iterator = o.keys();
					String key1 = iterator.next();
					//System.out.println("The key is :" + key1);
					
					
					if (object instanceof Integer) {
						int numvalue = (int) o.get(key1);
						Integer integer = (Integer) numvalue;
						//System.out.println(integer);
					}
					else {
					//if (key1 instanceof Object) {
						//System.out.println("akilan");
						//int numvalue = (int) o.get(key1);
						//Integer integer = (Integer) numvalue;
						if(integer instanceof Integer) {
							
						
						JSONArray jsonArray = (JSONArray) o.get(key1);

						//System.out.println(jsonArray);
						List<Object> listarray = jsonArray.toList();
						//System.out.println(listarray);
						boolean emptyarray = listarray.isEmpty();
						if (emptyarray == true && listarray.size() == 0) {

							checkFormat(key1, listarray, o);

						}
						int jsonarraylength = jsonArray.length();
						System.out.println(jsonarraylength);

						for (int i = 0; i < jsonarraylength; i++) { // 0<=0
							Object jsonObj = jsonArray.get(i);
							System.out.println(jsonObj);
							checkFormat(key1, jsonArray, o);

						}

					}
				}
			}
		}
	}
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
		// System.out.println("key is :" + key + " and value is :" +
		// jsonObject.getNumber(key)); }

		if (obj instanceof Double) {
			System.out.println("key is  :" + key + " and value is :" + jsonObject.getDouble(key));
		}

	}

	
	public static void checkFormatOfJsonArray(String key, Object Object) {

		if (key instanceof Object) {
			System.out.println("key is  :" + key + " and value is :" + Object);

		}
	}

	public static void checkFormat(String key, JSONArray array, JSONObject obj) {

		if (key instanceof Object) {

			JSONArray jsonArray = (JSONArray) obj.get(key);
			
			// System.out.println(jsonArray);

			List<Object> list = jsonArray.toList();
			//System.out.println(list);
			boolean b = list.isEmpty();
			if (!b) {

				System.out.println("key is  :" + key + " and value is :" + array);

			}
			else {
				
				System.out.println(" value is  empty");
			}
		}

	}
	
	private static void checkFormat(String k, List<Object> listarray, JSONObject o) {
		if (listarray instanceof Object) {

			boolean value = listarray.isEmpty();
			if (value) {

				System.out.println("key is  :" + k + " and value is :" + listarray);
			} else {
				System.out.println(" the key :" + k + " doesnot contain an empty value");
			}

		}

	}
	
	
}