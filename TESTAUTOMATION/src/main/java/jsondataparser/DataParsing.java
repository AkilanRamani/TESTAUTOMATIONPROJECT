package jsondataparser;

import java.util.Iterator;
import java.util.List;

import org.json.JSONArray;
import org.json.JSONObject;

public class DataParsing {
	
	public static void main(String[] args) {
		String jsonObject = "{\r\n" + "    \"permanent\": true,\r\n" + "    \"name\": \"Pankaj Kumar\",\r\n"
				+ "    \"id\": 123,\r\n" + "    \"address\": {\r\n" + "        \"zipcode\": 95014,\r\n"
				+ "        \"city\": \"San Jose\",\r\n" + "        \"Street\": \"El Camino Real\"\r\n" + "    },\r\n"
				+ "        \"role\": \"Developer\",\r\n" + "        \"data\": {\r\n"
				+ "    \"phoneNumbers\": [\"Akshay\" , \"Akilan\"],\r\n" + "\r\n" + "    },\r\n"
				+ "    \"previous\": [\r\n" + "        {\r\n" + "            \"name\": \"xyz\",\r\n"
				+ "            \"years\": 2\r\n" + "        },\r\n" + "        {\r\n"
				+ "            \"name\": \"avf\",\r\n" + "            \"years\": 3\r\n" + "        }\r\n" + "    ]\r\n"
				+ "    }\r\n" + "}\r\n" + "}";
		JSONObject jsonOb = new JSONObject(jsonObject);
		// System.out.println(jsonOb);

		parseEmptyArrayData(jsonOb);

	}

	public static void parseEmptyArrayData(JSONObject jsonobject) {
		if (null != jsonobject) {

			Iterator<String> keys = jsonobject.keys();
			while (keys.hasNext()) {
				String key = keys.next();

			//	System.out.println(key);
				Object object = jsonobject.get(key);
				//System.out.println(object);

				if (jsonobject.get(key) instanceof JSONObject) {

					JSONObject o = (JSONObject) jsonobject.get(key);

					// System.out.println(o);
					Iterator<String> iterator = o.keys();
					String key1 = iterator.next();
					//System.out.println(key1);

					if (key1 instanceof Object) {
						System.out.println("akilan");
						
						
					Object numvalue= o.get(key1);
					System.out.println(numvalue);
					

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

}
