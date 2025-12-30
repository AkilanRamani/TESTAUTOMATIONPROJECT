package jsondatareading;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonProperty;

public class Data {
	
	public String getOutlets() {
		return outlets;
	}

	public void setOutlets(String outlets) {
		this.outlets = outlets;
	}

	
	@Override
	public String toString() {
		return "Data [outlets=" + outlets + ", csListItem=" + csListItem + ", parentItemList=" + parentItemList
				+ ", allowLessSp=" + allowLessSp + "]";
	}

	public List<CsListItem> getCsListItem() {
		return csListItem;
	}

	public void setCsListItem(List<CsListItem> csListItem) {
		this.csListItem = csListItem;
	}

	public List<parentItemList> getParentItemList() {
		return parentItemList;
	}

	public void setParentItemList(List<jsondatareading.parentItemList> parentItemList) {
		this.parentItemList = parentItemList;
	}

	public boolean isAllowLessSp() {
		return allowLessSp;
	}

	public void setAllowLessSp(boolean allowLessSp) {
		this.allowLessSp = allowLessSp;
	}

	@JsonProperty("outlets")
    private String outlets;

    @JsonProperty("csListItem")
    private List<CsListItem> csListItem;

    @JsonProperty("parentItemList")
    private List<jsondatareading.parentItemList> parentItemList; // Change Object to actual class if needed

    @JsonProperty("allowLessSp")
    private boolean allowLessSp;
    
    


}
