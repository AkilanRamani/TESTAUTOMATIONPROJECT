package tests;

import com.fasterxml.jackson.annotation.JsonProperty;

public class FilterInfo {
	
	 @JsonProperty("filterValue")
	    private Object filterValue; // Can be a single value or a list

	    @JsonProperty("filterValueDescription")
	    private Object filterValueDescription; // Can be a single value or a list

	    @JsonProperty("filterName")
	    private String filterName;

	    @JsonProperty("filterCode")
	    private String filterCode;

	    // Getters and setters
	    public Object getFilterValue() { return filterValue; }
	    public void setFilterValue(Object filterValue) { this.filterValue = filterValue; }

	    public Object getFilterValueDescription() { return filterValueDescription; }
	    public void setFilterValueDescription(Object filterValueDescription) { this.filterValueDescription = filterValueDescription; }

	    public String getFilterName() { return filterName; }
	    public void setFilterName(String filterName) { this.filterName = filterName; }

	    public String getFilterCode() { return filterCode; }
	    public void setFilterCode(String filterCode) { this.filterCode = filterCode; }

}
