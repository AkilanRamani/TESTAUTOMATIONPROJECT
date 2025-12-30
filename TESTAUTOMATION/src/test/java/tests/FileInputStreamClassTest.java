package tests;

import java.io.FileInputStream;

public class FileInputStreamClassTest {

	public static void main(String[] args) {
		try{    
            FileInputStream fin=new FileInputStream("C:\\Users\\akilan-18633\\Desktop\\WorkSpace\\TESTAUTOMATION\\data\\mfile.txt");    
            //file size is 21 Bytes.
            int i=fin.read();  
            System.out.println(i);
            System.out.print((char)i);    
  
            fin.close();    
          }catch(Exception e){System.out.println(e);}    
         }    
	}


