package objectMapperJackson;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonSubTypes;
import com.fasterxml.jackson.annotation.JsonTypeInfo;

@JsonTypeInfo(use = JsonTypeInfo.Id.NAME, include = JsonTypeInfo.As.PROPERTY, property = "type")
@JsonSubTypes({
        @JsonSubTypes.Type(value = SimpleProduct.class, name = "S"),
     
})
public abstract class ProductModel {
	
	 @JsonProperty("productType")
	    protected String productType;

	    @JsonProperty("base")
	    protected String base;

	    @JsonProperty("groupCode")
	    protected String groupCode;

	    @JsonProperty("itemCode")
	    protected String itemCode;

	    // Getters and Setters
	    public String getProductType() {
	        return productType;
	    }

	    public void setProductType(String productType) {
	        this.productType = productType;
	    }

	    public String getBase() {
	        return base;
	    }

	    public void setBase(String base) {
	        this.base = base;
	    }

	    public String getGroupCode() {
	        return groupCode;
	    }

	    public void setGroupCode(String groupCode) {
	        this.groupCode = groupCode;
	    }

	    public String getItemCode() {
	        return itemCode;
	    }

	    public void setItemCode(String itemCode) {
	        this.itemCode = itemCode;
	    }
	}

