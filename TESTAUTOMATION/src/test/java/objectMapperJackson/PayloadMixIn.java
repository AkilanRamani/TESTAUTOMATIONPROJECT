package objectMapperJackson;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonProperty;

public  class PayloadMixIn {
	
	  @JsonProperty("itemMinMaxDetailsList") List<ItemMinMaxDetail> getItemMinMaxDetailsList;

	    @JsonProperty("outletId") int getOutletId;
	}

