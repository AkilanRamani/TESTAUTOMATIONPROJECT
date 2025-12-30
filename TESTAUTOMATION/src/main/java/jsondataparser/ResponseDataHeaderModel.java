package jsondataparser;

import java.util.List;



//@JsonIgnoreProperties(ignoreUnknown = true) 

public class ResponseDataHeaderModel {
	
	
	
	@Override
	public String toString() {
		return "ResponseDataHeaderModel [outlets=" + outlets + ", allowLessSp=" + allowLessSp + ", parentItemList="
				+ parentItemList + "]";
	}
	public String getOutlets() {
		return outlets;
	}
	public void setOutlets(String outlets) {
		this.outlets = outlets;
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
	public ResponseDataHeaderModel( String outlets, String allowLessSp,
			List<ParentItemList> parentItemList) {
	
		
		this.outlets = outlets;
		this.allowLessSp = allowLessSp;
		this.parentItemList = parentItemList;
	}
	
	private String outlets;
	private String allowLessSp;
	List<ParentItemList> parentItemList;

}
