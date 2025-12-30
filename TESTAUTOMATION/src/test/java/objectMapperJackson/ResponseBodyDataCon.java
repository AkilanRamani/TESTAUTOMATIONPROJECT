package objectMapperJackson;

public class ResponseBodyDataCon {
	
	   private String status;
	    private String message;
	    private int data;

	    // Getters and Setters
	    public String getStatus() {
	        return status;
	    }

	    public void setStatus(String status) {
	        this.status = status;
	    }

	    public String getMessage() {
	        return message;
	    }

	    public void setMessage(String message) {
	        this.message = message;
	    }

	    public int getData() {
	        return data;
	    }

	    public void setData(int data) {
	        this.data = data;
	    }

	    @Override
	    public String toString() {
	        return "Response{" +
	                "status='" + status + '\'' +
	                ", message='" + message + '\'' +
	                ", data=" + data +
	                '}';
	    }

}
