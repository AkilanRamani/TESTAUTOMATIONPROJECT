package objectMapperJackson;

public class FamilyData {
	 private int outletId;
	    private int familyId;
	    private String familyName;
	    private String familyType;
	    private String familyOfferOn;
	    private String familyOfferSelection;
	    private int familyStatus;
	    private String familyRemarks;
	    public int getOutletId() {
	        return outletId;
	    }

	    public void setOutletId(int outletId) {
	        this.outletId = outletId;
	    }

	    public int getFamilyId() {
	        return familyId;
	    }

	    public void setFamilyId(int familyId) {
	        this.familyId = familyId;
	    }

	    public String getFamilyName() {
	        return familyName;
	    }

	    public void setFamilyName(String familyName) {
	        this.familyName = familyName;
	    }

	    public String getFamilyType() {
	        return familyType;
	    }

	    public void setFamilyType(String familyType) {
	        this.familyType = familyType;
	    }

	    public String getFamilyOfferOn() {
	        return familyOfferOn;
	    }

	    public void setFamilyOfferOn(String familyOfferOn) {
	        this.familyOfferOn = familyOfferOn;
	    }

	    public String getFamilyOfferSelection() {
	        return familyOfferSelection;
	    }

	    public void setFamilyOfferSelection(String familyOfferSelection) {
	        this.familyOfferSelection = familyOfferSelection;
	    }

	    public int getFamilyStatus() {
	        return familyStatus;
	    }

	    public void setFamilyStatus(int familyStatus) {
	        this.familyStatus = familyStatus;
	    }

	    public String getFamilyRemarks() {
	        return familyRemarks;
	    }

	    public void setFamilyRemarks(String familyRemarks) {
	        this.familyRemarks = familyRemarks;
	    }

	    @Override
	    public String toString() {
	        return "FamilyData{" +
	                "outletId=" + outletId +
	                ", familyId=" + familyId +
	                ", familyName='" + familyName + '\'' +
	                ", familyType='" + familyType + '\'' +
	                ", familyOfferOn='" + familyOfferOn + '\'' +
	                ", familyOfferSelection='" + familyOfferSelection + '\'' +
	                ", familyStatus=" + familyStatus +
	                ", familyRemarks='" + familyRemarks + '\'' +
	                '}';
	    }

}
