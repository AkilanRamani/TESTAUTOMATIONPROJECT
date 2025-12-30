package objectMapperJackson;

import com.fasterxml.jackson.annotation.JsonProperty;

public class OfferModel {

	
	 @JsonProperty("offerId")
	    private int offerId;

	    @JsonProperty("offerName")
	    private String offerName;

	    // Getters
	    public int getOfferId() {
	        return offerId;
	    }

	    public String getOfferName() {
	        return offerName;
	    }
}
