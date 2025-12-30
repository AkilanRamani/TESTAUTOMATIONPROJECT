package jsondataparser;

import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.Iterator;
import java.util.List;

import org.json.JSONArray;
import org.json.JSONObject;

public class datajson {

	public static void main(String[] args) {
		String jsonobj = "{\r\n"
				+ "    \"data\":{\r\n"
				+ "    \"phoneNumbers\": [\"akilan\" , \"akshaya\"],\r\n"
				+ "    }\r\n"
				+ "}";
				
				JSONObject jsonOb = new JSONObject(jsonobj);
				//System.out.println(jsonOb);
				
				//parseStringArray(jsonOb);
				parseEmptyArrayData(jsonOb);
				//parseEmptyArrayDataFromArray(jsonOb);

			}

			
			/*public static void parseStringArray(JSONObject jsonobject) {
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
			} */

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

						// System.out.println(key);
						Object object = jsonobject.get(key);
						//System.out.println(object);

						if (jsonobject.get(key) instanceof JSONObject) {

							JSONObject o = (JSONObject) jsonobject.get(key);

						//	 System.out.println(o);
							Iterator<String> iterator = o.keys();
							String key1 = iterator.next();
							// System.out.println(key1);
							if (key1 instanceof Object) {
								

								JSONArray jsonArray = (JSONArray) o.get(key1);
								//System.out.println(jsonArray);
								List<Object> listarray = jsonArray.toList();
								//System.out.println(listarray);
								boolean emptyarray = listarray.isEmpty();
								if (emptyarray == true && listarray.size() == 0) {

									checkFormat(key1, listarray, o);

								}
								int jsonarraylength = jsonArray.length();
								//System.out.println(jsonarraylength);

								for (int i = 0; i < jsonarraylength; i++) { // 0<=0
									Object jsonObj = jsonArray.get(i);
									//System.out.println(jsonObj);
									checkFormat(key1, jsonArray, o);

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
					System.out.println("key is1  :" + key + " and value is :" + Object);

				}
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
			
			private static void checkFormat(String k, List<Object> listarray, JSONObject o) {
				if (listarray instanceof Object) {

					boolean value = listarray.isEmpty();
					if (value) {

						System.out.println("key is 90 :" + k + " and value is :" + listarray);
					} else {
						System.out.println(" the key :" + k + " doesnot contain an empty value");
					}

				}


	}

}
