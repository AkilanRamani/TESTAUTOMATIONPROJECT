package objectMapperJackson;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonIdentityInfo;

import com.fasterxml.jackson.annotation.ObjectIdGenerators;



@JsonIdentityInfo(generator = ObjectIdGenerators.PropertyGenerator.class , property="batchWiseOffer")
public class FlatOfferModel {
	
	 public List<FlatOfferDetailModel> flatOfferDetails;
	    public int batchWiseOffer;
	    public int itemUomWiseOffer;

	    public FlatOfferModel(List<FlatOfferDetailModel> flatOfferDetails, int batchWiseOffer, int itemUomWiseOffer) {
	        this.flatOfferDetails = flatOfferDetails;
	        this.batchWiseOffer = batchWiseOffer;
	        this.itemUomWiseOffer = itemUomWiseOffer;

}
}