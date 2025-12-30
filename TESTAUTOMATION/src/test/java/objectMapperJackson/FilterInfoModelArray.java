package objectMapperJackson;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonRootName;

@JsonRootName(value = "filterInfo") 
public class FilterInfoModelArray {
	 @JsonProperty("filterValue")
	    private String filterValue;

	    @JsonProperty("filterValueDescription")
	    private String filterValueDescription;

	    @JsonProperty("filterName")
	    private String filterName;

	    @JsonProperty("filterCode")
	    private String filterCode;

	    // Getters and setters
	    public String getFilterValue() {
	        return filterValue;
	    }

	    public void setFilterValue(String filterValue) {
	        this.filterValue = filterValue;
	    }

	    public String getFilterValueDescription() {
	        return filterValueDescription;
	    }

	    public void setFilterValueDescription(String filterValueDescription) {
	        this.filterValueDescription = filterValueDescription;
	    }

	    public String getFilterName() {
	        return filterName;
	    }

	    public void setFilterName(String filterName) {
	        this.filterName = filterName;
	    }

	    public String getFilterCode() {
	        return filterCode;
	    }

	    public void setFilterCode(String filterCode) {
	        this.filterCode = filterCode;
	    }
	
	

}
