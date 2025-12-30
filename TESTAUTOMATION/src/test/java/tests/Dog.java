package tests;

public class Dog extends Animal {


	public Dog(String name , int a) {
		super(name);
		if(a==0) {
		throw new IllegalArgumentException("Buffer size <= 0");
		}
		this.name = name;
	}

	
	

	

	
	
}
