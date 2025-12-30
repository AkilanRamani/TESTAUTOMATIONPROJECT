package objectMapperJackson;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonProperty;

public class OfferOutletSpecificHdrModel {
	
	@JsonProperty("offerOutletSpecificModels")
    private List<OfferOutletSpecificModel> offerOutletSpecificModels;

	public List<OfferOutletSpecificModel> getOfferOutletSpecificModels() {
		return offerOutletSpecificModels;
	}

	public void setOfferOutletSpecificModels(List<OfferOutletSpecificModel> offerOutletSpecificModels) {
		this.offerOutletSpecificModels = offerOutletSpecificModels;
	}

}
