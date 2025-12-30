package objectMapperJackson;

import java.util.ArrayList;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonProperty;

public class OfferCustCatHdrModel {
	
	 public OfferCustCatHdrModel() {
	        new ArrayList<>();
	    }

	 public List<OfferCustCatModel> getOfferCustCatModels() {
		return offerCustCatModels;
	}

	public void setOfferCustCatModels(List<OfferCustCatModel> offerCustCatModels) {
		this.offerCustCatModels = offerCustCatModels;
	}

	@JsonProperty("offerCustCatModels")
	    private List<OfferCustCatModel> offerCustCatModels;
}
