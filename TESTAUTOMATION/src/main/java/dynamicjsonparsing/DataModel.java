package dynamicjsonparsing;

import java.util.List;

public class DataModel {

    private String outlets;
    private List<CsListItems> csListItem;
    private List<Object> parentItemList; // Assuming this can be of any type, using Object
    private boolean allowLessSp;

    // Getter and Setter methods
    public String getOutlets() {
        return outlets;
    }

    public void setOutlets(String outlets) {
        this.outlets = outlets;
    }

    public List<CsListItems> getCsListItem() {
        return csListItem;
    }

    public void setCsListItem(List<CsListItems> csListItem) {
        this.csListItem = csListItem;
    }

    public List<Object> getParentItemList() {
        return parentItemList;
    }

    public void setParentItemList(List<Object> parentItemList) {
        this.parentItemList = parentItemList;
    }

    public boolean isAllowLessSp() {
        return allowLessSp;
    }

    public void setAllowLessSp(boolean allowLessSp) {
        this.allowLessSp = allowLessSp;
    }

}
