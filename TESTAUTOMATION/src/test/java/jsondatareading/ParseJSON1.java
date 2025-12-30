package jsondatareading;



import org.json.JSONArray;
import org.json.JSONObject;

public class ParseJSON1 {

	static JSONObject obj;

	 public static void main(String args[]){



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
}
