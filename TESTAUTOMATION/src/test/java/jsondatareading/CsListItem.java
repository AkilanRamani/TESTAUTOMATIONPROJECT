package jsondatareading;

import com.fasterxml.jackson.annotation.JsonProperty;

public class CsListItem {
	
	  @Override
	public String toString() {
		return "CsListItem [itemCode=" + itemCode + ", itemName=" + itemName + ", oldMRP=" + oldMRP + ", newMRP="
				+ newMRP + ", oldSP=" + oldSP + ", newSP=" + newSP + ", compId=" + compId + ", purchasePrice="
				+ purchasePrice + ", batchNum=" + batchNum + ", eanCode=" + eanCode + ", newMinSP=" + newMinSP
				+ ", newMinSPCC=" + newMinSPCC + ", additionalAmt=" + additionalAmt + ", changeId=" + changeId
				+ ", subValueMRP=" + subValueMRP + ", subValueSP=" + subValueSP + "]";
	}

	public String getItemCode() {
		return itemCode;
	}

	public void setItemCode(String itemCode) {
		this.itemCode = itemCode;
	}

	public String getItemName() {
		return itemName;
	}

	public void setItemName(String itemName) {
		this.itemName = itemName;
	}

	public String getOldMRP() {
		return oldMRP;
	}

	public void setOldMRP(String oldMRP) {
		this.oldMRP = oldMRP;
	}

	public String getNewMRP() {
		return newMRP;
	}

	public void setNewMRP(String newMRP) {
		this.newMRP = newMRP;
	}

	public String getOldSP() {
		return oldSP;
	}

	public void setOldSP(String oldSP) {
		this.oldSP = oldSP;
	}

	public String getNewSP() {
		return newSP;
	}

	public void setNewSP(String newSP) {
		this.newSP = newSP;
	}

	public String getCompId() {
		return compId;
	}

	public void setCompId(String compId) {
		this.compId = compId;
	}

	public String getPurchasePrice() {
		return purchasePrice;
	}

	public void setPurchasePrice(String purchasePrice) {
		this.purchasePrice = purchasePrice;
	}

	public String getBatchNum() {
		return batchNum;
	}

	public void setBatchNum(String batchNum) {
		this.batchNum = batchNum;
	}

	public String getEanCode() {
		return eanCode;
	}

	public void setEanCode(String eanCode) {
		this.eanCode = eanCode;
	}

	public String getNewMinSP() {
		return newMinSP;
	}

	public void setNewMinSP(String newMinSP) {
		this.newMinSP = newMinSP;
	}

	public String getNewMinSPCC() {
		return newMinSPCC;
	}

	public void setNewMinSPCC(String newMinSPCC) {
		this.newMinSPCC = newMinSPCC;
	}

	public String getAdditionalAmt() {
		return additionalAmt;
	}

	public void setAdditionalAmt(String additionalAmt) {
		this.additionalAmt = additionalAmt;
	}

	public String getChangeId() {
		return changeId;
	}

	public void setChangeId(String changeId) {
		this.changeId = changeId;
	}

	public double getSubValueMRP() {
		return subValueMRP;
	}

	public void setSubValueMRP(double subValueMRP) {
		this.subValueMRP = subValueMRP;
	}

	public double getSubValueSP() {
		return subValueSP;
	}

	public void setSubValueSP(double subValueSP) {
		this.subValueSP = subValueSP;
	}

	@JsonProperty("itemCode")
	    private String itemCode;

	    @JsonProperty("itemName")
	    private String itemName;

	    @JsonProperty("oldMRP")
	    private String oldMRP;

	    @JsonProperty("newMRP")
	    private String newMRP;

	    @JsonProperty("oldSP")
	    private String oldSP;

	    @JsonProperty("newSP")
	    private String newSP;

	    @JsonProperty("compId")
	    private String compId;

	    @JsonProperty("purchasePrice")
	    private String purchasePrice;

	    @JsonProperty("batchNum")
	    private String batchNum;

	    @JsonProperty("eanCode")
	    private String eanCode;

	    @JsonProperty("newMinSP")
	    private String newMinSP;

	    @JsonProperty("newMinSPCC")
	    private String newMinSPCC;

	    @JsonProperty("additionalAmt")
	    private String additionalAmt;

	    @JsonProperty("changeId")
	    private String changeId;

	    @JsonProperty("subValueMRP")
	    private double subValueMRP;

	    @JsonProperty("subValueSP")
	    private double subValueSP;

	   
	}


