package objectMapperJackson;

import java.util.ArrayList;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonProperty;

public class OfferCustomersHdrModel {
	


	public OfferCustomersHdrModel() {
        // Initialize the list to an empty ArrayList
        this.offerCustomersModels = new ArrayList<>();
    }
	
	  public List<OfferCustomerModel> getOfferCustomersModels() {
		return offerCustomersModels;
	}

	public void setOfferCustomersModels(List<OfferCustomerModel> offerCustomersModels) {
		this.offerCustomersModels = offerCustomersModels;
	}

	@JsonProperty("offerCustomersModels")
	    private List<OfferCustomerModel> offerCustomersModels;


}
