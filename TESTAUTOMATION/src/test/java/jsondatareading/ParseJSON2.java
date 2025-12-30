package jsondatareading;

import java.util.Iterator;

import org.json.JSONArray;
import org.json.JSONObject;

public class ParseJSON2 {
	static JSONObject obj;

	public static void main(String args[]) {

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
				+ "}";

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

}
