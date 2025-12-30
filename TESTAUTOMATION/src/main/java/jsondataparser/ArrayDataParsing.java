package jsondataparser;



import java.util.Iterator;
import java.util.List;


import org.json.JSONArray;
import org.json.JSONObject;

public class ArrayDataParsing {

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

		// parseStringArray(jsonOb);
		parseEmptyArrayDatas(jsonOb);
		// parseEmptyArrayDataFromArray(jsonOb);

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
	

	private static void checkFormatOfJsonArray(String key12, JSONArray array, Object objvalues) {
		if (array instanceof JSONArray) {
			System.out.println("key is  :" + key12 + " and value is :" + objvalues);
		}

	}

	public static void checkFormat(String key, JSONArray array, JSONObject obj ) {

		if (key instanceof Object && array instanceof JSONArray ) {

			JSONArray jsonArray = (JSONArray) obj.get(key);

			// System.out.println(jsonArray);

			List<Object> list = jsonArray.toList();
			System.out.println(list); 
			boolean b = list.isEmpty();// true 
			if (b) {

				System.out.println("key is  " + key + " and value is :" + array);

			} else {

				System.out.println("key is  :" + key + " and value is :" + array);
				
			}
		}

	}

	public static void checkFormat1(String key, JSONArray array, JSONObject obj) {

		if (array instanceof Object && key instanceof Object) {

			JSONArray jsonArray = (JSONArray) obj.get(key);

			 System.out.println(jsonArray);

			List<Object> list = jsonArray.toList();
			//System.out.println(list);
			boolean b = list.isEmpty();  // true
			if (b) { 

				System.out.println("Value is Empty");

			} else {

				System.out.println("key is  :" + key + " and value is :" + array);
			}
		}

	}

}
