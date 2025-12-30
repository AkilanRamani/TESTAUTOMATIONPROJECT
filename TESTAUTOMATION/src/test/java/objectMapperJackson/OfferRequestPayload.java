package objectMapperJackson;

public class OfferRequestPayload {
	 private String defaultOfferOn;
	    private String defaultOfferCondition;
	    private int defaultOfferValueFrom;
	    private int defaultOfferValueTo;
	    private int defaultOfferValue;
	    private String defaultOfferApplyTo;
	    private int defaultOfferApplyToValue;
	    private int batchWiseOffer;
	    @Override
		public String toString() {
			return "OfferRequestPayload [defaultOfferOn=" + defaultOfferOn + ", defaultOfferCondition="
					+ defaultOfferCondition + ", defaultOfferValueFrom=" + defaultOfferValueFrom
					+ ", defaultOfferValueTo=" + defaultOfferValueTo + ", defaultOfferValue=" + defaultOfferValue
					+ ", defaultOfferApplyTo=" + defaultOfferApplyTo + ", defaultOfferApplyToValue="
					+ defaultOfferApplyToValue + ", batchWiseOffer=" + batchWiseOffer + ", itemUomWiseOffer="
					+ itemUomWiseOffer + ", distributorId=" + distributorId + ", allItems=" + allItems + "]";
		}
		private int itemUomWiseOffer;
	    private String distributorId;
	    private boolean allItems;
		public String getDefaultOfferOn() {
			return defaultOfferOn;
		}
		public void setDefaultOfferOn(String defaultOfferOn) {
			this.defaultOfferOn = defaultOfferOn;
		}
		public String getDefaultOfferCondition() {
			return defaultOfferCondition;
		}
		public void setDefaultOfferCondition(String defaultOfferCondition) {
			this.defaultOfferCondition = defaultOfferCondition;
		}
		public int getDefaultOfferValueFrom() {
			return defaultOfferValueFrom;
		}
		public void setDefaultOfferValueFrom(int defaultOfferValueFrom) {
			this.defaultOfferValueFrom = defaultOfferValueFrom;
		}
		public int getDefaultOfferValueTo() {
			return defaultOfferValueTo;
		}
		public void setDefaultOfferValueTo(int defaultOfferValueTo) {
			this.defaultOfferValueTo = defaultOfferValueTo;
		}
		public int getDefaultOfferValue() {
			return defaultOfferValue;
		}
		public void setDefaultOfferValue(int defaultOfferValue) {
			this.defaultOfferValue = defaultOfferValue;
		}
		public String getDefaultOfferApplyTo() {
			return defaultOfferApplyTo;
		}
		public void setDefaultOfferApplyTo(String defaultOfferApplyTo) {
			this.defaultOfferApplyTo = defaultOfferApplyTo;
		}
		public int getDefaultOfferApplyToValue() {
			return defaultOfferApplyToValue;
		}
		public void setDefaultOfferApplyToValue(int defaultOfferApplyToValue) {
			this.defaultOfferApplyToValue = defaultOfferApplyToValue;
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
		public String getDistributorId() {
			return distributorId;
		}
		public void setDistributorId(String distributorId) {
			this.distributorId = distributorId;
		}
		public boolean isAllItems() {
			return allItems;
		}
		public void setAllItems(boolean allItems) {
			this.allItems = allItems;
		}

}
