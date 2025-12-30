package base;

import java.util.HashSet;
import java.util.Set;

public class SetToTypedArrayExample {

	public static void main(String[] args) {
        Set<String> set = new HashSet<>();
        set.add("A");
        set.add("B");
        set.add("C");

        // Convert Set to String array
        String[] array = set.toArray(new String[0]);

        // Print the array elements
        for (String element : array) {
            System.out.println(element);
        }
    }
}
