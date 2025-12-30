package objectMapperJackson;

import com.fasterxml.jackson.annotation.JsonBackReference;

public class FilterInfoModel {

    private String filterValue;
    private String filterValueDescription;
    private String filterName;
    private String filterCode;

    @JsonBackReference
    private ScreenInfo screenInfo;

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

    public ScreenInfo getScreenInfo() {
        return screenInfo;
    }

    public void setScreenInfo(ScreenInfo screenInfo) {
        this.screenInfo = screenInfo;
    }

}
