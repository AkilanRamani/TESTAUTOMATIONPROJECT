package tests;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;

public class TestJavaClass {

	public static void main(String[] args) {
		
		/*HashMap<String, HashMap<String, Object>> outerMap = new HashMap<String, HashMap<String, Object>>();

	    HashMap<String, Object> innerMap1 = new HashMap<String, Object>();
	    HashMap<String, Object> innerMap2 = new HashMap<String, Object>();


	    innerMap1.put("Name", "az");
	    innerMap1.put("Address", "7 lab");
	    innerMap1.put("Age", 40);

	    innerMap2.put("Name", "sab");
	    innerMap2.put("Address", "bk3");
	    innerMap2.put("Age", 35);

	    outerMap.put("1",innerMap1);
	    outerMap.put("2", innerMap2);
	    System.out.println("outerMap = " + outerMap); */
		 Map<Object,String> mp=new HashMap<Object, String>();

	        // adding or set elements in Map by put method key and value pair
	        mp.put(new Integer(2), "Two");
	        mp.put(new Integer(1), "One");
	        mp.put(new Integer(3), "Three");
	        mp.put(new Integer(4), "Four");

	        Map<Object,String> mp2=new HashMap<Object, String>();
	        mp2.put(new Integer(2), "Two2");
	        mp2.put(new Integer(1), "One2");
	        mp2.put(new Integer(3), "Three2");
	        mp2.put(new Integer(4), "Four2");

	        Map<String, Object> mpMaps=new HashMap<String, Object>();

	        mpMaps.put("Map1",mp);
	        mpMaps.put("Map2",mp2);

	        System.out.println("This is a map of Maps:   " + mpMaps); 
	        System.out.println( mpMaps.size());
	       Set<String> s= mpMaps.keySet();
	       System.out.println(s);

	        for (int i=0;i<mpMaps.size();i++){
	                     ArrayList<Object> a = new ArrayList<Object>(mpMaps.keySet());
	                     System.out.println(a);
	                     Object o=a.get(i);
	                    System.out.println(o);
	                    
	                     System.out.println("all together: " + mpMaps.size() + "each element is:  " + o + " value: " + mpMaps.get(o));
	        }             
	      
	        
	}

}
