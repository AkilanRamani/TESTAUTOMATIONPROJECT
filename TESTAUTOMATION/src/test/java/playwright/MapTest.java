package playwright;

import java.util.HashMap;
import java.util.Map;

public class MapTest {

	public static void main(String[] args) {
		HashMap<Object, Object>  ii= getMapData();
		System.out.println(ii.toString());
	}

	
	
	public static HashMap<Object, Object> getMapData() {
		
		 HashMap<Object, Object> map = new HashMap<Object , Object>();
		 
	        // Adding elements to the Map
	        // using standard put() method
	        map.put("vishal", 10);
	        map.put("sachin", 30);
	        map.put("vaibhav", 20);
	        
	        HashMap<Object, Object> map1 = new HashMap<Object , Object>();
			 
	        // Adding elements to the Map
	        // using standard put() method
	        map1.put("vishalii", 110);
	        map1.put("sachi1n", 302);
	        map1.put("vai1bhav", 209);
	        
	        HashMap<Object , Object> map11 = new HashMap<Object , Object>();
	     map11.put("test", map);
	     map11.put("Yes", map1);
	     
	     return map11;
	        
	        
	        
	}
}
