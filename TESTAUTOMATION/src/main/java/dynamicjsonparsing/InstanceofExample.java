package dynamicjsonparsing;

public class InstanceofExample {

	public static void main(String[] args) {
		Dog a = new Dog(); // Parent class reference to a child class object
         // Animal a = new Animal();
                if (a instanceof Dog) {
            System.out.println("myAnimal is an instance of Dog");
        } else {
            System.out.println("myAnimal is not an instance of Dog");
        }

	}

}
