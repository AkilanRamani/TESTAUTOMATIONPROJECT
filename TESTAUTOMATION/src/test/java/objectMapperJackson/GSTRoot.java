package objectMapperJackson;

import java.util.List;

public class GSTRoot {

	@Override
	public String toString() {
		return "GSTRoot [status=" + status + ", message=" + message + ", data=" + data + "]";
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
	public List<GSTData> getData() {
		return data;
	}
	public void setData(List<GSTData> data) {
		this.data = data;
	}
	private String status;
    private String message;
    private List<GSTData> data;
}
