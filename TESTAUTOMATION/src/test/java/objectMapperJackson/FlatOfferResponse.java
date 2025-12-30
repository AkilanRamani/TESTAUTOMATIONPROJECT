package objectMapperJackson;

import java.util.List;

public class FlatOfferResponse {
	 private List<String> filteredItemCodes;
	    private List<FlatOfferDetail> flatOfferDetails;
	    private List<String> itemCodesWithData;
	    private String message;
	    private String status;

	    // Getters and Setters
	    public List<String> getFilteredItemCodes() {
	        return filteredItemCodes;
	    }

	    public void setFilteredItemCodes(List<String> filteredItemCodes) {
	        this.filteredItemCodes = filteredItemCodes;
	    }

	    public List<FlatOfferDetail> getFlatOfferDetails() {
	        return flatOfferDetails;
	    }

	    public void setFlatOfferDetails(List<FlatOfferDetail> flatOfferDetails) {
	        this.flatOfferDetails = flatOfferDetails;
	    }

	    public List<String> getItemCodesWithData() {
	        return itemCodesWithData;
	    }

	    public void setItemCodesWithData(List<String> itemCodesWithData) {
	        this.itemCodesWithData = itemCodesWithData;
	    }

	    public String getMessage() {
	        return message;
	    }

	    public void setMessage(String message) {
	        this.message = message;
	    }

	    public String getStatus() {
	        return status;
	    }

	    public void setStatus(String status) {
	        this.status = status;
	    }

}
