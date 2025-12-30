package objectMapperJackson;

import com.fasterxml.jackson.annotation.JsonFilter;

@JsonFilter("CrateFilter")
public class Crate {
	 private int crateId;
	    private String crateName;
	    private String errorText;

	    // Constructors, getters, and setters
	    public Crate() {}

	    public Crate(int crateId, String crateName, String errorText) {
	        this.crateId = crateId;
	        this.crateName = crateName;
	        this.errorText = errorText;
	    }

	    public int getCrateId() {
	        return crateId;
	    }

	    public void setCrateId(int crateId) {
	        this.crateId = crateId;
	    }

	    public String getCrateName() {
	        return crateName;
	    }

	    public void setCrateName(String crateName) {
	        this.crateName = crateName;
	    }

	    public String getErrorText() {
	        return errorText;
	    }

	    public void setErrorText(String errorText) {
	        this.errorText = errorText;
	    }

}
