package objectMapperJackson;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;

public class FilterRequestModel {

	 private String ofilter;

	    @JsonProperty("itemConvMastBulkModels")
	    @JsonDeserialize(as = List.class)
	    private List<ItemConvMastBulkModel> itemConvMastBulkModels;

	    public String getOfilter() {
	        return ofilter;
	    }

	    public void setOfilter(String ofilter) {
	        this.ofilter = ofilter;
	    }

	    public List<ItemConvMastBulkModel> getItemConvMastBulkModels() {
	        return itemConvMastBulkModels;
	    }

	    public void setItemConvMastBulkModels(List<ItemConvMastBulkModel> itemConvMastBulkModels) {
	        this.itemConvMastBulkModels = itemConvMastBulkModels;
	    }
}
