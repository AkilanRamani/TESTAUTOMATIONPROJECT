package objectMapperJackson;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.dataformat.xml.annotation.JacksonXmlProperty;

public class ProductGroupingResponseModel {
	
    @JacksonXmlProperty(localName = "message")

	 @JsonProperty("message")
	    private String message;

    @JacksonXmlProperty(localName = "status")
	    @JsonProperty("status")
	    private String status;

	    // Getters and Setters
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

}
