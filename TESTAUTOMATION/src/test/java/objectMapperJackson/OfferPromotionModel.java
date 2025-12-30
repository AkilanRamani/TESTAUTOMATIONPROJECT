package objectMapperJackson;

public class OfferPromotionModel {
	 private String status;
	    private String message;
	    private OfferPromotionHeader data;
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
		public OfferPromotionHeader getData() {
			return data;
		}
		public void setData(OfferPromotionHeader data) {
			this.data = data;
		}
		@Override
		public String toString() {
			return "OfferPromotionModel [status=" + status + ", message=" + message + ", data=" + data + "]";
		}
	    

}
