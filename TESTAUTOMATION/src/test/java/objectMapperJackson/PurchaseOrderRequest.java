package objectMapperJackson;

import com.fasterxml.jackson.annotation.JsonValue;

public class PurchaseOrderRequest {
	
	   private String itemSelection;
	    private int poNo;
	    private String distCode;
	    private String isDC;
	    private String isCST;
	    private String purType;
	    private String isGST;
	    private String cstTax;
	    private String category;
	    private int outletId;
	    private String searchItemParam;
	    private int itemType;

	    // Constructor
	    public PurchaseOrderRequest(String itemSelection, int poNo, String distCode, String isDC, String isCST,
	                                String purType, String isGST, String cstTax, String category, int outletId,
	                                String searchItemParam, int itemType) {
	        this.itemSelection = itemSelection;
	        this.poNo = poNo;
	        this.distCode = distCode;
	        this.isDC = isDC;
	        this.isCST = isCST;
	        this.purType = purType;
	        this.isGST = isGST;
	        this.cstTax = cstTax;
	        this.category = category;
	        this.outletId = outletId;
	        this.searchItemParam = searchItemParam;
	        this.itemType = itemType;
	    }

	    // Method annotated with @JsonValue for custom serialization
	    @JsonValue
	    public String toJson() {
	    	return String.format("{ \"itemSelection\": \"%s\", \"poNo\": %d, \"distCode\": \"%s\", \"isDC\": \"%s\", \"isCST\": \"%s\", " +
                    "\"purType\": \"%s\", \"isGST\": \"%s\", \"cstTax\": \"%s\", \"category\": \"%s\", \"outletId\": %d, " +
                    "\"searchItemParam\": \"%s\", \"itemType\": %d }",
            itemSelection, poNo, distCode, isDC, isCST, purType, isGST, cstTax, category, outletId, searchItemParam, itemType);
	    }
	    }


