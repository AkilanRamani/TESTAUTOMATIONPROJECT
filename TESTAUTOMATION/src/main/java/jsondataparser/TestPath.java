package jsondataparser;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

public class TestPath {

	public static void main(String[] args) throws IOException {
		 byte[] fileBytes = null;
	        File file = new File("C:\\Users\\akilan-18633\\Desktop\\WorkSpace\\TESTAUTOMATION\\src\\test\\resources\\path.txt");
	       Path p = file.toPath();
	       System.out.println(p);
	       
	       fileBytes = Files.readAllBytes(p);
	    System.out.println(fileBytes.toString());
	}

}
