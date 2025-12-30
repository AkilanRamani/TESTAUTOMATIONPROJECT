package objectMapperJackson;

import com.fasterxml.jackson.annotation.JsonRawValue;

public class FlatOffer {
	
	 private String convCode;
	    private String convFactor;
	    private int itemCode;
	    private String itemName;
	    private int maxQuantity;
	    private String offerApplyTo;
	    private int offerApplyToValue;
	    private String offerCondition;
	    private String offerFor;
	    private String offerOn;
	    private int offerValue;
	    private int offerValueFrom;
	    private int offerValueTo;
	    private int productItemType;
	    private int sNo;

	    // Raw JSON representation of flatOfferDetails
	    @JsonRawValue
	    private String flatOfferJson;

	    // Constructor
	    public FlatOffer(String convCode, String convFactor, int itemCode, String itemName,
	                     int maxQuantity, String offerApplyTo, int offerApplyToValue,
	                     String offerCondition, String offerFor, String offerOn,
	                     int offerValue, int offerValueFrom, int offerValueTo,
	                     int productItemType, int sNo) {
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

	        // Constructing the JSON string for the flatOfferDetails array
	        this.flatOfferJson = String.format("{\"convCode\":\"%s\",\"convFactor\":\"%s\",\"itemCode\":%d,\"itemName\":\"%s\",\"maxQuantity\":%d,\"offerApplyTo\":\"%s\",\"offerApplyToValue\":%d,\"offerCondition\":\"%s\",\"offerFor\":\"%s\",\"offerOn\":\"%s\",\"offerValue\":%d,\"offerValueFrom\":%d,\"offerValueTo\":%d,\"productItemType\":%d,\"sNo\":%d}",
	                convCode, convFactor, itemCode, itemName, maxQuantity, offerApplyTo,
	                offerApplyToValue, offerCondition, offerFor, offerOn, offerValue,
	                offerValueFrom, offerValueTo, productItemType, sNo);
	    }

	    // Getters and Setters
	    public String getConvCode() {
	        return convCode;
	    }

	    public void setConvCode(String convCode) {
	        this.convCode = convCode;
	    }

	    public String getConvFactor() {
	        return convFactor;
	    }

	    public void setConvFactor(String convFactor) {
	        this.convFactor = convFactor;
	    }

	    public int getItemCode() {
	        return itemCode;
	    }

	    public void setItemCode(int itemCode) {
	        this.itemCode = itemCode;
	    }

	    public String getItemName() {
	        return itemName;
	    }

	    public void setItemName(String itemName) {
	        this.itemName = itemName;
	    }

	    public int getMaxQuantity() {
	        return maxQuantity;
	    }

	    public void setMaxQuantity(int maxQuantity) {
	        this.maxQuantity = maxQuantity;
	    }

	    public String getOfferApplyTo() {
	        return offerApplyTo;
	    }

	    public void setOfferApplyTo(String offerApplyTo) {
	        this.offerApplyTo = offerApplyTo;
	    }

	    public int getOfferApplyToValue() {
	        return offerApplyToValue;
	    }

	    public void setOfferApplyToValue(int offerApplyToValue) {
	        this.offerApplyToValue = offerApplyToValue;
	    }

	    public String getOfferCondition() {
	        return offerCondition;
	    }

	    public void setOfferCondition(String offerCondition) {
	        this.offerCondition = offerCondition;
	    }

	    public String getOfferFor() {
	        return offerFor;
	    }

	    public void setOfferFor(String offerFor) {
	        this.offerFor = offerFor;
	    }

	    public String getOfferOn() {
	        return offerOn;
	    }

	    public void setOfferOn(String offerOn) {
	        this.offerOn = offerOn;
	    }

	    public int getOfferValue() {
	        return offerValue;
	    }

	    public void setOfferValue(int offerValue) {
	        this.offerValue = offerValue;
	    }

	    public int getOfferValueFrom() {
	        return offerValueFrom;
	    }

	    public void setOfferValueFrom(int offerValueFrom) {
	        this.offerValueFrom = offerValueFrom;
	    }

	    public int getOfferValueTo() {
	        return offerValueTo;
	    }

	    public void setOfferValueTo(int offerValueTo) {
	        this.offerValueTo = offerValueTo;
	    }

	    public int getProductItemType() {
	        return productItemType;
	    }

	    public void setProductItemType(int productItemType) {
	        this.productItemType = productItemType;
	    }

	    public int getsNo() {
	        return sNo;
	    }

	    public void setsNo(int sNo) {
	        this.sNo = sNo;
	    }

	    public String getFlatOfferJson() {
	        return flatOfferJson;
	    }

	    public void setFlatOfferJson(String flatOfferJson) {
	        this.flatOfferJson = flatOfferJson;
	    }

}
