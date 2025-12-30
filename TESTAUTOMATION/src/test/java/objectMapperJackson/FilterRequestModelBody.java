package objectMapperJackson;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;

public class FilterRequestModelBody {

	private String ofilter;

    @JsonProperty("itemConvMastBulkModels")
    @JsonDeserialize(as = List.class)
    private List<ItemConvMastBulkModelTest> itemConvMastBulkModels;

    public String getOfilter() {
        return ofilter;
    }

    public void setOfilter(String ofilter) {
        this.ofilter = ofilter;
    }

    public List<ItemConvMastBulkModelTest> getItemConvMastBulkModels() {
        return itemConvMastBulkModels;
    }

    public void setItemConvMastBulkModels(List<ItemConvMastBulkModelTest> itemConvMastBulkModels) {
        this.itemConvMastBulkModels = itemConvMastBulkModels;
    }
}

