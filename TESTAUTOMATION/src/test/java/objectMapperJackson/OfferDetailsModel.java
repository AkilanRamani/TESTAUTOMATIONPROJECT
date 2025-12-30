package objectMapperJackson;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;

@JsonSerialize(using = UpperCaseSerializer.class)
public class OfferDetailsModel {
	
	@UpperCase
	 @JsonProperty("defaultOfferOn")
	    private String defaultOfferOn;

	    @JsonProperty("defaultOfferCondition")
	    private String defaultOfferCondition;

	    @JsonProperty("defaultOfferValueFrom")
	    private int defaultOfferValueFrom;

	    @JsonProperty("defaultOfferValueTo")
	    private int defaultOfferValueTo;

	    @JsonProperty("defaultOfferValue")
	    private int defaultOfferValue;

	    @JsonProperty("defaultOfferApplyTo")
	    private String defaultOfferApplyTo;

	    @JsonProperty("defaultOfferApplyToValue")
	    private int defaultOfferApplyToValue;

	    @JsonProperty("batchWiseOffer")
	    private int batchWiseOffer;

	    @JsonProperty("itemUomWiseOffer")
	    private int itemUomWiseOffer;

	    @JsonProperty("distributorId")
	    private String distributorId;

	    @JsonProperty("allItems")
	    private String allItems;

	    public OfferDetailsModel(String defaultOfferOn, String defaultOfferCondition, int defaultOfferValueFrom, int defaultOfferValueTo,
                int defaultOfferValue, String defaultOfferApplyTo, int defaultOfferApplyToValue,
                int batchWiseOffer, int itemUomWiseOffer, String distributorId, String allItems) {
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
