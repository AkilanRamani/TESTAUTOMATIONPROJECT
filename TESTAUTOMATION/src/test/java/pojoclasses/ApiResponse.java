package pojoclasses;

public class ApiResponse {

	 public ApiResponse() {
		super();
	}

	@Override
	public String toString() {
		return "ApiResponse [message=" + message + ", status=" + status + "]";
	}

	private String message;
	    private String status;

	    // Default constructor (mandatory for Jackson)
	   

	    // Getters and setters (can be generated or written manually)
	    public String getMessage() {
	        return message;
	    }

	    public void setMessage(String message) {
	        this.message = message;
	    }

	    public String getStatus() {
	        return status;
	    }

	    public ApiResponse(String message, String status) {
			this.message = message;
			this.status = status;
		}

		public void setStatus(String status) {
	        this.status = status;
	    }

	    // toString method (optional but useful for debugging)
	    
}
