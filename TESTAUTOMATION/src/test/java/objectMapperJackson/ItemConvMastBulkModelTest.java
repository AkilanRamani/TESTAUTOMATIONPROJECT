package objectMapperJackson;

import com.fasterxml.jackson.annotation.JsonProperty;

public class ItemConvMastBulkModelTest {

	 private int outletId;
	    private int referenceOutletId;
	    private String outletName;
	    private String itemName;
	    private String itemCode;

	    @JsonProperty("convBaseName")
	    private ConvBaseName convBaseName;

	    private String convCode;
	    private double uomPrice;
	    private double uomOnlinePrice;

	    public int getOutletId() {
	        return outletId;
	    }

	    @JsonProperty("outletId")
	    public void setOutletId(int outletId) {
	        this.outletId = outletId;
	    }

	    public int getReferenceOutletId() {
	        return referenceOutletId;
	    }

	    @JsonProperty("referenceOutletId")
	    public void setReferenceOutletId(int referenceOutletId) {
	        this.referenceOutletId = referenceOutletId;
	    }

	    public String getOutletName() {
	        return outletName;
	    }

	    @JsonProperty("outletName")
	    public void setOutletName(String outletName) {
	        this.outletName = outletName;
	    }

	    public String getItemName() {
	        return itemName;
	    }

	    @JsonProperty("itemName")
	    public void setItemName(String itemName) {
	        this.itemName = itemName;
	    }

	    public String getItemCode() {
	        return itemCode;
	    }

	    @JsonProperty("itemCode")
	    public void setItemCode(String itemCode) {
	        this.itemCode = itemCode;
	    }

	    public ConvBaseName getConvBaseName() {
	        return convBaseName;
	    }

	    @JsonProperty("convBaseName")
	    public void setConvBaseName(ConvBaseName convBaseName) {
	        this.convBaseName = convBaseName;
	    }

	    public String getConvCode() {
	        return convCode;
	    }

	    @JsonProperty("convCode")
	    public void setConvCode(String convCode) {
	        this.convCode = convCode;
	    }

	    public double getUomPrice() {
	        return uomPrice;
	    }

	    @JsonProperty("uomPrice")
	    public void setUomPrice(double uomPrice) {
	        this.uomPrice = uomPrice;
	    }

	    public double getUomOnlinePrice() {
	        return uomOnlinePrice;
	    }

	    @JsonProperty("uomOnlinePrice")
	    public void setUomOnlinePrice(double uomOnlinePrice) {
	        this.uomOnlinePrice = uomOnlinePrice;
	    }
}

