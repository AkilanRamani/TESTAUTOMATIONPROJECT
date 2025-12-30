package jsondataparser;

import org.json.JSONArray;
import org.json.JSONObject;

public class ParseJSON {

	public static void main(String[] args) {

		String json = "\r\n"
				+ "    \"pageInfo\": {\r\n"
				+ "            \"pageName\": \"Homepage\",\r\n"
				+ "            \"logo\": \"https://www.example.com/logo.jpg\"\r\n"
				+ "    },\r\n"
				+ "    \"posts\": [\r\n"
				+ "            {\r\n"
				+ "                \"post_id\": \"0123456789\",\r\n"
				+ "                \"actor_id\": \"1001\",\r\n"
				+ "                \"author_name\": \"Jane Doe\",\r\n"
				+ "                \"post_title\": \"How to parse JSON in Java\",\r\n"
				+ "                \"comments\": [],\r\n"
				+ "                \"time_of_post\": \"1234567890\"\r\n"
				+ "            }\r\n"
				+ "    ]\r\n"
				+ "}";

		JSONObject obj = new JSONObject(json);
		String pageName = obj.getJSONObject("pageInfo").getString("pageName");

		System.out.println(pageName);

		JSONArray arr = obj.getJSONArray("posts");
		for (int i = 0; i < arr.length(); i++) {
			String post_id = arr.getJSONObject(i).getString("post_id");
			String actor_id = arr.getJSONObject(i).getString("actor_id");
			String author_name = arr.getJSONObject(i).getString("author_name");
			String post_title = arr.getJSONObject(i).getString("post_title");
			String timeofpost = arr.getJSONObject(i).getString("time_of_post");

			JSONArray commentsarray = arr.getJSONObject(i).getJSONArray("comments");
			int a = commentsarray.getInt(i);
			
			

			System.out.println(post_id);
			System.out.println(actor_id);
			System.out.println(author_name);
			System.out.println(post_title);
			System.out.println(timeofpost);
			System.out.println(commentsarray);
			System.out.println(a);

		}
	}
}