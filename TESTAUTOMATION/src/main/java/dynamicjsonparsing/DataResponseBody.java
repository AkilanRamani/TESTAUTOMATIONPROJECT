package dynamicjsonparsing;

public class DataResponseBody {
	
	private DataModel data;
	private String status;
	private String message;
	public DataModel getData() {
		return data;
	}
	public void setData(DataModel data) {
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

}
