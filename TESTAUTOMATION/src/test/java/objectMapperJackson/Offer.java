package objectMapperJackson;

import jakarta.json.bind.annotation.JsonbProperty;

public class Offer {
	
	 public String getDefaultOfferOn() {
		return defaultOfferOn;
	}

	public void setDefaultOfferOn(String defaultOfferOn) {
		this.defaultOfferOn = defaultOfferOn;
	}

	public String getDefaultOfferCondition() {
		return defaultOfferCondition;
	}

	public void setDefaultOfferCondition(String defaultOfferCondition) {
		this.defaultOfferCondition = defaultOfferCondition;
	}

	public int getDefaultOfferValueFrom() {
		return defaultOfferValueFrom;
	}

	public void setDefaultOfferValueFrom(int defaultOfferValueFrom) {
		this.defaultOfferValueFrom = defaultOfferValueFrom;
	}

	public int getDefaultOfferValueTo() {
		return defaultOfferValueTo;
	}

	public void setDefaultOfferValueTo(int defaultOfferValueTo) {
		this.defaultOfferValueTo = defaultOfferValueTo;
	}

	public int getDefaultOfferValue() {
		return defaultOfferValue;
	}

	public void setDefaultOfferValue(int defaultOfferValue) {
		this.defaultOfferValue = defaultOfferValue;
	}

	public String getDefaultOfferApplyTo() {
		return defaultOfferApplyTo;
	}

	public void setDefaultOfferApplyTo(String defaultOfferApplyTo) {
		this.defaultOfferApplyTo = defaultOfferApplyTo;
	}

	public int getDefaultOfferApplyToValue() {
		return defaultOfferApplyToValue;
	}

	public void setDefaultOfferApplyToValue(int defaultOfferApplyToValue) {
		this.defaultOfferApplyToValue = defaultOfferApplyToValue;
	}

	public int getBatchWiseOffer() {
		return batchWiseOffer;
	}

	public void setBatchWiseOffer(int batchWiseOffer) {
		this.batchWiseOffer = batchWiseOffer;
	}

	public int getItemUomWiseOffer() {
		return itemUomWiseOffer;
	}

	public void setItemUomWiseOffer(int itemUomWiseOffer) {
		this.itemUomWiseOffer = itemUomWiseOffer;
	}

	public String getDistributorId() {
		return distributorId;
	}

	public void setDistributorId(String distributorId) {
		this.distributorId = distributorId;
	}

	public String getAllItems() {
		return allItems;
	}

	public void setAllItems(String allItems) {
		this.allItems = allItems;
	}

	@JsonbProperty("defaultOfferOn")
	    private String defaultOfferOn;

	    @JsonbProperty("defaultOfferCondition")
	    private String defaultOfferCondition;

	    @JsonbProperty("defaultOfferValueFrom")
	    private int defaultOfferValueFrom;

	    @JsonbProperty("defaultOfferValueTo")
	    private int defaultOfferValueTo;

	    @JsonbProperty("defaultOfferValue")
	    private int defaultOfferValue;

	    @JsonbProperty("defaultOfferApplyTo")
	    private String defaultOfferApplyTo;

	    @JsonbProperty("defaultOfferApplyToValue")
	    private int defaultOfferApplyToValue;

	    @JsonbProperty("batchWiseOffer")
	    private int batchWiseOffer;

	    @JsonbProperty("itemUomWiseOffer")
	    private int itemUomWiseOffer;

	    @JsonbProperty("distributorId")
	    private String distributorId;

	    @JsonbProperty("allItems")
	    private String allItems;

	    // Constructors, getters, setters
	    public Offer() {}

	    public Offer(String defaultOfferOn, String defaultOfferCondition, int defaultOfferValueFrom, int defaultOfferValueTo,
	                 int defaultOfferValue, String defaultOfferApplyTo, int defaultOfferApplyToValue, int batchWiseOffer,
	                 int itemUomWiseOffer, String distributorId, String allItems) {
	        this.defaultOfferOn = defaultOfferOn;
	        this.defaultOfferCondition = defaultOfferCondition;
	        this.defaultOfferValueFrom = defaultOfferValueFrom;
	        this.defaultOfferValueTo = defaultOfferValueTo;
	        this.defaultOfferValue = defaultOfferValue;
	        this.defaultOfferApplyTo = defaultOfferApplyTo;
	        this.defaultOfferApplyToValue = defaultOfferApplyToValue;
	        this.batchWiseOffer = batchWiseOffer;
	        this.itemUomWiseOffer = itemUomWiseOffer;
	        this.distributorId = distributorId;
	        this.allItems = allItems;
	    }

}
