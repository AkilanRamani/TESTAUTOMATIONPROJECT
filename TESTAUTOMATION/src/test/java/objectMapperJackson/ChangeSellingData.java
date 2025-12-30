package objectMapperJackson;

import java.util.List;

import com.fasterxml.jackson.dataformat.xml.annotation.JacksonXmlElementWrapper;
import com.fasterxml.jackson.dataformat.xml.annotation.JacksonXmlProperty;

public class ChangeSellingData {
	private String status;
    private String message;
    private Data data;

    // Getters and Setters
    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public Data getData() {
        return data;
    }

    public void setData(Data data) {
        this.data = data;
    }

    public static class Data {
        
        private String outlets;
        private boolean allowLessSp;

        @JacksonXmlElementWrapper(localName = "csListItem")
        @JacksonXmlProperty(localName = "csListItem")
        private List<CsListItem> csListItem;

        @JacksonXmlElementWrapper(localName = "parentItemList")
        @JacksonXmlProperty(localName = "parentItemList")
        private List<String> parentItemList;

        // Getters and Setters
        public String getOutlets() {
            return outlets;
        }

        public void setOutlets(String outlets) {
            this.outlets = outlets;
        }

        public boolean isAllowLessSp() {
            return allowLessSp;
        }

        public void setAllowLessSp(boolean allowLessSp) {
            this.allowLessSp = allowLessSp;
        }

        public List<CsListItem> getCsListItem() {
            return csListItem;
        }

        public void setCsListItem(List<CsListItem> csListItem) {
            this.csListItem = csListItem;
        }

        public List<String> getParentItemList() {
            return parentItemList;
        }

        public void setParentItemList(List<String> parentItemList) {
            this.parentItemList = parentItemList;
        }
    }

    public static class CsListItem {
        
        private String itemCode;
        private String itemName;
        private String oldMRP;
        private String newMRP;
        private String oldSP;
        private String newSP;
        private String compId;
        private String purchasePrice;
        private String batchNum;
        private String eanCode;
        private String newMinSP;
        private String newMinSPCC;
        private String additionalAmt;
        private String changeId;
        private double subValueMRP;
        private double subValueSP;

        // Getters and Setters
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
    }

}
