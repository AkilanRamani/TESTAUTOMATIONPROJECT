package JDBCAutomation;

public class MainTest {

	public static void main(String[] args) {
		
		A a = new AB();
	    a.a();
	    B b = new AB(); 
	    b.a();
	   
	String test =  b.b();
	System.out.println(test)
	//once the child class is upcasted to any of parent interface from which it is implemented ,using the interface type reference the method can be invoked and will return some data if it has a body with a Return Type.
;	    
		

	}

}
