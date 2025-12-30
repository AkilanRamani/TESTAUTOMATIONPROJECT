package playwright;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class ListToStringConversion {

	public static void main(String[] args) {
		 int size;  
	        String str;  
	        List<Character> charList = new ArrayList<Character>();  
	          
	        // create Scanner class object to take input from user  
	        Scanner sc = new Scanner(System.in);  
	          
	        System.out.println("Enter size of char list.");  
	        size = sc.nextInt();  
	          
	        for(int i = 0; i < size; i++) {  
	            System.out.println("Enter char["+i+"]: "); 
	         
	         
	            charList.add(sc.next().charAt(0));  
	            
	            
	        }  
	       
		
	          
	        // close Scanner class object  
	        sc.close();  
	          
	        // display chrList elements  
	        System.out.println("List: " + charList);  
	  
	        // create an object of StringBuilder class  
	        StringBuilder builder = new StringBuilder();  
	  
	        // iterate charList and append each char to builder one by one  
	        for (Character ch : charList) {  
	            builder.append(ch);  
	        }  
	  
	        // convert StringBuilder object into string  
	        str = builder.toString();  
	  
	        // display string  
	        System.out.println("String after converting list: " + str);  

	}

}
