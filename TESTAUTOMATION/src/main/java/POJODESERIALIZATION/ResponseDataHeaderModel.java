package POJODESERIALIZATION;

import java.util.List;

public class ResponseDataHeaderModel {

	
	@Override
	public String toString() {
		return "ResponseDataHeaderModel [outlets=" + outlets + ", allowLessSp=" + allowLessSp + ", parentItemList="
				+ parentItemList + ", csListItem=" + csListItem + "]";
	}
	public String getOutlets() {
		return outlets;
	}
	public ResponseDataHeaderModel(String outlets, String allowLessSp, List<ParentListItem> parentItemList,
			List<CsListItemModelArray> csListItem) {
		super();
		this.outlets = outlets;
		this.allowLessSp = allowLessSp;
		this.parentItemList = parentItemList;
		this.csListItem = csListItem;
	}
	public void setOutlets(String outlets) {
		this.outlets = outlets;
	}
	public ResponseDataHeaderModel() {
		super();
	}
	public String getAllowLessSp() {
		return allowLessSp;
	}
	public void setAllowLessSp(String allowLessSp) {
		this.allowLessSp = allowLessSp;
	}
	public List<ParentListItem> getParentItemList() {
		return parentItemList;
	}
	public void setParentItemList(List<ParentListItem> parentItemList) {
		this.parentItemList = parentItemList;
	}
	public List<CsListItemModelArray> getCsListItem() {
		return csListItem;
	}
	public void setCsListItem(List<CsListItemModelArray> csListItem) {
		this.csListItem = csListItem;
	}
	private String outlets;
	private String allowLessSp;
	List<ParentListItem> parentItemList;
	List<CsListItemModelArray> csListItem;
	
}
