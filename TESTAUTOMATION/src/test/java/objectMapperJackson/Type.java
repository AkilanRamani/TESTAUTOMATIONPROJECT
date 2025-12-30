package objectMapperJackson;

public enum Type {

	 S("S"),
	    M("M"),
	    L("L");

	    private final String value;

	    Type(String value) {
	        this.value = value;
	    }

	    public String getValue() {
	        return value;
	    }

	    public static Type fromValue(String value) {
	        Type matchedType = null; // Variable to hold the matched type
	        for (Type type : Type.values()) {
	            if (type.value.equals(value)) {
	                matchedType = type; // Store the matched type
	                break; // Exit the loop as we found a match
	            }
	        }
	        // Check if we found a match
	        if (matchedType != null) {
	            return matchedType; // Return the matched type
	        } else {
	            throw new IllegalArgumentException("Unknown value: " + value); // Throw exception if no match found
	        }
	    }
}
