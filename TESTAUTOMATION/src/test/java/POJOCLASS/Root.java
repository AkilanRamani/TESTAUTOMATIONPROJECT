package POJOCLASS;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonProperty;

public class Root {
	@Override
	public String toString() {
		return "Root [distCode=" + distCode + ", itemModelList=" + itemModelList + "]";
	}

	@JsonProperty("distCode")
    private String distCode;

    @JsonProperty("itemModelList")
    private List<ItemModel> itemModelList;

    // Constructor
    public Root(String distCode, List<ItemModel> itemModelList) {
        this.distCode = distCode;
        this.itemModelList = itemModelList;
    }

    // Getters and Setters
    public String getDistCode() {
        return distCode;
    }

    public void setDistCode(String distCode) {
        this.distCode = distCode;
    }

    public List<ItemModel> getItemModelList() {
        return itemModelList;
    }

    public void setItemModelList(List<ItemModel> itemModelList) {
        this.itemModelList = itemModelList;
    }
}
