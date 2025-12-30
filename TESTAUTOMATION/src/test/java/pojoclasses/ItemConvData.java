package pojoclasses;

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

	    // Getters and setters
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

	    // toString method for debugging
	    @Override
	    public String toString() {
	        return "ItemConvData{" +
	                "slNo='" + slNo + '\'' +
	                ", baseQty='" + baseQty + '\'' +
	                ", uomCode='" + uomCode + '\'' +
	                ", convQty='" + convQty + '\'' +
	                ", convUOM='" + convUOM + '\'' +
	                ", convUnit='" + convUnit + '\'' +
	                ", uomPrice='" + uomPrice + '\'' +
	                ", uomTypeCode='" + uomTypeCode + '\'' +
	                ", allowedUom='" + allowedUom + '\'' +
	                ", isApplicableOnline='" + isApplicableOnline + '\'' +
	                ", symbol='" + symbol + '\'' +
	                ", convType='" + convType + '\'' +
	                ", divQty='" + divQty + '\'' +
	                '}';
	    }

}
