package jsondataparser;

import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.Iterator;
import java.util.List;

import org.json.JSONArray;
import org.json.JSONObject;

public class DynamicJsonDataParsing {

	public static void main(String[] args) {

		String jsonObject = "{\r\n"
				+ "  \"data\" : {\r\n"
				+ "    \"outlets\" : \"6,4,5,7\",\r\n"
				+ "    \"csListItem\" : [ {\r\n"
				+ "      \"itemCode\" : \"29\",\r\n"
				+ "      \"itemName\" : \"AAVIN CURD 1 LTRS\",\r\n"
				+ "      \"oldMRP\" : \"81\",\r\n"
				+ "      \"newMRP\" : \"81\",\r\n"
				+ "      \"oldSP\" : \"81\",\r\n"
				+ "      \"newSP\" : \"0.0\",\r\n"
				+ "      \"compId\" : \"\",\r\n"
				+ "      \"purchasePrice\" : \"59.9853\",\r\n"
				+ "      \"batchNum\" : \"NA\",\r\n"
				+ "      \"eanCode\" : \"\",\r\n"
				+ "      \"newMinSP\" : \"0\",\r\n"
				+ "      \"newMinSPCC\" : \"0\",\r\n"
				+ "      \"additionalAmt\" : \"\",\r\n"
				+ "      \"changeId\" : \"0\",\r\n"
				+ "      \"subValueMRP\" : 0.0,\r\n"
				+ "      \"subValueSP\" : 0.0\r\n"
				+ "    } ],\r\n"
				+ "    \"parentItemList\" : [],\r\n"
				+ "    \"allowLessSp\" : false\r\n"
				+ "  },\r\n"
				+ "  \"status\" : \"success\",\r\n"
				+ "  \"message\" : \"Change Selling Data Fetched successfully\"\r\n"
				+ "}\r\n"
				+ "\r\n"
				+ "";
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

				}

				checkFormatOfJSONKey(key, jsonOb.get(key), jsonOb);
			}

		}
	}

	public static void parseStringArray(JSONObject jsonobject) {
		if (null != jsonobject) {

			Iterator<String> keys = jsonobject.keys();
			while (keys.hasNext()) {
				String key = keys.next();
				if (jsonobject.get(key) instanceof JSONArray) {
					JSONArray jsonArray = (JSONArray) jsonobject.get(key);

					for (int i = 0; i < jsonArray.length(); i++) { // 0 < =0
						Object obj = jsonArray.get(i);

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

				if (jsonobject.get(key) instanceof JSONArray) {

					JSONArray jsonArray = (JSONArray) jsonobject.get(key);

					checkFormatOfArray(key, jsonArray, jsonobject);

				}

			}
		}
	}

	public static void parseEmptyArrayData(JSONObject jsonobject) {
		if (null != jsonobject) {

			Iterator<String> keys = jsonobject.keys();
			while (keys.hasNext()) {
				String key = keys.next();

				Object obj = jsonobject.get(key);
				System.out.println(obj);

				if (jsonobject.get(key) instanceof JSONObject) {

					JSONObject o = (JSONObject) jsonobject.get(key);

					Iterator<String> iterator = o.keys();
					String key1 = iterator.next();

					if (key1 instanceof Object) {

						JSONArray jsonArray = (JSONArray) o.get(key1);

						List<Object> listarray = jsonArray.toList();

						boolean emptyarray = listarray.isEmpty();
						if (emptyarray == true && listarray.size() == 0) {

							checkFormat(key1, listarray, o);

						}
						int jsonarraylength = jsonArray.length();

						for (int i = 0; i < jsonarraylength; i++) { // 0<=0
							Object jsonobj = jsonArray.get(i);
							System.out.println(jsonobj);
							checkFormatOfArray(key1, jsonArray, o);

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

		if (key instanceof String ) {

			System.out.println("key is  :" + key + " and value is :" + Object);

		} else {

			System.out.println("key is  :" + key + " value is  empty:" + Object);
		}

	} 

	public static void checkFormatOfArray(String key, JSONArray array, JSONObject obj) {

		if (array instanceof JSONArray && obj instanceof JSONObject  ) {

			JSONArray jsonArray = (JSONArray) obj.get(key);

			List<Object> list = jsonArray.toList();
			System.out.println(list);
			boolean b = list.isEmpty(); // true
			if (!b) {

				System.out.println("The key Node  is  :" + key + " and value of the Node is :" + array);

			} else {

				System.out.println("The key Node is   :" + key + " value of the Node is :" + array);
			}
		}

	}

	private static void checkFormat(String k, List<Object> listarray, JSONObject o) {
		if (listarray instanceof List) {

			boolean value = listarray.isEmpty();
			if (value) {

				System.out.println("The key Node is  :" + k + " and value is :" + listarray);
			} else {
				System.out.println("The key Node is  :" + k + " does not contain an empty value");
			}

		}

	}

}
