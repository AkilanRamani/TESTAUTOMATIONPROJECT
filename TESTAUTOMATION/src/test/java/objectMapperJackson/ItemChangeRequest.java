package objectMapperJackson;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonAutoDetect;
import com.fasterxml.jackson.annotation.JsonProperty;


@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.NON_PRIVATE) 
public class ItemChangeRequest {

	
	    @JsonProperty("sender")
	    private String sender;

	    @JsonProperty("type")
	    private String type;

	    @JsonProperty("base")
	    private String base;

	    @JsonProperty("hstock")
	    private String hstock;

	    @JsonProperty("catCode")
	    private String catCode;

	    @JsonProperty("catName")
	    private String catName;

	    @JsonProperty("catValue")
	    private String catValue;

	    @JsonProperty("selectedOutlet")
	    private String selectedOutlet;

	    @JsonProperty("selectedAreas")
	    private String selectedAreas;

	    @JsonProperty("sendOutlet")
	    private String sendOutlet;

	    @JsonProperty("deliveryDate")
	    private String deliveryDate;

	    @JsonProperty("basedOn")
	    private String basedOn;

	    @JsonProperty("spgroupCode")
	    private String spgroupCode;

	    @JsonProperty("spgroup")
	    private String spgroup;

	    @JsonProperty("childItems")
	    private String childItems;

	    @JsonProperty("conform")
	    private String conform;

	    @JsonProperty("parentItemList")
	    private List<String> parentItemList;

	    @JsonProperty("changeSellingListItem")
	    private List<ChangeSellingItem> changeSellingListItem;

	    // Getters and Setters
	    public String getSender() {
	        return sender;
	    }

	    public void setSender(String sender) {
	        this.sender = sender;
	    }

	    public String getType() {
	        return type;
	    }

	    public void setType(String type) {
	        this.type = type;
	    }

	    public String getBase() {
	        return base;
	    }

	    public void setBase(String base) {
	        this.base = base;
	    }

	    public String getHstock() {
	        return hstock;
	    }

	    public void setHstock(String hstock) {
	        this.hstock = hstock;
	    }

	    public String getCatCode() {
	        return catCode;
	    }

	    public void setCatCode(String catCode) {
	        this.catCode = catCode;
	    }

	    public String getCatName() {
	        return catName;
	    }

	    public void setCatName(String catName) {
	        this.catName = catName;
	    }

	    public String getCatValue() {
	        return catValue;
	    }

	    public void setCatValue(String catValue) {
	        this.catValue = catValue;
	    }

	    public String getSelectedOutlet() {
	        return selectedOutlet;
	    }

	    public void setSelectedOutlet(String selectedOutlet) {
	        this.selectedOutlet = selectedOutlet;
	    }

	    public String getSelectedAreas() {
	        return selectedAreas;
	    }

	    public void setSelectedAreas(String selectedAreas) {
	        this.selectedAreas = selectedAreas;
	    }

	    public String getSendOutlet() {
	        return sendOutlet;
	    }

	    public void setSendOutlet(String sendOutlet) {
	        this.sendOutlet = sendOutlet;
	    }

	    public String getDeliveryDate() {
	        return deliveryDate;
	    }

	    public void setDeliveryDate(String deliveryDate) {
	        this.deliveryDate = deliveryDate;
	    }

	    public String getBasedOn() {
	        return basedOn;
	    }

	    public void setBasedOn(String basedOn) {
	        this.basedOn = basedOn;
	    }

	    public String getSpgroupCode() {
	        return spgroupCode;
	    }

	    public void setSpgroupCode(String spgroupCode) {
	        this.spgroupCode = spgroupCode;
	    }

	    public String getSpgroup() {
	        return spgroup;
	    }

	    public void setSpgroup(String spgroup) {
	        this.spgroup = spgroup;
	    }

	    public String getChildItems() {
	        return childItems;
	    }

	    public void setChildItems(String childItems) {
	        this.childItems = childItems;
	    }

	    public String getConform() {
	        return conform;
	    }

	    public void setConform(String conform) {
	        this.conform = conform;
	    }

	    public List<String> getParentItemList() {
	        return parentItemList;
	    }

	    public void setParentItemList(List<String> parentItemList) {
	        this.parentItemList = parentItemList;
	    }

	    public List<ChangeSellingItem> getChangeSellingListItem() {
	        return changeSellingListItem;
	    }

	    public void setChangeSellingListItem(List<ChangeSellingItem> changeSellingListItem) {
	        this.changeSellingListItem = changeSellingListItem;
	    }

	    // Nested class for change selling items
	    @JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY) // Set field visibility to ANY for nested class
	    public static class ChangeSellingItem {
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
	        private Object newSP; // Could be a String or Integer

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
	        private int subValueMRP;

	        @JsonProperty("subValueSP")
	        private int subValueSP;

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

	        public Object getNewSP() {
	            return newSP;
	        }

	        public void setNewSP(Object newSP) {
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

	        public int getSubValueMRP() {
	            return subValueMRP;
	        }

	        public void setSubValueMRP(int subValueMRP) {
	            this.subValueMRP = subValueMRP;
	        }

	        public int getSubValueSP() {
	            return subValueSP;
	        }

	        public void setSubValueSP(int subValueSP) {
	            this.subValueSP = subValueSP;
	        }
	    }
}