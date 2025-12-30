package objectMapperJackson;

import java.util.List;

public class ResponseHeaderModel {
	private String status;
    private String message;
    private List<FamilyData> data;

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

    public List<FamilyData> getData() {
        return data;
    }

    public void setData(List<FamilyData> data) {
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
