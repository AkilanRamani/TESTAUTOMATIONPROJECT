package base;

public class StringConcat {
	
	String newLine = System.getProperty("line.separator");
	
	
	String test = "Get busy living";
	String yes = "get busy dying.";
	
	public String stringBuilder() {
	  
		return new StringBuilder()
	            .append("The response headers data is :" + test)
	            .append(newLine)
	            .append("The response headers data is :" + yes)
	            .toString();
	}

}
