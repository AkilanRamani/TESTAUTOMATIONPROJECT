package objectMapperJackson;

import com.fasterxml.jackson.annotation.JsonEnumDefaultValue;
import com.fasterxml.jackson.annotation.JsonValue;

public enum ConvBaseName {
	 KG("KG"),
	    LBS("LBS"),
	    @JsonEnumDefaultValue
	    OTHER("OTHER"); // This will be the default value if none match

	    private final String value;

	    ConvBaseName(String value) {
	        this.value = value;
	    }

	    @JsonValue
	    public String getValue() {
	        return value;
	    }
	

}
