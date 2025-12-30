package objectMapperJackson;

public class ItemDetailsQueryParams {
	 private String aid;
	    private String listId;
	    private String distCode;
	    private String mfrCode;

	    // Constructor
	    public ItemDetailsQueryParams(String aid, String listId, String distCode, String mfrCode) {
	        this.aid = aid;
	        this.listId = listId;
	        this.distCode = distCode;
	        this.mfrCode = mfrCode;
	    }

	    // Getters and Setters
	    public String getAid() {
	        return aid;
	    }

	    public void setAid(String aid) {
	        this.aid = aid;
	    }

	    public String getListId() {
	        return listId;
	    }

	    public void setListId(String listId) {
	        this.listId = listId;
	    }

	    public String getDistCode() {
	        return distCode;
	    }

	    public void setDistCode(String distCode) {
	        this.distCode = distCode;
	    }

	    public String getMfrCode() {
	        return mfrCode;
	    }

	    public void setMfrCode(String mfrCode) {
	        this.mfrCode = mfrCode;
	    }

}
