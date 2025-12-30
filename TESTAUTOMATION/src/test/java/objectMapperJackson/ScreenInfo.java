package objectMapperJackson;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonManagedReference;

public class ScreenInfo {
	
	private String screenCode;
    private String screenName;
    private int filterMaxHistory;
    private boolean replaceIfExists;

    @JsonManagedReference
    private List<FilterInfoModel> filterInfo;

    // Getters and setters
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

    public List<FilterInfoModel> getFilterInfo() {
        return filterInfo;
    }

    public void setFilterInfo(List<FilterInfoModel> filterInfo) {
        this.filterInfo = filterInfo;
    }
}



