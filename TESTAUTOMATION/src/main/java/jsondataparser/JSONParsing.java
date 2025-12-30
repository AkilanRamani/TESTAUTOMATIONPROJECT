package jsondataparser;

import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.Iterator;
import java.util.List;

import org.json.JSONArray;
import org.json.JSONObject;

public class JSONParsing {

	static Object key1;
	static Iterator<String> keys;
	
	static Iterator<String> iterator;
	// static Object obj;
	static Object object;

	static String key15;

	public static void main(String[] args) {
		String jsonObject = "{\r\n"
				+ "    \"address\": {\r\n"
				+ "        \"zipcode\": 95014,\r\n"
				+ "        \"city\": \"San Jose\",\r\n"
				+ "        \"Street\": \"El Camino Real\"\r\n"
				+ "    },\r\n"
				+ "       \r\n"
				+ "    \"data\":{\r\n"
				+ "    \"phoneNumbers\": [\"Akshaya\" , \"Akilan\"],\r\n"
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
				+ "    }";
		JSONObject jsonOb = new JSONObject(jsonObject);
		// System.out.println(jsonOb);

		
		parseJson(jsonOb);
		parseStringArray(jsonOb);
		parseEmptyArrayDatas(jsonOb);
	
		
		
		
		

	}

	

	
	public static void parseEmptyArrayDatas(JSONObject jsonobject) {
		if (null != jsonobject) {

			iterator = jsonobject.keys();
			while (iterator.hasNext()) {
				String key = iterator.next();

				System.out.println(key);
				 Object object = jsonobject.get(key);
				 System.out.println(object);

				if (jsonobject.get(key) instanceof JSONObject) {

					object = jsonobject.get(key);

					System.out.println("The val is :" + object);

					while (iterator.hasNext()) { // true => data
						key15 = iterator.next();

						System.out.println(key15);

						// key1 = iterator.next();

						System.out.println("The key  is :" + key15);
						object = jsonobject.get(key15);

						System.out.println("The value  is : " + object);

						if (jsonobject.get(key15) instanceof JSONObject) {
							

							JSONObject o = (JSONObject) jsonobject.get(key15);

							System.out.println("The object value  is " + o);
							iterator = o.keys();
							while (iterator.hasNext()) {
								key15 = iterator.next();
								System.out.println("the key is : " + key15);

								Class<? extends String> c = key15.getClass();
								System.out.println(c.getCanonicalName());

								if (key15 instanceof Object) {

									JSONArray array = o.getJSONArray(key15);
									System.out.println("The array is : " + array);

									List<Object> list = array.toList();
									boolean validatearraylist = list.isEmpty();
									System.out.println(validatearraylist);
									int arraysize = list.size();

									System.out.println(arraysize);

									if (!validatearraylist && arraysize != 0) {
										for (int i = 0; i < arraysize; i++) {

											Object objvalues = list.get(i);
											System.out.println(objvalues);
											checkFormatOfJsonArray(key15, array, objvalues);

										}

									} else if (validatearraylist && list.size() == 0) {

										checkFormat(key15, array, o);
										//checkFormatOfJsonArray(key1, array, object);
										
										

									}
										
										
										
										

									}

								}

							}

						}

					}
				}
			}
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

	/*
	 * private static void checkTypeOfNodeKey12(String key12, Object obj) {
	 * 
	 * System.out.println("The key is  :" + key12 + " and the value is:" + obj);
	 * 
	 * }
	 */

	private static void checkFormatOfJsonArray(String key12, JSONArray array, Object objvalues) {
		if (array instanceof JSONArray) {
			System.out.println("key is  :" + key12 + " and value is :" + objvalues);
		}

	}

	@SuppressWarnings("unused")
	private static void checkTypeOfNodeKey(String key1, Object keyval, JSONObject o) {

		if (keyval instanceof Object) {

			System.out.println("key is  :" + key1 + " and value is :" + o.get(key1));

		}

	}

	@SuppressWarnings("unused")
	private static void checkTypeOfNodeKey1(String key, JSONObject o, Object obj) {

		System.out.println("The key is   : " + key + " and the Object value is :" + obj);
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

		//if (obj instanceof Number) {
		// System.out.println("key is :" + key + " and value is :" + jsonObject.getNumber(key));
		 //}

	//	if (obj instanceof Double) {
			//System.out.println("key is  :" + key + " and value is :" + jsonObject.getDouble(key));
		}

	
	public static void checkFormat(String key, JSONArray array, JSONObject obj) {

		if (key instanceof Object) {

			JSONArray jsonArray = (JSONArray) obj.get(key);
			
			// System.out.println(jsonArray);

			List<Object> list = jsonArray.toList();
			System.out.println(list); 
			boolean b = list.isEmpty();
			if (!b) {

				System.out.println("key is  :" + key + " and value is :" + array);

			}
			else {
				
				System.out.println(" value is  empty");
			}
		}

	}
	
	@SuppressWarnings("unused")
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
	public static void checkFormatOfJsonArray(String key, Object Object) {

		if (key instanceof Object) {
			System.out.println("key is  :" + key + " and value is :" + Object);

		}
	}

}
