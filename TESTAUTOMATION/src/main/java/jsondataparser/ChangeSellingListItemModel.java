package jsondataparser;

public class ChangeSellingListItemModel {

	@Override
	public String toString() {
		return "ChangeSellingListItemModel [itemCode=" + itemCode + ", itemName=" + itemName + ", oldMRP=" + oldMRP
				+ ", newMRP=" + newMRP + ", oldSP=" + oldSP + ", newSP=" + newSP + ", compId=" + compId
				+ ", purchasePrice=" + purchasePrice + ", batchNum=" + batchNum + ", eanCode=" + eanCode + ", newMinSP="
				+ newMinSP + ", newMinSPCC=" + newMinSPCC + ", additionalAmt=" + additionalAmt + ", changeId="
				+ changeId + ", subValueMRP=" + subValueMRP + ", subValueSP=" + subValueSP + "]";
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
	public String getSubValueMRP() {
		return subValueMRP;
	}
	public void setSubValueMRP(String subValueMRP) {
		this.subValueMRP = subValueMRP;
	}
	public String getSubValueSP() {
		return subValueSP;
	}
	public void setSubValueSP(String subValueSP) {
		this.subValueSP = subValueSP;
	}
	String itemCode;
	String itemName;
	String oldMRP;
	String newMRP;
	String oldSP;
	String newSP;
	String compId;
	String purchasePrice;
	String batchNum;
	String eanCode;
	String newMinSP;
	String newMinSPCC;
	String additionalAmt;
	String changeId;
	String subValueMRP;
	String subValueSP;

}
