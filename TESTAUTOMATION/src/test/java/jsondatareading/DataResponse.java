package jsondatareading;

import com.fasterxml.jackson.annotation.JsonProperty;

public class DataResponse {
	
	 @Override
	public String toString() {
		return "DataResponse [data=" + data + ", status=" + status + ", message=" + message + "]";
	}

	public Data getData() {
		return data;
	}

	public void setData(Data data) {
		this.data = data;
	}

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

	@JsonProperty("data")
	    private Data data;

	    @JsonProperty("status")
	    private String status;

	    @JsonProperty("message")
	    private String message;


}
