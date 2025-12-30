package playwright;

import java.io.PrintWriter;
import java.io.StringWriter;

public class PrintWriterTestClass {
	
	static String newLine = System.getProperty("line.separator");
	

	public static void main(String[] args) {
		
		
		
		String res = stringWriter();
		//System.out.print(res);
		
		System.out.println(stringConcatenation());
		//System.out.println(newLine);
		
		
		
		
		
	}
		public static String stringWriter() {
		    StringWriter stringWriter = new StringWriter();
		    PrintWriter printWriter = new PrintWriter(stringWriter);
		    printWriter.println("Get busy living");
		    printWriter.println("or");
		    printWriter.println("get busy dying.");
		    printWriter.println("--Stephen King");
		    return stringWriter.toString();

	}
		public static String stringBuilder() {
		    return new StringBuilder()
		            .append("Get busy living")
		            .append(newLine)
		            .append("or")
		            .append(newLine)
		            .append("get busy dying.")
		            .append(newLine)
		            .append("--Stephen King")
		            .toString();
		}

		public static String stringConcatenation() {
		    return "Get busy living"
		            .concat(newLine)
		            .concat("or")
		            .concat(newLine)
		            .concat("get busy dying.")
		            .concat(newLine)
		            .concat("--Stephen King"); 
		}
}
