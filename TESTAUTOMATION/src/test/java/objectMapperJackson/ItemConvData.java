package objectMapperJackson;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonProperty;

public class ItemConvData {
	 private String slNo;
	    private String baseQty;
	    private String uomCode;
	    private String convQty;
	    private String convUOM;
	    private String convUnit;
	    private String uomPrice;
	    private String uomTypeCode;
	    private String allowedUom;
	    private String isApplicableOnline;
	    private String symbol;
	    private String convType;
	    private String divQty;

	    @JsonCreator
	    public ItemConvData(@JsonProperty("slNo") String slNo,
	                        @JsonProperty("baseQty") String baseQty,
	                        @JsonProperty("uomCode") String uomCode,
	                        @JsonProperty("convQty") String convQty,
	                        @JsonProperty("convUOM") String convUOM,
	                        @JsonProperty("convUnit") String convUnit,
	                        @JsonProperty("uomPrice") String uomPrice,
	                        @JsonProperty("uomTypeCode") String uomTypeCode,
	                        @JsonProperty("allowedUom") String allowedUom,
	                        @JsonProperty("isApplicableOnline") String isApplicableOnline,
	                        @JsonProperty("symbol") String symbol,
	                        @JsonProperty("convType") String convType,
	                        @JsonProperty("divQty") String divQty) {
	        this.slNo = slNo;
	        this.baseQty = baseQty;
	        this.uomCode = uomCode;
	        this.convQty = convQty;
	        this.convUOM = convUOM;
	        this.convUnit = convUnit;
	        this.uomPrice = uomPrice;
	        this.uomTypeCode = uomTypeCode;
	        this.allowedUom = allowedUom;
	        this.isApplicableOnline = isApplicableOnline;
	        this.symbol = symbol;
	        this.convType = convType;
	        this.divQty = divQty;
	    }

	    // Getters and Setters
	    public String getSlNo() {
	        return slNo;
	    }

	    public void setSlNo(String slNo) {
	        this.slNo = slNo;
	    }

	    public String getBaseQty() {
	        return baseQty;
	    }

	    public void setBaseQty(String baseQty) {
	        this.baseQty = baseQty;
	    }

	    public String getUomCode() {
	        return uomCode;
	    }

	    public void setUomCode(String uomCode) {
	        this.uomCode = uomCode;
	    }

	    public String getConvQty() {
	        return convQty;
	    }

	    public void setConvQty(String convQty) {
	        this.convQty = convQty;
	    }

	    public String getConvUOM() {
	        return convUOM;
	    }

	    public void setConvUOM(String convUOM) {
	        this.convUOM = convUOM;
	    }

	    public String getConvUnit() {
	        return convUnit;
	    }

	    public void setConvUnit(String convUnit) {
	        this.convUnit = convUnit;
	    }

	    public String getUomPrice() {
	        return uomPrice;
	    }

	    public void setUomPrice(String uomPrice) {
	        this.uomPrice = uomPrice;
	    }

	    public String getUomTypeCode() {
	        return uomTypeCode;
	    }

	    public void setUomTypeCode(String uomTypeCode) {
	        this.uomTypeCode = uomTypeCode;
	    }

	    public String getAllowedUom() {
	        return allowedUom;
	    }

	    public void setAllowedUom(String allowedUom) {
	        this.allowedUom = allowedUom;
	    }

	    public String getIsApplicableOnline() {
	        return isApplicableOnline;
	    }

	    public void setIsApplicableOnline(String isApplicableOnline) {
	        this.isApplicableOnline = isApplicableOnline;
	    }

	    public String getSymbol() {
	        return symbol;
	    }

	    public void setSymbol(String symbol) {
	        this.symbol = symbol;
	    }

	    public String getConvType() {
	        return convType;
	    }

	    public void setConvType(String convType) {
	        this.convType = convType;
	    }

	    public String getDivQty() {
	        return divQty;
	    }

	    public void setDivQty(String divQty) {
	        this.divQty = divQty;
	    }

}
