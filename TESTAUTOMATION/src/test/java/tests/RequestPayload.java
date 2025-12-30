package tests;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonProperty;

public class RequestPayload {
	 @JsonProperty("screenCode")
	    private String screenCode;

	    @JsonProperty("screenName")
	    private String screenName;

	    @JsonProperty("filterMaxHistory")
	    private int filterMaxHistory;

	    @JsonProperty("replaceIfExists")
	    private boolean replaceIfExists;

	    @JsonProperty("filterInfo")
	    private List<FilterInfo> filterInfo;

	    // Getters and setters
	    public String getScreenCode() { return screenCode; }
	    public void setScreenCode(String screenCode) { this.screenCode = screenCode; }

	    public String getScreenName() { return screenName; }
	    public void setScreenName(String screenName) { this.screenName = screenName; }

	    public int getFilterMaxHistory() { return filterMaxHistory; }
	    public void setFilterMaxHistory(int filterMaxHistory) { this.filterMaxHistory = filterMaxHistory; }

	    public boolean isReplaceIfExists() { return replaceIfExists; }
	    public void setReplaceIfExists(boolean replaceIfExists) { this.replaceIfExists = replaceIfExists; }

	    public List<FilterInfo> getFilterInfo() { return filterInfo; }
	    public void setFilterInfo(List<FilterInfo> filterInfo) { this.filterInfo = filterInfo; }
	}

