package objectMapperJackson;

import java.util.Date;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;

public class PurchaseOrderModel {
	
	 private String buttonCaption;
	    private int targetOutletId;
	    private int shipToOutletId;
	    private String locationId;

	    @JsonSerialize(using = CustomDateSerializer.class)
	    @JsonProperty("expiryDate")
	    private Date expiryDate;

	    @JsonSerialize(using = CustomDateSerializer.class)
	    @JsonProperty("poDate")
	    private Date poDate;

	    @JsonSerialize(using = CustomDateSerializer.class)
	    @JsonProperty("deliveryDate")
	    private Date deliveryDate;

	    private String supplierId;
	    private String poRemarks;
	    private String poType;
	    private int categoryId;
	    private int freightCharge;
	    private String cashDiscPerc;
	    private int cashDiscAmount;
	    private int cessAmount;
	    private int cessPerc;
	    private int edCessAmount;
	    private int edCessPerc;
	    private int addiEdCessAmount;
	    private int addiEdCessPerc;
	    private int exciseDutyAmount;
	    private int exciseDutyPerc;
	    private int packAmount;
	    private int extraCessAmount;
	    private String poNo;
	    private double poAmount;
	    private List<ItemDetailsModel> itemDetails;
	    private List<String> storeAllocation;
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
		public Date getPoDate() {
			return poDate;
		}
		public void setPoDate(Date poDate) {
			this.poDate = poDate;
		}
		public Date getDeliveryDate() {
			return deliveryDate;
		}
		public void setDeliveryDate(Date deliveryDate) {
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
		public int getFreightCharge() {
			return freightCharge;
		}
		public void setFreightCharge(int freightCharge) {
			this.freightCharge = freightCharge;
		}
		public String getCashDiscPerc() {
			return cashDiscPerc;
		}
		public void setCashDiscPerc(String cashDiscPerc) {
			this.cashDiscPerc = cashDiscPerc;
		}
		public int getCashDiscAmount() {
			return cashDiscAmount;
		}
		public void setCashDiscAmount(int cashDiscAmount) {
			this.cashDiscAmount = cashDiscAmount;
		}
		public int getCessAmount() {
			return cessAmount;
		}
		public void setCessAmount(int cessAmount) {
			this.cessAmount = cessAmount;
		}
		public int getCessPerc() {
			return cessPerc;
		}
		public void setCessPerc(int cessPerc) {
			this.cessPerc = cessPerc;
		}
		public int getEdCessAmount() {
			return edCessAmount;
		}
		public void setEdCessAmount(int edCessAmount) {
			this.edCessAmount = edCessAmount;
		}
		public int getEdCessPerc() {
			return edCessPerc;
		}
		public void setEdCessPerc(int edCessPerc) {
			this.edCessPerc = edCessPerc;
		}
		public int getAddiEdCessAmount() {
			return addiEdCessAmount;
		}
		public void setAddiEdCessAmount(int addiEdCessAmount) {
			this.addiEdCessAmount = addiEdCessAmount;
		}
		public int getAddiEdCessPerc() {
			return addiEdCessPerc;
		}
		public void setAddiEdCessPerc(int addiEdCessPerc) {
			this.addiEdCessPerc = addiEdCessPerc;
		}
		public int getExciseDutyAmount() {
			return exciseDutyAmount;
		}
		public void setExciseDutyAmount(int exciseDutyAmount) {
			this.exciseDutyAmount = exciseDutyAmount;
		}
		public int getExciseDutyPerc() {
			return exciseDutyPerc;
		}
		public void setExciseDutyPerc(int exciseDutyPerc) {
			this.exciseDutyPerc = exciseDutyPerc;
		}
		public int getPackAmount() {
			return packAmount;
		}
		public void setPackAmount(int packAmount) {
			this.packAmount = packAmount;
		}
		public int getExtraCessAmount() {
			return extraCessAmount;
		}
		public void setExtraCessAmount(int extraCessAmount) {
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
		public List<ItemDetailsModel> getItemDetails() {
			return itemDetails;
		}
		public void setItemDetails(List<ItemDetailsModel> list) {
			this.itemDetails = list;
		}
		public List<String> getStoreAllocation() {
			return storeAllocation;
		}
		public void setStoreAllocation(List<String> storeAllocation) {
			this.storeAllocation = storeAllocation;
		}
	    


}
