package objectMapperJackson;

public class ProductDetails {

	 private String distCode;
	    private String productType;
	    private String itemCode; // This can be null
	    private int isUomWise;

	    // Getters and Setters
	    public String getDistCode() {
	        return distCode;
	    }

	    public void setDistCode(String distCode) {
	        this.distCode = distCode;
	    }

	    public String getProductType() {
	        return productType;
	    }

	    public void setProductType(String productType) {
	        this.productType = productType;
	    }

	    public String getItemCode() {
	        return itemCode;
	    }

	    public void setItemCode(String itemCode) {
	        this.itemCode = itemCode;
	    }

	    public int getIsUomWise() {
	        return isUomWise;
	    }

	    public void setIsUomWise(int isUomWise) {
	        this.isUomWise = isUomWise;
	    }
}
