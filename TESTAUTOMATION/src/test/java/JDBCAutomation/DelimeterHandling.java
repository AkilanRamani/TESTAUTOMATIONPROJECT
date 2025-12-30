package JDBCAutomation;

import java.sql.Date;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;

public class DelimeterHandling {

	public static void main(String[] args) {
		List<String> list=new ArrayList<String>();  
		 //Adding elements in the List  
		 list.add("1");  
		 list.add("2");  
		 String csvItemCodesStr = String.join("','", list);
		 System.out.println(csvItemCodesStr);
		 
		 String selectSQL = "SELECT HQ_ITEM_CODE, HQ_DIST_CODE, MDM_DIST_NAME, ITEM_NAME, COST_PRICE, "
					+ "SELLING_PRICE, MRP, MARGIN, VALID_FROM, VALID_TO, LANDING_COST_FROM, LANDING_COST_TO, "
					+ "DISC_PER, PRODUCTION_COST, PACKING_COST, IS_APPROVED, SUPPLIER_ITEM_CODE "
					+ "FROM HQITEMDISTDTL WHERE HQ_ITEM_CODE IN ('" + csvItemCodesStr + "')";
		
		  
		 
		 System.out.println(selectSQL);
		 
		 List<String> lists = new ArrayList<>(Arrays.asList("1", "2"));
	        
	        // Join the list elements with single quotes around each element and commas in between
	        String csvItemCodes = String.join("','", lists);
	        System.out.println(csvItemCodes);
	        
	        // Add single quotes around the entire result
	        csvItemCodesStr = "'" + csvItemCodes + "'";
	       
	        
	        System.out.println(csvItemCodesStr);
	        String result = "'" + "8','3" + "'";
	        
	        // Print the result
	        System.out.println(result);
	        Map<String, String> innerMap1 = new HashMap<>();
	        innerMap1.put("Key1", "Value1");
	        innerMap1.put("Key2", "Value2");
	        
	        Map<String, String> innerMap2 = new HashMap<>();
	        innerMap2.put("KeyA", "ValueA");
	        innerMap2.put("KeyB", "ValueB");
	        
	        // Create the outer map with String keys and Map<String, String> values
	        Map<String, Map<String, String>> outerMap = new HashMap<>();
	        outerMap.put("Map1", innerMap1);
	        outerMap.put("Map2", innerMap2);
	        
	        // Iterate over the outer map entries
	        for (Map.Entry<String, Map<String, String>> entry : outerMap.entrySet()) {
	            // Get the key and value from the entry
	            String outerKey = entry.getKey();
	            Map<String, String> innerMap = entry.getValue();
	            
	            // Print the outer map key
	            System.out.println("Outer Map Key: " + outerKey);
	            
	            // Iterate over the inner map entries
	            for (Entry<String, String> innerEntry : innerMap.entrySet()) {
	                String innerKey = innerEntry.getKey();
	                String innerValue = innerEntry.getValue();
	                
	                // Print the inner map entries
	                System.out.println("    Inner Key: " + innerKey + ", Inner Value: " + innerValue);
	                String dateString = "2024-09-19";
	                Date date = Date.valueOf(dateString);

	                // Print the date
	                System.out.println(date);
	            }
	        }
	        
	        List<String> l = new ArrayList<String>();
	        System.out.println(l);
	        String csvItemCode = String.join("','", l);
			 System.out.println(csvItemCode);
			 
			 String selectSQL1 = "SELECT HQ_ITEM_CODE, HQ_DIST_CODE, MDM_DIST_NAME, ITEM_NAME, COST_PRICE, "
						+ "SELLING_PRICE, MRP, MARGIN, VALID_FROM, VALID_TO, LANDING_COST_FROM, LANDING_COST_TO, "
						+ "DISC_PER, PRODUCTION_COST, PACKING_COST, IS_APPROVED, SUPPLIER_ITEM_CODE "
						+ "FROM HQITEMDISTDTL WHERE HQ_ITEM_CODE IN ('" + csvItemCode + "')";
			
			  
			 
			 System.out.println(selectSQL1);
	        
	        
	    }

	}


