package objectMapperJackson;

import com.fasterxml.jackson.annotation.JsonFilter;

@JsonFilter("AllFieldsFilter")
public class ProductModelDataCon {
	   public String productType;
	    public String type;
	    public String base;
	    public String groupCode;
	    public String bulkType;
	    public String bulkCode;
	    public String bulkSp;
	    public String spBasedOn;
	    public String applyFor;
	    public String refOutlet;
	    public String refArea;
	    public String catCode;
	    public String catValueCode;
	    public String itemCode;
	    public String isChildItems;
	    public String hstock;
	    public String catName;

	    // Constructor
	    public ProductModelDataCon(String productType, String type, String base, String groupCode, String bulkType, String bulkCode, String bulkSp, String spBasedOn, String applyFor, String refOutlet, String refArea, String catCode, String catValueCode, String itemCode, String isChildItems, String hstock, String catName) {
	        this.productType = productType;
	        this.type = type;
	        this.base = base;
	        this.groupCode = groupCode;
	        this.bulkType = bulkType;
	        this.bulkCode = bulkCode;
	        this.bulkSp = bulkSp;
	        this.spBasedOn = spBasedOn;
	        this.applyFor = applyFor;
	        this.refOutlet = refOutlet;
	        this.refArea = refArea;
	        this.catCode = catCode;
	        this.catValueCode = catValueCode;
	        this.itemCode = itemCode;
	        this.isChildItems = isChildItems;
	        this.hstock = hstock;
	        this.catName = catName;
	    }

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

		public String getBulkCode() {
			return bulkCode;
		}

		public void setBulkCode(String bulkCode) {
			this.bulkCode = bulkCode;
		}

		public String getBulkSp() {
			return bulkSp;
		}

		public void setBulkSp(String bulkSp) {
			this.bulkSp = bulkSp;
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

		public String getIsChildItems() {
			return isChildItems;
		}

		public void setIsChildItems(String isChildItems) {
			this.isChildItems = isChildItems;
		}

		public String getHstock() {
			return hstock;
		}

		public void setHstock(String hstock) {
			this.hstock = hstock;
		}

		public String getCatName() {
			return catName;
		}

		public void setCatName(String catName) {
			this.catName = catName;
		}

}
