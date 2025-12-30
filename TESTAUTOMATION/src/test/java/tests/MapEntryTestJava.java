package tests;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;
import java.util.Set;

import org.apache.http.NameValuePair;
import org.apache.http.client.ClientProtocolException;
import org.apache.http.client.ResponseHandler;
import org.apache.http.client.entity.UrlEncodedFormEntity;
import org.apache.http.client.methods.HttpPost;
import org.apache.http.impl.client.BasicResponseHandler;
import org.apache.http.impl.client.CloseableHttpClient;
import org.apache.http.impl.client.HttpClients;
import org.apache.http.message.BasicNameValuePair;

import com.google.gson.Gson;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;

public class MapEntryTestJava {

	public static void main(String[] args) throws ClientProtocolException, IOException {
		
		Gson gson = new Gson();
		Post p = new Post("Akilan" , "Test");
		CloseableHttpClient httpClient = HttpClients.createDefault();
	   
		
	        HttpPost postRequest = new HttpPost("https://reqres.in/api/users");
	        postRequest.setHeader("content-type", "application/json");

	        List<NameValuePair> nameValuePairs = new ArrayList<NameValuePair>();

	        //{"mail":"admin@localhost", "password":"xyz"}    
	        JsonElement elm= gson.toJsonTree(p);
	        System.out.println("The res is :" + elm);
	       
	     JsonObject jsonObj=elm.getAsJsonObject();
	    
	     System.out.println(jsonObj);
	     Set<Entry<String, JsonElement>> en = jsonObj.entrySet();

	     System.out.println(en);
	     
	        for(Map.Entry<String, JsonElement> entry:jsonObj.entrySet()){
	        	System.out.println(entry.getKey());
	        	System.out.println(entry.getValue().getAsString());
	            nameValuePairs.add(new BasicNameValuePair(entry.getKey(),entry.getValue().getAsString()));
	        }
	         postRequest.setEntity(new UrlEncodedFormEntity(nameValuePairs));
	        ResponseHandler<String> responseHandler = new BasicResponseHandler();
	       String result = httpClient.execute(postRequest, responseHandler);
	       System.out.println(result);
	    
	

}
}
