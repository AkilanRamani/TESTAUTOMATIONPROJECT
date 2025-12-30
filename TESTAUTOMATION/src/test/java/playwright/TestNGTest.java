package playwright;

import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.Iterator;
import java.util.List;

import org.json.JSONArray;
import org.json.JSONObject;
import org.testng.annotations.Test;

public class TestNGTest {
	

	String json = "{\r\n" + "  \"data\" : {\r\n" + "    \"outlets\" : \"6,4,5,7\",\r\n"
			+ "    \"csListItem\" : [ {\r\n" + "      \"itemCode\" : \"29\",\r\n"
			+ "      \"itemName\" : \"AAVIN CURD 1 LTRS\",\r\n" + "      \"oldMRP\" : \"81\",\r\n"
			+ "      \"newMRP\" : \"81\",\r\n" + "      \"oldSP\" : \"81\",\r\n" + "      \"newSP\" : \"0.0\",\r\n"
			+ "      \"compId\" : \"\",\r\n" + "      \"purchasePrice\" : \"59.9853\",\r\n"
			+ "      \"batchNum\" : \"NA\",\r\n" + "      \"eanCode\" : \"\",\r\n"
			+ "      \"newMinSP\" : \"0\",\r\n" + "      \"newMinSPCC\" : \"0\",\r\n"
			+ "      \"additionalAmt\" : \"\",\r\n" + "      \"changeId\" : \"0\",\r\n"
			+ "      \"subValueMRP\" : 0.0,\r\n" + "      \"subValueSP\" : 0.0\r\n" + "    } ],\r\n"
			+ "    \"parentItemList\" : [ ],\r\n" + "    \"allowLessSp\" : false\r\n" + "  },\r\n"
			+ "  \"status\" : \"success\",\r\n" + "  \"message\" : \"Change Selling Data Fetched successfully\"\r\n"
			+ "}\r\n" + "";

	
	static JSONObject obj;
	
	
	@Test
	public void parseJSONDataInDynamicWay() {

		JSONObject jsonOb = new JSONObject(json);
		System.out.println(jsonOb);
		parseJson(jsonOb);
		parseStringArray(jsonOb);
		parseEmptyArrayData(jsonOb);
		parseEmptyArrayDataFromArray(jsonOb);
		
	}
	@Test
	public void parseJsonDataType1() {

		 obj = new JSONObject(json);
		String pageName = obj.getJSONObject("data").getString("outlets");
		JSONObject object = obj.getJSONObject("data");

		System.out.println(pageName);

		JSONArray arr = object.getJSONArray("csListItem");
		for (int i = 0; i < arr.length(); i++) {
			String iemcode = arr.getJSONObject(i).getString("itemCode");
			String itemname = arr.getJSONObject(i).getString("itemName");
			String oldmrp = arr.getJSONObject(i).getString("oldMRP");
			String newmrp = arr.getJSONObject(i).getString("newMRP");
			String oldsp = arr.getJSONObject(i).getString("oldSP");
			String newsp = arr.getJSONObject(i).getString("newSP");
			String compid = arr.getJSONObject(i).getString("compId");
			String purchaseprice = arr.getJSONObject(i).getString("purchasePrice");
			String batchnum = arr.getJSONObject(i).getString("batchNum");
			String eancode = arr.getJSONObject(i).getString("eanCode");
			String newMinSp = arr.getJSONObject(i).getString("newMinSP");
			String newMinSpcc = arr.getJSONObject(i).getString("newMinSPCC");
			String additionalamt = arr.getJSONObject(i).getString("additionalAmt");
			String changeid = arr.getJSONObject(i).getString("changeId");
			int subvaluemrp = arr.getJSONObject(i).getInt("subValueMRP");
			int subvaluesp = arr.getJSONObject(i).getInt("subValueSP");

			System.out.println(iemcode);
			System.out.println(itemname);
			System.out.println(oldmrp);
			System.out.println(newmrp);
			System.out.println(oldsp);
			System.out.println(newsp);
			System.out.println(compid);
			System.out.println(purchaseprice);
			System.out.println(batchnum);
			System.out.println(eancode);
			System.out.println(newMinSp);
			System.out.println(newMinSpcc);
			System.out.println(additionalamt);
			System.out.println(changeid);
			System.out.println(subvaluemrp);
			System.out.println(subvaluesp);

		}
		JSONArray array = obj.getJSONObject("data").getJSONArray("parentItemList");
		boolean value = obj.getJSONObject("data").getBoolean("allowLessSp");
		System.out.println(value);
		System.out.println(array);

		String status = obj.getString("status");
		String message = obj.getString("message");
		System.out.println(status);
		System.out.println(message); 
	
		
		

	}
	
	@Test
	public void parseJsonDataType2() {
		obj = new JSONObject(json);
		String pageName = obj.getJSONObject("data").getString("outlets");
		JSONObject object = obj.getJSONObject("data");

		System.out.println(pageName);

		JSONArray arr = object.getJSONArray("csListItem");

		Iterator<Object> iterator = arr.iterator();

		while (iterator.hasNext()) {

			Object obj = iterator.next();
			System.out.println(obj);
		}

		JSONArray array = obj.getJSONObject("data").getJSONArray("parentItemList");
		boolean value = obj.getJSONObject("data").getBoolean("allowLessSp");
		System.out.println(value);
		System.out.println(array);

		String status = obj.getString("status");
		String message = obj.getString("message");
		System.out.println(status);
		System.out.println(message);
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

				 System.out.println(key);
				Object object = jsonobject.get(key);
				System.out.println(object);

				if (jsonobject.get(key) instanceof JSONObject) {

					JSONObject o = (JSONObject) jsonobject.get(key);

					 System.out.println(o);
					Iterator<String> iterator = o.keys();
					String key1 = iterator.next();
					 System.out.println(key1);
					if (key1 instanceof Object) {
						

						JSONArray jsonArray = (JSONArray) o.get(key1);
						System.out.println(jsonArray);
						List<Object> listarray = jsonArray.toList();
						System.out.println(listarray);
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

			boolean value = listarray.isEmpty();//true
			if (value) {

				System.out.println("key is  :" + k + " and value is :" + listarray);
			} else {
				System.out.println(" the key :" + k + " and value is :" + listarray + "and DoesNot contain an Empty value");
			}

		}

	}
	
	
	
	}


