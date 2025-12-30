package objectMapperJackson;

import java.util.List;

public class RequestPayload {
	
	private String screenCode;
    private String screenName;
    private int filterMaxHistory;
    private boolean replaceIfExists;
    private List<FilterInfo> filterInfo;
	public String getScreenCode() {
		return screenCode;
	}
	public void setScreenCode(String screenCode) {
		this.screenCode = screenCode;
	}
	public String getScreenName() {
		return screenName;
	}
	public void setScreenName(String screenName) {
		this.screenName = screenName;
	}
	public int getFilterMaxHistory() {
		return filterMaxHistory;
	}
	public void setFilterMaxHistory(int filterMaxHistory) {
		this.filterMaxHistory = filterMaxHistory;
	}
	public boolean isReplaceIfExists() {
		return replaceIfExists;
	}
	public void setReplaceIfExists(boolean replaceIfExists) {
		this.replaceIfExists = replaceIfExists;
	}
	public List<FilterInfo> getFilterInfo() {
		return filterInfo;
	}
	@Override
	public String toString() {
		return "RequestPayload [screenCode=" + screenCode + ", screenName=" + screenName + ", filterMaxHistory="
				+ filterMaxHistory + ", replaceIfExists=" + replaceIfExists + ", filterInfo=" + filterInfo + "]";
	}
	public void setFilterInfo(List<FilterInfo> filterInfo) {
		this.filterInfo = filterInfo;
	}

}
