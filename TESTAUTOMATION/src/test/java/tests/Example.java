package tests;

public class Example {

	
	 private boolean methodInvoked = false;

	    public void myMethod() {
	        if (methodInvoked) { //false
	            System.out.println("Method already invoked");
	            return;
	        }
	        
	        System.out.println("Test");
	        System.out.println("Method is executing");

	        // Set flag to true after first invocation
	        methodInvoked = true;
	    }

	    public static void main(String[] args) {
	        Example example = new Example();
	        example.myMethod(); // Executes the method
	        example.myMethod(); // Skips the method because it was already invoked
	    }
	}


