package objectMapperJackson;

public class FlatOfferDetailModel {
	
	 public String convCode;
	    public String convFactor;
	    public int itemCode;
	    public String itemName;
	    public int maxQuantity;
	    public String offerApplyTo;
	    public int offerApplyToValue;
	    public String offerCondition;
	    public String offerFor;
	    public String offerOn;
	    public int offerValue;
	    public int offerValueFrom;
	    public int offerValueTo;
	    public int productItemType;
	    public int sNo;

	    public FlatOfferDetailModel(String convCode, String convFactor, int itemCode, String itemName, int maxQuantity, String offerApplyTo, int offerApplyToValue, String offerCondition, String offerFor, String offerOn, int offerValue, int offerValueFrom, int offerValueTo, int productItemType, int sNo) {
	        this.convCode = convCode;
	        this.convFactor = convFactor;
	        this.itemCode = itemCode;
	        this.itemName = itemName;
	        this.maxQuantity = maxQuantity;
	        this.offerApplyTo = offerApplyTo;
	        this.offerApplyToValue = offerApplyToValue;
	        this.offerCondition = offerCondition;
	        this.offerFor = offerFor;
	        this.offerOn = offerOn;
	        this.offerValue = offerValue;
	        this.offerValueFrom = offerValueFrom;
	        this.offerValueTo = offerValueTo;
	        this.productItemType = productItemType;
	        this.sNo = sNo;
	    }

}
