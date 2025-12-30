package pojoclasses;

import com.fasterxml.jackson.annotation.JsonProperty;

public class PriceLevelDtl {
	 @Override
	public String toString() {
		return "PriceLevelDtl [baseLatMrp=" + baseLatMrp + ", baseLatPur=" + baseLatPur + ", baseLatSelling="
				+ baseLatSelling + ", basedOn=" + basedOn + ", convCode=" + convCode + ", convFactor=" + convFactor
				+ ", convType=" + convType + ", isAlreadyPresent=" + isAlreadyPresent + ", itemCategory=" + itemCategory
				+ ", itemCode=" + itemCode + ", landingCost=" + landingCost + ", landingCostWot=" + landingCostWot
				+ ", markOption=" + markOption + ", oldConvCode=" + oldConvCode + ", priceLevel=" + priceLevel
				+ ", roundOffOption=" + roundOffOption + ", roundOffValue=" + roundOffValue + ", value=" + value
				+ ", selling=" + selling + "]";
	}
	public PriceLevelDtl() {
		super();
	}
	public PriceLevelDtl(int baseLatMrp, int baseLatPur, int baseLatSelling, String basedOn, int convCode,
			int convFactor, String convType, String isAlreadyPresent, String itemCategory, String itemCode,
			int landingCost, int landingCostWot, String markOption, int oldConvCode, String priceLevel,
			String roundOffOption, String roundOffValue, int value, int selling) {
		super();
		this.baseLatMrp = baseLatMrp;
		this.baseLatPur = baseLatPur;
		this.baseLatSelling = baseLatSelling;
		this.basedOn = basedOn;
		this.convCode = convCode;
		this.convFactor = convFactor;
		this.convType = convType;
		this.isAlreadyPresent = isAlreadyPresent;
		this.itemCategory = itemCategory;
		this.itemCode = itemCode;
		this.landingCost = landingCost;
		this.landingCostWot = landingCostWot;
		this.markOption = markOption;
		this.oldConvCode = oldConvCode;
		this.priceLevel = priceLevel;
		this.roundOffOption = roundOffOption;
		this.roundOffValue = roundOffValue;
		this.value = value;
		this.selling = selling;
	}
	@JsonProperty("baseLatMrp")
	    private int baseLatMrp;

	    @JsonProperty("baseLatPur")
	    private int baseLatPur;

	    @JsonProperty("baseLatSelling")
	    private int baseLatSelling;

	    @JsonProperty("basedOn")
	    private String basedOn;

	    @JsonProperty("convCode")
	    private int convCode;

	    @JsonProperty("convFactor")
	    private int convFactor;

	    @JsonProperty("convType")
	    private String convType;

	    @JsonProperty("isAlreadyPresent")
	    private String isAlreadyPresent;

	    @JsonProperty("itemCategory")
	    private String itemCategory;

	    @JsonProperty("itemCode")
	    private String itemCode;

	    @JsonProperty("landingCost")
	    private int landingCost;

	    @JsonProperty("landingCostWot")
	    private int landingCostWot;

	    @JsonProperty("markOption")
	    private String markOption;

	    @JsonProperty("oldConvCode")
	    private int oldConvCode;

	    @JsonProperty("priceLevel")
	    private String priceLevel;

	    @JsonProperty("roundOffOption")
	    private String roundOffOption;

	    @JsonProperty("roundOffValue")
	    private String roundOffValue;

	    @JsonProperty("value")
	    private int value;

	    @JsonProperty("selling")
	    private int selling;

	    // Getters and Setters
	    public int getBaseLatMrp() { return baseLatMrp; }
	    public void setBaseLatMrp(int baseLatMrp) { this.baseLatMrp = baseLatMrp; }

	    public int getBaseLatPur() { return baseLatPur; }
	    public void setBaseLatPur(int baseLatPur) { this.baseLatPur = baseLatPur; }

	    public int getBaseLatSelling() { return baseLatSelling; }
	    public void setBaseLatSelling(int baseLatSelling) { this.baseLatSelling = baseLatSelling; }

	    public String getBasedOn() { return basedOn; }
	    public void setBasedOn(String basedOn) { this.basedOn = basedOn; }

	    public int getConvCode() { return convCode; }
	    public void setConvCode(int convCode) { this.convCode = convCode; }

	    public int getConvFactor() { return convFactor; }
	    public void setConvFactor(int convFactor) { this.convFactor = convFactor; }

	    public String getConvType() { return convType; }
	    public void setConvType(String convType) { this.convType = convType; }

	    public String getIsAlreadyPresent() { return isAlreadyPresent; }
	    public void setIsAlreadyPresent(String isAlreadyPresent) { this.isAlreadyPresent = isAlreadyPresent; }

	    public String getItemCategory() { return itemCategory; }
	    public void setItemCategory(String itemCategory) { this.itemCategory = itemCategory; }

	    public String getItemCode() { return itemCode; }
	    public void setItemCode(String itemCode) { this.itemCode = itemCode; }

	    public int getLandingCost() { return landingCost; }
	    public void setLandingCost(int landingCost) { this.landingCost = landingCost; }

	    public int getLandingCostWot() { return landingCostWot; }
	    public void setLandingCostWot(int landingCostWot) { this.landingCostWot = landingCostWot; }

	    public String getMarkOption() { return markOption; }
	    public void setMarkOption(String markOption) { this.markOption = markOption; }

	    public int getOldConvCode() { return oldConvCode; }
	    public void setOldConvCode(int oldConvCode) { this.oldConvCode = oldConvCode; }

	    public String getPriceLevel() { return priceLevel; }
	    public void setPriceLevel(String priceLevel) { this.priceLevel = priceLevel; }

	    public String getRoundOffOption() { return roundOffOption; }
	    public void setRoundOffOption(String roundOffOption) { this.roundOffOption = roundOffOption; }

	    public String getRoundOffValue() { return roundOffValue; }
	    public void setRoundOffValue(String roundOffValue) { this.roundOffValue = roundOffValue; }

	    public int getValue() { return value; }
	    public void setValue(int value) { this.value = value; }

	    public int getSelling() { return selling; }
	    public void setSelling(int selling) { this.selling = selling; }
	}

	
