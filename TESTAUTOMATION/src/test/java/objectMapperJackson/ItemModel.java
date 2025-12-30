package objectMapperJackson;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

@JsonIgnoreProperties(ignoreUnknown = true)
public class ItemModel {
	 @JsonProperty("productType")
	    private String productType;

	    @JsonProperty("type")
	    private String type;

	    @JsonProperty("base")
	    private String base;

	    @JsonProperty("groupCode")
	    private String groupCode;

	    @JsonProperty("bulkType")
	    private String bulkType;

	    @JsonProperty("spBasedOn")
	    private String spBasedOn;

	    @JsonProperty("applyFor")
	    private String applyFor;

	    @JsonProperty("refOutlet")
	    private String refOutlet;

	    @JsonProperty("refArea")
	    private String refArea;

	    @JsonProperty("catCode")
	    private String catCode;

	    @JsonProperty("catValueCode")
	    private String catValueCode;

	    @JsonProperty("itemCode")
	    private String itemCode;

	    @JsonProperty("isChildItems")
	    private boolean isChildItems;

	    @JsonProperty("hstock")
	    private boolean hstock;

	    @JsonProperty("catName")
	    private String catName;

	    // Getters and Setters
	    public String getProductType() {
	        return productType;
	    }

	    public void setProductType(String productType) {
	        this.productType = productType;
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

	    public String getGroupCode() {
	        return groupCode;
	    }

	    public void setGroupCode(String groupCode) {
	        this.groupCode = groupCode;
	    }

	    public String getBulkType() {
	        return bulkType;
	    }

	    public void setBulkType(String bulkType) {
	        this.bulkType = bulkType;
	    }

	    public String getSpBasedOn() {
	        return spBasedOn;
	    }

	    public void setSpBasedOn(String spBasedOn) {
	        this.spBasedOn = spBasedOn;
	    }

	    public String getApplyFor() {
	        return applyFor;
	    }

	    public void setApplyFor(String applyFor) {
	        this.applyFor = applyFor;
	    }

	    public String getRefOutlet() {
	        return refOutlet;
	    }

	    public void setRefOutlet(String refOutlet) {
	        this.refOutlet = refOutlet;
	    }

	    public String getRefArea() {
	        return refArea;
	    }

	    public void setRefArea(String refArea) {
	        this.refArea = refArea;
	    }

	    public String getCatCode() {
	        return catCode;
	    }

	    public void setCatCode(String catCode) {
	        this.catCode = catCode;
	    }

	    public String getCatValueCode() {
	        return catValueCode;
	    }

	    public void setCatValueCode(String catValueCode) {
	        this.catValueCode = catValueCode;
	    }

	    public String getItemCode() {
	        return itemCode;
	    }

	    public void setItemCode(String itemCode) {
	        this.itemCode = itemCode;
	    }

	    public boolean isChildItems() {
	        return isChildItems;
	    }

	    public void setChildItems(boolean isChildItems) {
	        this.isChildItems = isChildItems;
	    }

	    public boolean isHstock() {
	        return hstock;
	    }

	    public void setHstock(boolean hstock) {
	        this.hstock = hstock;
	    }

	    public String getCatName() {
	        return catName;
	    }

	    public void setCatName(String catName) {
	        this.catName = catName;
	    }

}
