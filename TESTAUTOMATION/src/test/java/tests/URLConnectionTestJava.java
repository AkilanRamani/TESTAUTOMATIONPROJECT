package tests;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;

public class URLConnectionTestJava {
	
	public void GETRequest() throws IOException   
	{  
	String urlName = "https://reqres.in/api/products/3?id=3";  
	URL urlForGetReq = new URL(urlName);  
	String read = null;  
	HttpURLConnection connection = (HttpURLConnection) urlForGetReq.openConnection();  
	connection.setRequestMethod("GET");  
	connection.setRequestProperty("userId", "abcdf"); // set userId its a sample here  
	int codeResponse = connection.getResponseCode();  
	// checking whether the connection has been established or not  
	if (codeResponse == HttpURLConnection.HTTP_OK)   
	{  
	// reading the response from the server  
	InputStreamReader isrObj = new InputStreamReader(null);  
	BufferedReader bf = new BufferedReader(isrObj);  
	// to store the response from the servers  
	StringBuffer responseStr = new StringBuffer();  
	while ((read = bf .readLine()) != null)  
	{  
	    responseStr.append(read);  
	}   
	// closing the BufferedReader  
	bf.close();  
	// disconnecting the connection  
	connection.disconnect();  
	// print the response  
	System.out.println("JSON String Result is: \n" + responseStr.toString());  
	}   
	else   
	{  
	    System.out.println("GET Request did not work");  
	}     
	}  
	// main method  
	public static void main(String argvs[]) throws IOException  
	{  
	    // creating an object of the JavaGETExample class  
	    URLConnectionTestJava getObj = new URLConnectionTestJava();  
	      
	    // invoking the method GETRequest()  
	    getObj.GETRequest();  
	}  
     
	

}
