package tests;

public class APITestPOJO {
	
	@Override
	public String toString() {
		return "APITestPOJO [statusCode=" + statusCode + ", responsebody=" + responsebody + ", flag=" + flag + "]";
	}
	public APITestPOJO(int statusCode, String responsebody, boolean flag) {
	
		this.statusCode = statusCode;
		this.responsebody = responsebody;
		this.flag = flag;
	}
	public int getStatusCode() {
		return statusCode;
	}
	public void setStatusCode(int statusCode) {
		this.statusCode = statusCode;
	}
	public String getResponsebody() {
		return responsebody;
	}
	public void setResponsebody(String responsebody) {
		this.responsebody = responsebody;
	}
	public boolean isFlag() {
		return flag;
	}
	public void setFlag(boolean flag) {
		this.flag = flag;
	}
	public int statusCode;
	protected String responsebody;
	protected boolean flag;

}
