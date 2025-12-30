package objectMapperJackson;

public class OfferPromotionResponse {
	private String status;
    private String message;
    private OfferData data;

    // Getters and setters
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    public String getMessage() { return message; }
    public void setMessage(String message) { this.message = message; }

    public OfferData getData() { return data; }
    public void setData(OfferData data) { this.data = data; }
}


