package objectMapperJackson;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonProperty;



public class ItemData {

	  private String itemName;
	    private String itemCode;
	    private String isMapped;
	    private List<ItemConvData> itemConvData;

	    @JsonCreator
	    public ItemData(@JsonProperty("itemName") String itemName,
	                    @JsonProperty("itemCode") String itemCode,
	                    @JsonProperty("isMapped") String isMapped,
	                    @JsonProperty("itemConvData") List<objectMapperJackson.ItemConvData> itemConvDataList) {
	        this.itemName = itemName;
	        this.itemCode = itemCode;
	        this.isMapped = isMapped;
	        this.itemConvData = itemConvDataList;
	    }

	    // Getters and Setters
	    public String getItemName() {
	        return itemName;
	    }

	    public void setItemName(String itemName) {
	        this.itemName = itemName;
	    }

	    public String getItemCode() {
	        return itemCode;
	    }

	    public void setItemCode(String itemCode) {
	        this.itemCode = itemCode;
	    }

	    public String getIsMapped() {
	        return isMapped;
	    }

	    public void setIsMapped(String isMapped) {
	        this.isMapped = isMapped;
	    }

	    public List<ItemConvData> getItemConvData() {
	        return itemConvData;
	    }

	    public void setItemConvData(List<ItemConvData> itemConvData) {
	        this.itemConvData = itemConvData;
	    }
}
