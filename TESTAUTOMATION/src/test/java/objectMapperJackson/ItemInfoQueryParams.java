package objectMapperJackson;

public class ItemInfoQueryParams {
	
	 private String spType;
	    private String itemName;
	    private String outlet;
	    private String area;
	    private String isItemCodeSearch;

	    public ItemInfoQueryParams(String spType, String itemName, String outlet, String area, String isItemCodeSearch) {
	        this.spType = spType;
	        this.itemName = itemName;
	        this.outlet = outlet;
	        this.area = area;
	        this.isItemCodeSearch = isItemCodeSearch;
	    }

	    // Getters
	    public String getSpType() {
	        return spType;
	    }

	    public String getItemName() {
	        return itemName;
	    }

	    public String getOutlet() {
	        return outlet;
	    }

	    public String getArea() {
	        return area;
	    }

	    public String getIsItemCodeSearch() {
	        return isItemCodeSearch;
	    }

}
