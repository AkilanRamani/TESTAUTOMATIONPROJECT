package objectMapperJackson;

import jakarta.json.bind.annotation.JsonbProperty;

public class OfferResponseModelTest {
	
	  @JsonbProperty("message")
	    private String message;

	    @JsonbProperty("status")
	    private String status;

	    // Getters and setters
	    public String getMessage() {
	        return message;
	    }

	    public void setMessage(String message) {
	        this.message = message;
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
	                ", status='" + status + '\'' +
	                '}';
	    }

}
