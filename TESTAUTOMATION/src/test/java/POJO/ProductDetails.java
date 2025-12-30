package POJO;

import com.fasterxml.jackson.annotation.JsonProperty;

public class ProductDetails {
	@JsonProperty("distCode")
    private String distCode;

    @JsonProperty("productType")
    private String productType;

    @JsonProperty("itemCode")
    private String itemCode;

    @JsonProperty("isUomWise")
    private int isUomWise;

    // Constructor
    public ProductDetails(String distCode, String productType, String itemCode, int isUomWise) {
        this.distCode = distCode;
        this.productType = productType;
        this.itemCode = itemCode;
        this.isUomWise = isUomWise;
    }

    // Getters and Setters (optional but recommended)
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
