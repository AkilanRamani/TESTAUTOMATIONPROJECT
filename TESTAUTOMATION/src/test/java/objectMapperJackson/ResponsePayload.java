package objectMapperJackson;

public class ResponsePayload {
	 private String status;
	    private String message;
	    private String data;

	    // Getters
	    public String getStatus() {
	        return status;
	    }

	    public String getMessage() {
	        return message;
	    }

	    public String getData() {
	        return data;
	    }

	    // Optional: Setters can be added if you need to modify the fields
	    public void setStatus(String status) {
	        this.status = status;
	    }

	    public void setMessage(String message) {
	        this.message = message;
	    }

	    public void setData(String data) {
	        this.data = data;
	    }

}
