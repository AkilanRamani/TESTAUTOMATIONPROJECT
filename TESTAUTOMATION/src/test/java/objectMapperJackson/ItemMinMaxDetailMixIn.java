package objectMapperJackson;

import com.fasterxml.jackson.annotation.JsonProperty;

public  class ItemMinMaxDetailMixIn {
	@JsonProperty("min") int getMin;
		

    @JsonProperty("max") int getMax;

    @JsonProperty("itemCode") int getItemCode;

    @JsonProperty("itemName") String getItemName;

}

