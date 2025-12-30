package FileHandling;

import java.io.ByteArrayInputStream;

import java.io.IOException;
import java.io.PrintWriter;
import java.io.PushbackInputStream;
import java.io.PushbackReader;
import java.io.StringReader;

import org.testng.annotations.Test;

public class PushbackInputStreamDemo {

	@Test
   public void test1() throws IOException {
	   
	   PrintWriter pw = new PrintWriter(System.out, true);
       String str = "GeeksforGeeks a computer science portal ";
       byte[] b = str.getBytes();
       
       // Create a ByteArrayInputStream and PushbackInputStream
       ByteArrayInputStream bout = new ByteArrayInputStream(b);
       PushbackInputStream push = new PushbackInputStream(bout);

       // Push back the character 'A' into the stream
       push.unread('A');

       // Read the next byte from the stream (should be 'A')
       b[0] = (byte) push.read();

       // Print the character that was read
       pw.println((char) b[7]);

       // Close the PrintWriter
       pw.close();
   }
	
	@Test
	public void test2() throws IOException {
		
		 try
	        { 
	            // Initializing a StringReader and PushbackReader 
	            String s = "GeeksForGeeks"; 
	  
	            StringReader str_reader = new StringReader(s); 
	            PushbackReader geek_pushReader1 = new PushbackReader(str_reader); 
	            PushbackReader geek_pushReader2 = new PushbackReader(str_reader); 
	  
	            // Use of ready() method : 
	            System.out.println("Is stream1 ready : " + geek_pushReader1.ready()); 
	            System.out.println("Is stream2 ready : " + geek_pushReader2.ready()); 
	  
	            // Use of read() : 
	            System.out.println("\nWe have used skip() method in 1 : "); 
	            System.out.print("\nUse of read() in 1 : "); 
	            for (int i = 0; i < 6; i++) 
	            { 
	                char c = (char) geek_pushReader1.read(); 
	                System.out.print(c); 
	  
	                // Use of skip() : 
	                geek_pushReader1.skip(1); 
	            } 
	            System.out.println(""); 
	  
	            // USing read() : 
	            char[] carray = new char[20]; 
	            System.out.println("Using read() in 2 : " + geek_pushReader2.read(carray)); 
	  
	  
	            // USe of markSupported() : 
	   System.out.println("\nIs mark supported in 1  : " + geek_pushReader1.markSupported()); 
	  
	            geek_pushReader2.unread('F'); 
	  
	            // read the next char, which is the one we unread 
	            char c3 = (char) geek_pushReader2.read(); 
	            System.out.println("USe of unread() : " + c3); 
	  
	            // USe of mark() : 
	            geek_pushReader1.mark(5); 
	  
	            // Use of close() : 
	            geek_pushReader1.close(); 
	  
	        } 
	        catch (IOException excpt) 
	        { 
	            System.out.println("mark not supported in 1"); 
	  
	        } 
	    } 
	}
	
   

