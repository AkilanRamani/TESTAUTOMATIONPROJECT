package objectMapperJackson;

import java.util.ArrayList;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonProperty;

public class OfferProductsRequestModel {
	
	  public OfferProductsRequestModel() {
	        // Initialize the list to an empty ArrayList
	        this.offerProductRequestModels = new ArrayList<>();
	    }

	  @JsonProperty("offerProductRequestModels")
	    private List<OfferProductRequestModel> offerProductRequestModels;

	public List<OfferProductRequestModel> getOfferProductRequestModels() {
		return offerProductRequestModels;
	}

	public void setOfferProductRequestModels(List<OfferProductRequestModel> offerProductRequestModels) {
		this.offerProductRequestModels = offerProductRequestModels;
	}

}
