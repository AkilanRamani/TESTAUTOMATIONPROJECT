package pojoclasses;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonProperty;

import POJOCLASS.ItemModel;

public class Root {
	
	  @Override
	public String toString() {
		return "Root [priceLevelDtl=" + priceLevelDtl + ", priceLevelCode=" + priceLevelCode + ", priceLevelType="
				+ priceLevelType + ", newPriceList=" + newPriceList + ", deletePriceList=" + deletePriceList
				+ ", changePriceList=" + changePriceList + "]";
	}
	public Root(String string, List<ItemModel> list) {
		super();
	}
	public Root(List<PriceLevelDtl> priceLevelDtl, String priceLevelCode, String priceLevelType,
			List<Object> newPriceList, List<Object> deletePriceList, List<Object> changePriceList) {
		super();
		this.priceLevelDtl = priceLevelDtl;
		this.priceLevelCode = priceLevelCode;
		this.priceLevelType = priceLevelType;
		this.newPriceList = newPriceList;
		this.deletePriceList = deletePriceList;
		this.changePriceList = changePriceList;
	}
	@JsonProperty("priceleveldtl")
	    private List<PriceLevelDtl> priceLevelDtl;

	    @JsonProperty("priceLevelCode")
	    private String priceLevelCode;

	    @JsonProperty("priceLevelType")
	    private String priceLevelType;

	    @JsonProperty("newPriceList")
	    private List<Object> newPriceList;  // Assuming it’s a list of objects

	    @JsonProperty("deletePriceList")
	    private List<Object> deletePriceList;  // Assuming it’s a list of objects

	    @JsonProperty("changePriceList")
	    private List<Object> changePriceList;  // Assuming it’s a list of objects

	    // Getters and Setters
	    public List<PriceLevelDtl> getPriceLevelDtl() { return priceLevelDtl; }
	    public void setPriceLevelDtl(List<PriceLevelDtl> priceLevelDtl) { this.priceLevelDtl = priceLevelDtl; }

	    public String getPriceLevelCode() { return priceLevelCode; }
	    public void setPriceLevelCode(String priceLevelCode) { this.priceLevelCode = priceLevelCode; }

	    public String getPriceLevelType() { return priceLevelType; }
	    public void setPriceLevelType(String priceLevelType) { this.priceLevelType = priceLevelType; }

	    public List<Object> getNewPriceList() { return newPriceList; }
	    public void setNewPriceList(List<Object> newPriceList) { this.newPriceList = newPriceList; }

	    public List<Object> getDeletePriceList() { return deletePriceList; }
	    public void setDeletePriceList(List<Object> deletePriceList) { this.deletePriceList = deletePriceList; }

	    public List<Object> getChangePriceList() { return changePriceList; }
	    public void setChangePriceList(List<Object> changePriceList) { this.changePriceList = changePriceList; }

}
