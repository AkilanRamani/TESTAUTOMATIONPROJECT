package objectMapperJackson;

import java.io.UnsupportedEncodingException;

import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;

public class URLEncoding {

	  public static void main(String[] args) throws UnsupportedEncodingException {
		 System.out.println( StandardCharsets.UTF_8.toString());
		  
		  String a = null;
		  System.out.println(URLEncoder.encode(a,  StandardCharsets.UTF_8.toString()));
	  }
}
