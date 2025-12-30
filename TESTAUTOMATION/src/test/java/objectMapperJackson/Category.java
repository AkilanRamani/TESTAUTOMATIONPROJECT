package objectMapperJackson;

import java.util.HashMap;
import java.util.Map;

import com.fasterxml.jackson.annotation.JsonAnySetter;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;

@JsonSerialize(using = CategorySerializer.class)
public class Category {

	private Map<String, Object> properties = new HashMap<>();

    // @JsonAnySetter to dynamically add fields
    @JsonAnySetter
    public void setAdditionalProperty(String key, Object value) {
        switch (key) {
            case "categoryListValues":
                properties.put(key, value);
                break;
            case "itemList":
                properties.put(key, value);
                break;
            case "conversionList":
                properties.put(key, value);
                break;
            default:
                properties.put(key, value);
                break;
        }
    }

    // Getter for dynamic properties
    public Map<String, Object> getProperties() {
        return properties;
    }
}
