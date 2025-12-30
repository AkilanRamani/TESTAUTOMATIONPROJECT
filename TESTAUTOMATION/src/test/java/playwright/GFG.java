package playwright;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;

import com.google.common.base.Joiner;

public class GFG {

	public static void main(String[] args) {
	/*	  List<Character> str
          = Arrays.asList('G', 'e', 'e', 'k');

      System.out.println("List - " + str);

      // convert in string
      // using collect and joining() method
      String string = str.stream().map(String::valueOf).collect(Collectors.joining());
    
      // print string
      System.out.println("String - " + string); */
		List<Character> str
        = Arrays.asList('G', 'e', 'e', 'k', 's');

    System.out.println("List - " + str);

    // create object of StringBuilder class
    StringBuilder sb = new StringBuilder();

    // Appends characters one by one
    for (Character ch : str) {
        sb.append(ch );
    }

    // convert in string
    String string = sb.toString();

    // print string
    System.out.println("String - " + string);

	}

}
