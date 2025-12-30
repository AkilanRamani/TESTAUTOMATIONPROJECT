package playwright;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;

public class FileDataReading {

	public static void main(String[] args) throws IOException {
		/*BufferedReader br = new BufferedReader(new FileReader("C:\\Users\\akilan-18633\\Desktop\\WorkSpace\\TESTAUTOMATION\\data\\responsedata.txt"));
		try {
		    StringBuilder sb = new StringBuilder();
		    String line = br.readLine();

		    while (line != null) { // Not null 
		        sb.append(line);
		        sb.append(System.lineSeparator());
		        line = br.readLine();
		    }
		    String everything = sb.toString();
		    System.out.println(everything);
		} finally {
		    br.close();
		}  */
		
		String a = readFile("C:\\Users\\akilan-18633\\Desktop\\WorkSpace\\TESTAUTOMATION\\data\\jsontext.txt");
		System.out.println(a);

	}
	
	public static String readFile(String filename) throws IOException
	{
	    String content = null;
	    File file = new File(filename); // For example, foo.txt
	   System.out.println( (int)file.length());
	    FileReader reader = null;
	    try {
	        reader = new FileReader(file);
	        char[] chars = new char[(int) file.length()];
	     
	       int a =  reader.read(chars); // read Method will read the data that is the character data stored in the char Array and will return its length.
	       System.out.println("The len is " + a); 
	       content = new String(chars);
	        reader.close();
	    } catch (IOException e) {
	        e.printStackTrace();
	    } finally {
	        if(reader != null){ // true
	            reader.close();
	        }
	    }
	    return content;
	}

}
