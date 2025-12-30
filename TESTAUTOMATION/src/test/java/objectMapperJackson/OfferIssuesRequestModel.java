package objectMapperJackson;

import java.util.ArrayList;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonProperty;

public class OfferIssuesRequestModel {
	
	 public OfferIssuesRequestModel() {
	        // Initialize the list to an empty ArrayList
	        this.offerIssueRequestModels = new ArrayList<>();
	    }
	
	 public List<OfferIssueRequestModel> getOfferIssueRequestModels() {
		return offerIssueRequestModels;
	}

	public void setOfferIssueRequestModels(List<OfferIssueRequestModel> offerIssueRequestModels) {
		this.offerIssueRequestModels = offerIssueRequestModels;
	}

	@JsonProperty("offerIssueRequestModels")
	    private List<OfferIssueRequestModel> offerIssueRequestModels;

}
