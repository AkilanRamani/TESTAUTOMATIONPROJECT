
package jsondataparser;


import java.util.ArrayList;
import java.util.List;
import java.util.logging.Logger;

import org.json.JSONArray;
import org.json.JSONObject;

public class GFG {
	public static void main(String[] args) 
    { 
	//	ArrayList<String> students = new ArrayList<String>();
	    
	    
	    //students.add("John");
	   // students.add("Jane");
	   // students.add("Doe");
	    
	    
	    //System.out.println(students);
	    
	    
	    String json = "{\r\n"
	    		+ "    \r\n"
	    		+ "        \"parentItemList\": [\"kkkk\"]\r\n"
	    		+ "        \r\n"
	    		+ "}";
	    JSONObject jsonobject = new JSONObject(json);
	    System.out.println(jsonobject);
	    JSONArray array = jsonobject.getJSONArray("parentItemList");
	    System.out.println(array.length());
	   
	    Object obj = array.get(0);
	    System.out.println(obj);
		
    } 
    
}
