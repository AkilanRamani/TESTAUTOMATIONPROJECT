package objectMapperJackson;

public class GSTData {
	
	private int gst;
    private String taxDesc;
    private int sc;
    private String taxCode;

    // Getters and Setters
    public int getGst() {
        return gst;
    }

    public void setGst(int gst) {
        this.gst = gst;
    }

    public String getTaxDesc() {
        return taxDesc;
    }

    public void setTaxDesc(String taxDesc) {
        this.taxDesc = taxDesc;
    }

    public int getSc() {
        return sc;
    }

    public void setSc(int sc) {
        this.sc = sc;
    }

    public String getTaxCode() {
        return taxCode;
    }

    public void setTaxCode(String taxCode) {
        this.taxCode = taxCode;
    }

    @Override
    public String toString() {
        return "GSTData{" +
                "gst=" + gst +
                ", taxDesc='" + taxDesc + '\'' +
                ", sc=" + sc +
                ", taxCode='" + taxCode + '\'' +
                '}';
    }

}
