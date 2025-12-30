package objectMapperJackson;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

public enum ProductType {
	TYPE1("1"),
    TYPE2("2"),
    TYPE3("3");

    private final String value;

    // Constructor
    ProductType(String value) {
        this.value = value;
    }

    @JsonValue
    public String getValue() {
        return value;
    }

    @JsonCreator
    // Static method for deserialization
    public static ProductType fromValue(String value) {
        ProductType matchType = null;  // Initialize a variable to store the match
        for (ProductType type : ProductType.values()) {
        	System.out.println(type);
            if (type.value.equals(value)) {
            	System.out.println(type.value);
                matchType = type;  // Store the matching enum constant
                System.out.println(matchType);
                break;  // Exit the loop as soon as a match is found
            }
        }
        if (matchType != null) {
            return matchType; // Return the matched type
        } else {
            throw new IllegalArgumentException("Unknown value: " + value); // Throw exception if no match found
        }
    }

}
