package objectMapperJackson;

public class ProductPrice {

	private String distCode;
    private String productType;
    private Integer itemCode; // Use Integer for nullability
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

    public Integer getItemCode() {
        return itemCode;
    }

    public void setItemCode(Integer itemCode) {
        this.itemCode = itemCode;
    }

    public int getIsUomWise() {
        return isUomWise;
    }

    public void setIsUomWise(int isUomWise) {
        this.isUomWise = isUomWise;
    }
}
