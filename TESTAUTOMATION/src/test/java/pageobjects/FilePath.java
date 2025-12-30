package pageobjects;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.PrintStream;
import java.io.StringWriter;

import org.testng.annotations.Test;

public class FilePath {

	@Test
	public void main() throws IOException {

		File file = new File(System.getProperty("user.dir") + File.separator + "reports" + File.separator
				+ this.getClass().getSimpleName().toString() + ".html");

		Class<? extends Object> c = this.getClass();
		System.out.println(c.getSimpleName().toString());

		System.out.println(file);

		StringWriter writer = new StringWriter();

		String str = "Hello Geeks";
		char[] carray = str.toCharArray();
		

		// Use of write(char[] carray, int offset, int
		// maxlen): to write part of char array
		writer.write(carray, 4, 6);

		// Value written by write(String str, int offset,
		// int maxlen)
		System.out.println("Using write(carray, offset, maxlen) : " + writer.toString());
		
		 FileOutputStream fout=new FileOutputStream("C:\\Users\\akilan-18633\\Desktop\\WorkSpace\\TESTAUTOMATION\\data\\mfile.txt");  
		   PrintStream pout=new PrintStream(fout);  
		   pout.println(1900);  
		   pout.println("Hello Java");  
		   pout.println("Welcome to Java");  
		   pout.close();  
		   fout.close();  

	}

}
