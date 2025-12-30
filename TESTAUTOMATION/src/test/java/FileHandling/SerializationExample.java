package FileHandling;

import java.io.EOFException;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;

public class SerializationExample {

	 public static void main(String[] args) {
		
		        // Serialize the object
		        serializeObject();
		        
		        // Deserialize the object
		        deserializeObject();
		    }

		    public static void serializeObject() {
		        try (FileOutputStream fileOut = new FileOutputStream("person.ser");
		             ObjectOutputStream out = new ObjectOutputStream(fileOut)) {

		            Person person = new Person("Alice", 25);

		            // Serialize the object to a file
		            out.writeObject(person);
		            System.out.println("Serialized data is saved in person.ser");

		        } catch (IOException i) {
		            i.printStackTrace();
		        }
		    }

		    public static void deserializeObject() {
		        try (FileInputStream fileIn = new FileInputStream("C:\\Users\\akilan-18633\\Desktop\\WorkSpace\\TESTAUTOMATION\\data\\dataserialization.json");
		             ObjectInputStream in = new ObjectInputStream(fileIn)) {

		            // Deserialize the object from the file
		            Person person = (Person) in.readObject();

		            // Print deserialized object
		            System.out.println("Deserialized Person...");
		            System.out.println("Name: " + person.name);
		            System.out.println("Age: " + person.age);

		        } catch (EOFException e) {
		            System.out.println("Reached end of file unexpectedly: " + e.getMessage());
		        } catch (IOException i) {
		            i.printStackTrace();
		        } catch (ClassNotFoundException c) {
		            System.out.println("Person class not found");
		            c.printStackTrace();
		        }
		    }
	    }

