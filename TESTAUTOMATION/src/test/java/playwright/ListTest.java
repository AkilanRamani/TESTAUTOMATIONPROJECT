package playwright;

import java.util.ArrayList;
import java.util.List;

public class ListTest {

	public static void main(String[] args) {
		List<String> al = new ArrayList<>();

		// Adding elements to object of List interface
		// Custom elements
		al.add("Geeks");
		al.add("Geeks");
		al.add(1, "For");

		// Print all the elements inside the
		// List interface object
		System.out.println("The Test String is :" + al.toString());

		List<String> a = getString();

		System.out.println(a.toString());
	}

	public static List<String> getString() {
		List<String> stringArray = new ArrayList<String>();
		stringArray.add("Geeks");
		stringArray.add("Geeks");
		stringArray.add(1, "For");
		return stringArray;

	}

}
