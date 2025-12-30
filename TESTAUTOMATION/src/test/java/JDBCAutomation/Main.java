package JDBCAutomation;

public class Main {

	public static void main(String[] args) {
		
		Pig myPig = new Pig();
	
		Animal a = (Animal)myPig;
		a.animal();
		int af= Animal.a;
	
		System.out.println(af);
		//if the child class is Typecasted to the Parent Interface, then those methods presemt within the child class will not be accessible.
	    //if a method needs to accessed using the parent type interface referene , then the method should be defined inside the Parent Interface and should be implemented in the child class.
		//Field that is declared within the Interfae will be a Final Field by default and Therefore the value cannot be assigned again in the main class since it a Final Declared variable.
		//Parent type interface reference cannot access the child interface Properties and cannot behave like child parent interface type.
		//created an Interface with the name A and inheriting a child interface With the name B from A and adding a method implementation with the body the child class by implementing Both an Interface B and B and in main class when upcasting a child class the p
		//parent interface A , then the method inside the B interface will not be accessible since B is a child interaface that is inherited from the parent inrerface A , 
		//but when typecasting to child interface B ,the methods inside the Child as well as the parent inrerface will be accessible
		//once the child class is upcasted to any of parent interface from which it is implemented ,using the interface type reference the method can be invoked and will return some data if it has a body with a Return Type.


	}

}
