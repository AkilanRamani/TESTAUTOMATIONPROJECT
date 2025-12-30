package objectMapperJackson;

import java.util.List;



public class OfferParentModel {
	
	private String status;
    private String message;
   
    private List<ParentOfferData> data;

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

    public List<ParentOfferData> getData() {
        return data;
    }

    public void setData(List<ParentOfferData> data) {
        this.data = data;
    }

}
