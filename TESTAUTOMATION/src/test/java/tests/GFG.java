package tests;

import java.lang.reflect.Field;

public class GFG {

	public static void main(String[] args) throws IllegalArgumentException, IllegalAccessException {
		User user = new User();

		// Get the all field objects of User class
		Field[] fields = User.class.getFields();
		int a = fields.length; // three Fields.
		System.out.println(a);

		for (int i = 0; i < fields.length; i++) { // i<3 => 0,1,2 it will Return all the Fields of the Class Object.
			Field f1 = fields[i];
			// get value of the fields
			Object value = f1.get(user); //
			System.out.println(value);

			// print result
			System.out.println("Value of Field " + fields[i].getName() + " is " + value);

		}

	}
}
