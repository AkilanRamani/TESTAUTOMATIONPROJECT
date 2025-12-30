package objectMapperJackson;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonSetter;

public class FilterRequest {
	
	  private String ofilter;
	    private List<String> itemList;
	    private int referenceFilter;

	    // Getter and Setter for ofilter
	    @JsonSetter("ofilter")
	    public void setOfilter(String ofilter) {
	        this.ofilter = ofilter;
	    }

	    public String getOfilter() {
	        return ofilter;
	    }

	    // Getter and Setter for itemList
	    @JsonSetter("itemList")
	    public void setItemList(List<String> itemList) {
	        this.itemList = itemList;
	    }

	    public List<String> getItemList() {
	        return itemList;
	    }

	    // Getter and Setter for referenceFilter
	    @JsonSetter("referenceFilter")
	    public void setReferenceFilter(int referenceFilter) {
	        this.referenceFilter = referenceFilter;
	    }

	    public int getReferenceFilter() {
	        return referenceFilter;
	    }

}
