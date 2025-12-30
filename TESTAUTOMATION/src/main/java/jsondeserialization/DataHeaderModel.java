package jsondeserialization;

import java.util.List;

import jsondataparser.ParentItemList;

public class DataHeaderModel {
	
	@Override
	public String toString() {
		return "DataHeaderModel [outlets=" + outlets + ", csListItem=" + csListItem + ", allowLessSp=" + allowLessSp
				+ ", parentItemList=" + parentItemList + "]";
	}
	public String getOutlets() {
		return outlets;
	}
	public void setOutlets(String outlets) {
		this.outlets = outlets;
	}
	public List<csListItem> getCsListItem() {
		return csListItem;
	}
	public void setCsListItem(List<csListItem> csListItem) {
		this.csListItem = csListItem;
	}
	public String getAllowLessSp() {
		return allowLessSp;
	}
	public void setAllowLessSp(String allowLessSp) {
		this.allowLessSp = allowLessSp;
	}
	public List<ParentItemList> getParentItemList() {
		return parentItemList;
	}
	public void setParentItemList(List<ParentItemList> parentItemList) {
		this.parentItemList = parentItemList;
	}
	public String outlets;
	public List<csListItem> csListItem;
	public String allowLessSp;
	public List<ParentItemList> parentItemList;
 
	
	
	
}
