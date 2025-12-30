package POJOCLASS;

import com.fasterxml.jackson.annotation.JsonProperty;

public class Uom {
	
	@Override
	public String toString() {
		return "Uom [convType=" + convType + ", convFactor=" + convFactor + "]";
	}

	public Uom() {
		super();
	}

	@JsonProperty("convType")
    private String convType;

    @JsonProperty("convFactor")
    private int convFactor;

    // Constructor
    public Uom(String convType, int convFactor) {
        this.convType = convType;
        this.convFactor = convFactor;
    }

    // Getters and Setters
    public String getConvType() {
        return convType;
    }

    public void setConvType(String convType) {
        this.convType = convType;
    }

    public int getConvFactor() {
        return convFactor;
    }

    public void setConvFactor(int convFactor) {
        this.convFactor = convFactor;
    }

}
