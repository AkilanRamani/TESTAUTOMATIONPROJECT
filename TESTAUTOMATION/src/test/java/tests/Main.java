package tests;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Consumer;

public class Main {

	public static void main(String[] args) {
		//Dog d = new Dog("akilan" , 0);
	//System.out.println(d);
	// an local variable cannot be accesed via an Object since it is not the class Properties.
		
	/*	Consumer<Integer> display = a -> System.out.println(a);
		 
        // Implement display using accept()
        display.accept(10);
 
        // Consumer to multiply 2 to every integer of a list
        
        // Consumer to display a list of numbers
        Consumer<List<Integer> >
            dispList = list -> list.stream().forEach(a -> System.out.print(a + " "));
 
        List<Integer> list = new ArrayList<Integer>();
        list.add(2);
        list.add(1);
        list.add(3);
 
        // Implement modify using accept()
      //  modify.accept(list);
 
        // Implement dispList using accept()
        dispList.accept(list); */
		
		 Consumer<List<Integer> > modify = list ->
	        {
	            for (int i = 0; i < list.size(); i++)
	                list.set(i, 2 * list.get(i));
	        };
	 
	        // Consumer to display a list of integers
	        Consumer<List<Integer> >
	            dispList = list -> list.stream().forEach(a -> System.out.print(a + " "));
	 
	        List<Integer> list = new ArrayList<Integer>();
	        list.add(2);
	        list.add(1);
	        list.add(3);
	 
	        // using addThen()
	        modify.andThen(dispList)
	        ;
	    }
		

	}


