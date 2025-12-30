package tests;

import java.math.BigDecimal;

public class StringTest {

	public static void main(String[] args) {
		 String maxLimit = "999999999.9999";
	        String a = "190";

	        try {
	            BigDecimal maxLimitBigDecimal = new BigDecimal(maxLimit);
	            BigDecimal aBigDecimal = new BigDecimal(a);

	            // Compare BigDecimals
	            int comparisonResult = aBigDecimal.compareTo(maxLimitBigDecimal);
	            //90 => 100 ,The 90 that is the Given String is Very smaller compared with the specified String. so it Returns -1 in this case.
	            System.out.println(comparisonResult);

	            if (comparisonResult > 0) { //1>0
	                System.out.println("String 'a' is greater than 'maxLimit'");
	            } else if (comparisonResult < 0) { // -1<0
	                System.out.println("String 'maxLimit' is greater than 'a'");
	            } else {
	                System.out.println("Both strings are numerically equal");
	            }
	        } catch (NumberFormatException e) {
	            System.err.println("Error: One of the strings is not a valid numeric format.");
	            e.printStackTrace();
	        }
	    }
}
