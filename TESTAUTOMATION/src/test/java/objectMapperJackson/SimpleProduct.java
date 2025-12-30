package objectMapperJackson;

import com.fasterxml.jackson.annotation.JsonProperty;

public class SimpleProduct extends ProductModel {
	
	
	    @JsonProperty("bulkType")
	    private String bulkType;

	    @JsonProperty("spBasedOn")
	    private String spBasedOn;

	    @JsonProperty("applyFor")
	    private String applyFor;
	    
	    @JsonProperty("isChildItems")
	    private String isChildItems;

	 
	    @JsonProperty("catName")
	    private String catName;
	    
	    @JsonProperty("catValueCode")
	    private String catValueCode;
	    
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

		public String getIsChildItems() {
			return isChildItems;
		}

		public void setIsChildItems(String isChildItems) {
			this.isChildItems = isChildItems;
		}

		public String getCatName() {
			return catName;
		}

		public void setCatName(String catName) {
			this.catName = catName;
		}

		public String getCatValueCode() {
			return catValueCode;
		}

		public void setCatValueCode(String catValueCode) {
			this.catValueCode = catValueCode;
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

		public String getHstock() {
			return hstock;
		}

		public void setHstock(String hstock) {
			this.hstock = hstock;
		}

		@JsonProperty("refOutlet")
	    private String refOutlet;

	    @JsonProperty("refArea")
	    private String refArea;


	    @JsonProperty("catCode")
	    private String catCode;

	    @JsonProperty("hstock")
	    private String hstock;
	    
	    
	    

}
