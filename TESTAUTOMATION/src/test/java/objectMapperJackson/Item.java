package objectMapperJackson;

import java.util.HashMap;
import java.util.Map;

import com.fasterxml.jackson.annotation.JsonAnySetter;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;

@JsonSerialize(using = ItemSerializer.class)
public class Item {

	private String itemName;
    private int itemCode;

    // A map to store dynamic fields
    private Map<String, Object> properties = new HashMap<>();

    // @JsonAnySetter to dynamically add fields
    @JsonAnySetter
    public void setProperty(String key, Object value) {
        switch (key) {
            case "itemName":
                this.itemName = (String) value;
                break;
            case "itemCode":
                this.itemCode = (Integer) value;
                break;
            default:
                properties.put(key, value);
                break;
        }
    }

    // Getters for specific fields
    public String getItemName() {
        return itemName;
    }

    public int getItemCode() {
        return itemCode;
    }

    // Getter for dynamic properties
    public Map<String, Object> getProperties() {
        return properties;
    }
}
