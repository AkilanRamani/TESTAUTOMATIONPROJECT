package objectMapperJackson;

import java.util.HashMap;
import java.util.Map;

import com.fasterxml.jackson.annotation.JsonAnyGetter;
import com.fasterxml.jackson.annotation.JsonGetter;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonPropertyOrder;

@JsonPropertyOrder({"defaultOfferOn", "defaultOfferCondition", "defaultOfferValueFrom", 
    "defaultOfferValueTo", "defaultOfferValue", "defaultOfferApplyTo", 
    "defaultOfferApplyToValue", "batchWiseOffer", "itemUomWiseOffer", 
    "distributorId", "allItems"}) 
public class OfferRequest {
	@JsonProperty("defaultOfferOn")
    private String defaultOfferOn;

    @JsonProperty("defaultOfferCondition")
    private String defaultOfferCondition;

    // Map to hold additional dynamic properties
    private Map<String, Object> additionalProperties = new HashMap<>();

    // Constructor for selected fields
    public OfferRequest(String defaultOfferOn, String defaultOfferCondition) {
        this.defaultOfferOn = defaultOfferOn;
        this.defaultOfferCondition = defaultOfferCondition;
    }

    // Getter for defaultOfferOn
    @JsonGetter("defaultOfferOn")
    public String getDefaultOfferOn() {
        return defaultOfferOn;
    }

    // Getter for defaultOfferCondition
    @JsonGetter("defaultOfferCondition")
    public String getDefaultOfferCondition() {
        return defaultOfferCondition;
    }

    // Method to add additional properties to the map
    public void addAdditionalProperty(String name, Object value) {
        this.additionalProperties.put(name, value);
    }

    // Getter to return additional properties as a Map
    @JsonAnyGetter
    public Map<String, Object> getAdditionalProperties() {
        return additionalProperties;
    }
	

}
