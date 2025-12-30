package objectMapperJackson;

import java.util.Date;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;

public class PurchaseOrderItem {
	
	   @JsonProperty("buttonCaption")
	    private String buttonCaption;

	    @JsonProperty("targetOutletId")
	    private int targetOutletId;

	    @JsonProperty("shipToOutletId")
	    private int shipToOutletId;

	    @JsonProperty("locationId")
	    private String locationId;

	    public String getButtonCaption() {
			return buttonCaption;
		}

		public void setButtonCaption(String buttonCaption) {
			this.buttonCaption = buttonCaption;
		}

		public int getTargetOutletId() {
			return targetOutletId;
		}

		public void setTargetOutletId(int targetOutletId) {
			this.targetOutletId = targetOutletId;
		}

		public int getShipToOutletId() {
			return shipToOutletId;
		}

		public void setShipToOutletId(int shipToOutletId) {
			this.shipToOutletId = shipToOutletId;
		}

		public String getLocationId() {
			return locationId;
		}

		public void setLocationId(String locationId) {
			this.locationId = locationId;
		}

		public Date getExpiryDate() {
			return expiryDate;
		}

		public void setExpiryDate(Date expiryDate) {
			this.expiryDate = expiryDate;
		}

		public String getPoDate() {
			return poDate;
		}

		public void setPoDate(String poDate) {
			this.poDate = poDate;
		}

		public String getDeliveryDate() {
			return deliveryDate;
		}

		public void setDeliveryDate(String deliveryDate) {
			this.deliveryDate = deliveryDate;
		}

		public String getSupplierId() {
			return supplierId;
		}

		public void setSupplierId(String supplierId) {
			this.supplierId = supplierId;
		}

		public String getPoRemarks() {
			return poRemarks;
		}

		public void setPoRemarks(String poRemarks) {
			this.poRemarks = poRemarks;
		}

		public String getPoType() {
			return poType;
		}

		public void setPoType(String poType) {
			this.poType = poType;
		}

		public int getCategoryId() {
			return categoryId;
		}

		public void setCategoryId(int categoryId) {
			this.categoryId = categoryId;
		}

		public double getFreightCharge() {
			return freightCharge;
		}

		public void setFreightCharge(double freightCharge) {
			this.freightCharge = freightCharge;
		}

		public String getCashDiscPerc() {
			return cashDiscPerc;
		}

		public void setCashDiscPerc(String cashDiscPerc) {
			this.cashDiscPerc = cashDiscPerc;
		}

		public double getCashDiscAmount() {
			return cashDiscAmount;
		}

		public void setCashDiscAmount(double cashDiscAmount) {
			this.cashDiscAmount = cashDiscAmount;
		}

		public double getCessAmount() {
			return cessAmount;
		}

		public void setCessAmount(double cessAmount) {
			this.cessAmount = cessAmount;
		}

		public double getCessPerc() {
			return cessPerc;
		}

		public void setCessPerc(double cessPerc) {
			this.cessPerc = cessPerc;
		}

		public double getEdCessAmount() {
			return edCessAmount;
		}

		public void setEdCessAmount(double edCessAmount) {
			this.edCessAmount = edCessAmount;
		}

		public double getEdCessPerc() {
			return edCessPerc;
		}

		public void setEdCessPerc(double edCessPerc) {
			this.edCessPerc = edCessPerc;
		}

		public double getAddiEdCessAmount() {
			return addiEdCessAmount;
		}

		public void setAddiEdCessAmount(double addiEdCessAmount) {
			this.addiEdCessAmount = addiEdCessAmount;
		}

		public double getAddiEdCessPerc() {
			return addiEdCessPerc;
		}

		public void setAddiEdCessPerc(double addiEdCessPerc) {
			this.addiEdCessPerc = addiEdCessPerc;
		}

		public double getExciseDutyAmount() {
			return exciseDutyAmount;
		}

		public void setExciseDutyAmount(double exciseDutyAmount) {
			this.exciseDutyAmount = exciseDutyAmount;
		}

		public double getExciseDutyPerc() {
			return exciseDutyPerc;
		}

		public void setExciseDutyPerc(double exciseDutyPerc) {
			this.exciseDutyPerc = exciseDutyPerc;
		}

		public double getPackAmount() {
			return packAmount;
		}

		public void setPackAmount(double packAmount) {
			this.packAmount = packAmount;
		}

		public double getExtraCessAmount() {
			return extraCessAmount;
		}

		public void setExtraCessAmount(double extraCessAmount) {
			this.extraCessAmount = extraCessAmount;
		}

		public String getPoNo() {
			return poNo;
		}

		public void setPoNo(String poNo) {
			this.poNo = poNo;
		}

		public double getPoAmount() {
			return poAmount;
		}

		public void setPoAmount(double poAmount) {
			this.poAmount = poAmount;
		}

		public List<ItemDetailList> getItemDetails() {
			return itemDetails;
		}

		public void setItemDetails(List<ItemDetailList> itemDetails) {
			this.itemDetails = itemDetails;
		}

		public List<Object> getStoreAllocation() {
			return storeAllocation;
		}

		public void setStoreAllocation(List<Object> storeAllocation) {
			this.storeAllocation = storeAllocation;
		}

		@JsonProperty("expiryDate")
	    @JsonSerialize(using = CustomDateSerializer.class) // Custom serializer for formatting dates
	    private Date expiryDate;

	    @JsonProperty("poDate")
	    private String poDate; // Keeping as String to match input format

	    @JsonProperty("deliveryDate")
	    private String deliveryDate; // Keeping as String to match input format

	    @JsonProperty("supplierId")
	    private String supplierId;

	    @JsonProperty("poRemarks")
	    private String poRemarks;

	    @JsonProperty("poType")
	    private String poType;

	    @JsonProperty("categoryId")
	    private int categoryId;

	    @JsonProperty("freightCharge")
	    private double freightCharge;

	    @JsonProperty("cashDiscPerc")
	    private String cashDiscPerc;

	    @JsonProperty("cashDiscAmount")
	    private double cashDiscAmount;

	    @JsonProperty("cessAmount")
	    private double cessAmount;

	    @JsonProperty("cessPerc")
	    private double cessPerc;

	    @JsonProperty("edCessAmount")
	    private double edCessAmount;

	    @JsonProperty("edCessPerc")
	    private double edCessPerc;

	    @JsonProperty("addiEdCessAmount")
	    private double addiEdCessAmount;

	    @JsonProperty("addiEdCessPerc")
	    private double addiEdCessPerc;

	    @JsonProperty("exciseDutyAmount")
	    private double exciseDutyAmount;

	    @JsonProperty("exciseDutyPerc")
	    private double exciseDutyPerc;

	    @JsonProperty("packAmount")
	    private double packAmount;

	    @JsonProperty("extraCessAmount")
	    private double extraCessAmount;

	    @JsonProperty("poNo")
	    private String poNo;

	    @JsonProperty("poAmount")
	    private double poAmount;

	    @JsonProperty("itemDetails")
	    private List<ItemDetailList> itemDetails; // List of item details

	    @JsonProperty("storeAllocation")
	    private List<Object> storeAllocation;

}
