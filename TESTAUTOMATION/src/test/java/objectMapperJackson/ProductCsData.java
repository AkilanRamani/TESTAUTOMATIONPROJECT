package objectMapperJackson;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonProperty;

public class ProductCsData {
	 private ProductType productType;
	    private Type type;
	    private String base;
	    private String groupCode;
	    private String bulkType;
	    private String bulkCode;
	    private String bulkSp;
	    private String spBasedOn;
	    private String applyFor;
	    private String refOutlet;
	    private String refArea;
	    private String catCode;
	    private String catValueCode;
	    private String itemCode;
	    private boolean isChildItems;
	    private boolean hstock;
	    private String catName;

	    @JsonCreator
	    public ProductCsData(@JsonProperty("productType") String productType,
	                   @JsonProperty("type") String type,
	                   @JsonProperty("base") String base,
	                   @JsonProperty("groupCode") String groupCode,
	                   @JsonProperty("bulkType") String bulkType,
	                   @JsonProperty("bulkCode") String bulkCode,
	                   @JsonProperty("bulkSp") String bulkSp,
	                   @JsonProperty("spBasedOn") String spBasedOn,
	                   @JsonProperty("applyFor") String applyFor,
	                   @JsonProperty("refOutlet") String refOutlet,
	                   @JsonProperty("refArea") String refArea,
	                   @JsonProperty("catCode") String catCode,
	                   @JsonProperty("catValueCode") String catValueCode,
	                   @JsonProperty("itemCode") String itemCode,
	                   @JsonProperty("isChildItems") String isChildItems,
	                   @JsonProperty("hstock") String hstock,
	                   @JsonProperty("catName") String catName) {
	        this.productType = ProductType.fromValue(productType);
	        this.type = Type.fromValue(type);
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
	        this.isChildItems = Boolean.parseBoolean(isChildItems);
	        this.hstock = Boolean.parseBoolean(hstock);
	        this.catName = catName;
	    }

		public ProductType getProductType() {
			return productType;
		}

		public void setProductType(ProductType productType) {
			this.productType = productType;
		}

		public Type getType() {
			return type;
		}

		public void setType(Type type) {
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

		@Override
		public String toString() {
			return "ProductCsData [productType=" + productType.getValue()  + ", type=" + type + ", base=" + base + ", groupCode="
					+ groupCode + ", bulkType=" + bulkType + ", bulkCode=" + bulkCode + ", bulkSp=" + bulkSp
					+ ", spBasedOn=" + spBasedOn + ", applyFor=" + applyFor + ", refOutlet=" + refOutlet + ", refArea="
					+ refArea + ", catCode=" + catCode + ", catValueCode=" + catValueCode + ", itemCode=" + itemCode
					+ ", isChildItems=" + isChildItems + ", hstock=" + hstock + ", catName=" + catName + "]";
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
