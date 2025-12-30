package objectMapperJackson;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlRootElement;

@XmlRootElement(name = "Response")
@XmlAccessorType(XmlAccessType.FIELD)
public class ResponseNewItems {
	
	 @XmlElement
	    private String status;

	    @XmlElement
	    private String message;

	    @XmlElement
	    private Data data;

	    public ResponseNewItems() {
			super();
		}

		public ResponseNewItems(String status, String message, Data data) {
			super();
			this.status = status;
			this.message = message;
			this.data = data;
		}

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

	    public Data getData() {
	        return data;
	    }

	    public void setData(Data data) {
	        this.data = data;
	    }

}
