package objectMapperJackson;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonProperty;

public class ItemRequest {
	
	private List<ItemData> itemData;
    private String processtype;
    private String sender;

    @JsonCreator
    public ItemRequest(@JsonProperty("itemData") List<ItemData> itemData,
                       @JsonProperty("processtype") String processtype,
                       @JsonProperty("sender") String sender) {
        this.itemData = itemData;
        this.processtype = processtype;
        this.sender = sender;
    }

    // Getters and Setters
    public List<ItemData> getItemData() {
        return itemData;
    }

    public void setItemData(List<ItemData> itemData) {
        this.itemData = itemData;
    }

    public String getProcesstype() {
        return processtype;
    }

    public void setProcesstype(String processtype) {
        this.processtype = processtype;
    }

    public String getSender() {
        return sender;
    }

    public void setSender(String sender) {
        this.sender = sender;
    }

}
