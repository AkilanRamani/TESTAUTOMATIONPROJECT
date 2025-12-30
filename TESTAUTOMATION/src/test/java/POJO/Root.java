package POJO;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonProperty;

public class Root {
	
	 @Override
	public String toString() {
		return "Root [priceleveldtl=" + priceleveldtl + ", priceLevelCode=" + priceLevelCode + ", priceLevelType="
				+ priceLevelType + ", newPriceList=" + newPriceList + ", deletePriceList=" + deletePriceList
				+ ", changePriceList=" + changePriceList + "]";
	}

	public Root() {
		super();
	}

	public Root(List<PriceLevelDtl> priceleveldtl, String priceLevelCode, String priceLevelType,
			List<Object> newPriceList, List<Object> deletePriceList, List<Object> changePriceList) {
		super();
		this.priceleveldtl = priceleveldtl;
		this.priceLevelCode = priceLevelCode;
		this.priceLevelType = priceLevelType;
		this.newPriceList = newPriceList;
		this.deletePriceList = deletePriceList;
		this.changePriceList = changePriceList;
	}

	@JsonProperty("priceleveldtl")
	    private List<PriceLevelDtl> priceleveldtl;

	    @JsonProperty("priceLevelCode")
	    private String priceLevelCode;

	    @JsonProperty("priceLevelType")
	    private String priceLevelType;

	    @JsonProperty("newPriceList")
	    private List<Object> newPriceList; // Assuming the list contains objects

	    @JsonProperty("deletePriceList")
	    private List<Object> deletePriceList; // Assuming the list contains objects

	    @JsonProperty("changePriceList")
	    private List<Object> changePriceList; // Assuming the list contains objects

	    // Getters and Setters

	    public List<PriceLevelDtl> getPriceleveldtl() {
	        return priceleveldtl;
	    }

	    public void setPriceleveldtl(List<PriceLevelDtl> priceleveldtl) {
	        this.priceleveldtl = priceleveldtl;
	    }

	    public String getPriceLevelCode() {
	        return priceLevelCode;
	    }

	    public void setPriceLevelCode(String priceLevelCode) {
	        this.priceLevelCode = priceLevelCode;
	    }

	    public String getPriceLevelType() {
	        return priceLevelType;
	    }

	    public void setPriceLevelType(String priceLevelType) {
	        this.priceLevelType = priceLevelType;
	    }

	    public List<Object> getNewPriceList() {
	        return newPriceList;
	    }

	    public void setNewPriceList(List<Object> newPriceList) {
	        this.newPriceList = newPriceList;
	    }

	    public List<Object> getDeletePriceList() {
	        return deletePriceList;
	    }

	    public void setDeletePriceList(List<Object> deletePriceList) {
	        this.deletePriceList = deletePriceList;
	    }

	    public List<Object> getChangePriceList() {
	        return changePriceList;
	    }

	    public void setChangePriceList(List<Object> changePriceList) {
	        this.changePriceList = changePriceList;
	    }

}
