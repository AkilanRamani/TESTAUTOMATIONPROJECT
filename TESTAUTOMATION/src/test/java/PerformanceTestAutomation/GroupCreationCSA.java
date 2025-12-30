package PerformanceTestAutomation;

import com.fasterxml.jackson.annotation.JsonProperty;

public class GroupCreationCSA {

	 @JsonProperty("status")
	    private String status;

	    @JsonProperty("message")
	    private String message;

	    @JsonProperty("data")
	    private String data;

	    // Default constructor
	    public GroupCreationCSA() {}

	    // Getter and Setter for status
	    public String getStatus() {
	        return status;
	    }

	    public void setStatus(String status) {
	        this.status = status;
	    }

	    // Getter and Setter for message
	    public String getMessage() {
	        return message;
	    }

	    public void setMessage(String message) {
	        this.message = message;
	    }

	    // Getter and Setter for data
	    public String getData() {
	        return data;
	    }

	    public void setData(String data) {
	        this.data = data;
	    }

	    // Override toString() for better logging or printing
	    @Override
	    public String toString() {
	        return "GroupCreationCSA{" +
	                "status='" + status + '\'' +
	                ", message='" + message + '\'' +
	                ", data='" + data + '\'' +
	                '}';
	    }
}
