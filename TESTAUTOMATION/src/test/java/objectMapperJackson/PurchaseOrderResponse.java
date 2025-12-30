package objectMapperJackson;

import java.util.List;

public class PurchaseOrderResponse {
	private int poAmount;
    private String supplierId;
    private int cashDiscAmount;
    private List<ItemDetailsModelResponse> itemDetails;
    private List<String> storeAllocation; // Assuming storeAllocation is a list of strings
    private List<String> message;
    private String poRemarks;
    private int targetOutletId;
    private String expiryDate;
    private int cashDiscPerc;
    private int poNo;
    private String status;
    private int statusCode;

    // Getters and Setters
    public int getPoAmount() {
        return poAmount;
    }

    public void setPoAmount(int poAmount) {
        this.poAmount = poAmount;
    }

    public String getSupplierId() {
        return supplierId;
    }

    public void setSupplierId(String supplierId) {
        this.supplierId = supplierId;
    }

    public int getCashDiscAmount() {
        return cashDiscAmount;
    }

    public void setCashDiscAmount(int cashDiscAmount) {
        this.cashDiscAmount = cashDiscAmount;
    }

    public List<ItemDetailsModelResponse> getItemDetails() {
        return itemDetails;
    }

    public void setItemDetails(List<ItemDetailsModelResponse> itemDetails) {
        this.itemDetails = itemDetails;
    }

    public List<String> getStoreAllocation() {
        return storeAllocation;
    }

    public void setStoreAllocation(List<String> storeAllocation) {
        this.storeAllocation = storeAllocation;
    }

    public List<String> getMessage() {
        return message;
    }

    public void setMessage(List<String> message) {
        this.message = message;
    }

    public String getPoRemarks() {
        return poRemarks;
    }

    public void setPoRemarks(String poRemarks) {
        this.poRemarks = poRemarks;
    }

    public int getTargetOutletId() {
        return targetOutletId;
    }

    public void setTargetOutletId(int targetOutletId) {
        this.targetOutletId = targetOutletId;
    }

    public String getExpiryDate() {
        return expiryDate;
    }

    public void setExpiryDate(String expiryDate) {
        this.expiryDate = expiryDate;
    }

    public int getCashDiscPerc() {
        return cashDiscPerc;
    }

    public void setCashDiscPerc(int cashDiscPerc) {
        this.cashDiscPerc = cashDiscPerc;
    }

    public int getPoNo() {
        return poNo;
    }

    public void setPoNo(int poNo) {
        this.poNo = poNo;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public int getStatusCode() {
        return statusCode;
    }

    public void setStatusCode(int statusCode) {
        this.statusCode = statusCode;
    }

	@Override
	public String toString() {
		return "PurchaseOrderResponse [poAmount=" + poAmount + ", supplierId=" + supplierId + ", cashDiscAmount="
				+ cashDiscAmount + ", itemDetails=" + itemDetails + ", storeAllocation=" + storeAllocation
				+ ", message=" + message + ", poRemarks=" + poRemarks + ", targetOutletId=" + targetOutletId
				+ ", expiryDate=" + expiryDate + ", cashDiscPerc=" + cashDiscPerc + ", poNo=" + poNo + ", status="
				+ status + ", statusCode=" + statusCode + "]";
	}

   	

}
