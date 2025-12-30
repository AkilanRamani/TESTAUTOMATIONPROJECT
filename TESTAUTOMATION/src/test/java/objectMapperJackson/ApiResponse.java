package objectMapperJackson;

import java.util.List;

public class ApiResponse {
	 private String status;
	    private String message;
	    private List<OfferModel> data;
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
		public List<OfferModel> getData() {
			return data;
		}
		public void setData(List<OfferModel> data) {
			this.data = data;
		}

}
