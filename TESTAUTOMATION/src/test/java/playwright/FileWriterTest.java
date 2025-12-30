package playwright;

import java.io.FileWriter;

public class FileWriterTest {

	public static void main(String[] args) {
		
		
	     try{    
	    	 String a = "{\"id\":0,\"category\":{\"id\":0,\"name\":\"string\"},\"name\":\"doggie\",\"photoUrls\":[\"samurl\"],\"tags\":[{\"id\":666,\"name\":\"myname\"}],\"status\":\"available\"}\r\n"
	    	 		+ "";
	           FileWriter fw=new FileWriter("C:\\Users\\akilan-18633\\Desktop\\WorkSpace\\TESTAUTOMATION\\data\\jsontext.txt");    
	           fw.write(a);    
	           fw.close();    
	          }catch(Exception e){System.out.println(e);}    
	          System.out.println("Success...");    

	}

}
