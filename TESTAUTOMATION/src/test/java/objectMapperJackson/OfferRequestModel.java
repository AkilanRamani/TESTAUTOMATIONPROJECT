package objectMapperJackson;

import com.fasterxml.jackson.annotation.JsonProperty;

public class OfferRequestModel {
	
	 private String mode;

	    @JsonProperty("offerScheduleGetModel")
	    private OfferScheduleGetModel offerScheduleGetModel;

	    @JsonProperty("offerOutletSpecificHdrModel")
	    private OfferOutletSpecificHdrModel offerOutletSpecificHdrModel;

	    @JsonProperty("offerProductsRequestModel")
	    private OfferProductsRequestModel offerProductsRequestModel;

	    public String getMode() {
			return mode;
		}

		public void setMode(String mode) {
			this.mode = mode;
		}

		public OfferScheduleGetModel getOfferScheduleGetModel() {
			return offerScheduleGetModel;
		}

		public void setOfferScheduleGetModel(OfferScheduleGetModel offerScheduleGetModel) {
			this.offerScheduleGetModel = offerScheduleGetModel;
		}

		public OfferOutletSpecificHdrModel getOfferOutletSpecificHdrModel() {
			return offerOutletSpecificHdrModel;
		}

		public void setOfferOutletSpecificHdrModel(OfferOutletSpecificHdrModel offerOutletSpecificHdrModel) {
			this.offerOutletSpecificHdrModel = offerOutletSpecificHdrModel;
		}

		public OfferProductsRequestModel getOfferProductsRequestModel() {
			return offerProductsRequestModel;
		}

		public void setOfferProductsRequestModel(OfferProductsRequestModel offerProductsRequestModel) {
			this.offerProductsRequestModel = offerProductsRequestModel;
		}

		public OfferIssuesRequestModel getOfferIssuesRequestModel() {
			return offerIssuesRequestModel;
		}

		public void setOfferIssuesRequestModel(OfferIssuesRequestModel offerIssuesRequestModel) {
			this.offerIssuesRequestModel = offerIssuesRequestModel;
		}

		public OfferCustCatHdrModel getOfferCustCatHdrModel() {
			return offerCustCatHdrModel;
		}

		public void setOfferCustCatHdrModel(OfferCustCatHdrModel offerCustCatHdrModel) {
			this.offerCustCatHdrModel = offerCustCatHdrModel;
		}

		public OfferBillGridModel getOfferBillGridModel() {
			return offerBillGridModel;
		}

		public void setOfferBillGridModel(OfferBillGridModel offerBillGridModel) {
			this.offerBillGridModel = offerBillGridModel;
		}

		public OfferCustomersHdrModel getOfferCustomersHdrModel() {
			return offerCustomersHdrModel;
		}

		public void setOfferCustomersHdrModel(OfferCustomersHdrModel offerCustomersHdrModel) {
			this.offerCustomersHdrModel = offerCustomersHdrModel;
		}

		public OfferPromotionModelData getOfferPromotionModel() {
			return offerPromotionModel;
		}

		public void setOfferPromotionModel(OfferPromotionModelData offerPromotionModel2) {
			this.offerPromotionModel = offerPromotionModel2;
		}

		@JsonProperty("offerIssuesRequestModel")
	    private OfferIssuesRequestModel offerIssuesRequestModel;

	    @JsonProperty("offerCustCatHdrModel")
	    private OfferCustCatHdrModel offerCustCatHdrModel;

	    @JsonProperty("offerBillGridModel")
	    private OfferBillGridModel offerBillGridModel;

	    @JsonProperty("offerCustomersHdrModel")
	    private OfferCustomersHdrModel offerCustomersHdrModel;

	    @JsonProperty("offerPromotionModel")
	    private OfferPromotionModelData offerPromotionModel;

}
