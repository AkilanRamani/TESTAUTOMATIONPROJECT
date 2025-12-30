package objectMapperJackson;

public class OfferResBody {
	
	 private String message;
	    private String offerId;
	    private String status;

	    // Getters and Setters
	    public String getMessage() {
	        return message;
	    }

	    public void setMessage(String message) {
	        this.message = message;
	    }

	    public String getOfferId() {
	        return offerId;
	    }

	    public void setOfferId(String offerId) {
	        this.offerId = offerId;
	    }

	    public String getStatus() {
	        return status;
	    }

	    public void setStatus(String status) {
	        this.status = status;
	    }

	    @Override
	    public String toString() {
	        return "OfferResponse{" +
	                "message='" + message + '\'' +
	                ", offerId='" + offerId + '\'' +
	                ", status='" + status + '\'' +
	                '}';
	    }

}
