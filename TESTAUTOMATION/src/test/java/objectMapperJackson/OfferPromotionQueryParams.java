package objectMapperJackson;

public class OfferPromotionQueryParams {
	
	  private int offerId;

	    public OfferPromotionQueryParams(int offerId) {
	        this.offerId = offerId;
	    }

	    // Getters and setters
	    public int getOfferId() {
	        return offerId;
	    }

	    public void setOfferId(int offerId) {
	        this.offerId = offerId;
	    }

	    @Override
	    public String toString() {
	        return "OfferPromotionQueryParams [offerId=" + offerId + "]";
	    }

}
