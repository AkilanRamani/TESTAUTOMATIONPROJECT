package objectMapperJackson;

import java.util.List;

import jakarta.json.bind.annotation.JsonbProperty;

public class OfferDetails {
	@JsonbProperty("flatOfferDetails")
    private List<FlatOfferDetailModelData> flatOfferDetails;

    @JsonbProperty("batchWiseOffer")
    private int batchWiseOffer;

    @JsonbProperty("itemUomWiseOffer")
    private int itemUomWiseOffer;

    // Getters and setters
    public List<FlatOfferDetailModelData> getFlatOfferDetails() {
        return flatOfferDetails;
    }

    public void setFlatOfferDetails(List<FlatOfferDetailModelData> flatOfferDetails) {
        this.flatOfferDetails = flatOfferDetails;
    }

    public int getBatchWiseOffer() {
        return batchWiseOffer;
    }

    public void setBatchWiseOffer(int batchWiseOffer) {
        this.batchWiseOffer = batchWiseOffer;
    }

    public int getItemUomWiseOffer() {
        return itemUomWiseOffer;
    }

    public void setItemUomWiseOffer(int itemUomWiseOffer) {
        this.itemUomWiseOffer = itemUomWiseOffer;
    }

}
