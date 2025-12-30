package objectMapperJackson;



import com.fasterxml.jackson.annotation.JsonPropertyOrder;
import com.fasterxml.jackson.annotation.JsonRawValue;

@JsonPropertyOrder({
    "flatOfferDetails",
    "batchWiseOffer",
    "itemUomWiseOffer"
})
public class OfferPayload {
	   @JsonRawValue
	    private String flatOfferDetails;

	    private int batchWiseOffer;
	    private int itemUomWiseOffer;

	    // Constructor
	    public OfferPayload(String flatOfferDetails, int batchWiseOffer, int itemUomWiseOffer) {
	        this.flatOfferDetails = flatOfferDetails;
	        this.batchWiseOffer = batchWiseOffer;
	        this.itemUomWiseOffer = itemUomWiseOffer;
	    }

		public String getFlatOfferDetails() {
			return flatOfferDetails;
		}

		public void setFlatOfferDetails(String flatOfferDetails) {
			this.flatOfferDetails = flatOfferDetails;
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

}
