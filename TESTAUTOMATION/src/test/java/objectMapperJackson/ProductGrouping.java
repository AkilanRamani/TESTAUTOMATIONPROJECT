package objectMapperJackson;

import java.util.List;

public class ProductGrouping {
	 private String productType;
	    private String productName;
	    private String productQty;
	    private int mappingStatus;
	    private String basicCost;
	    private String sellingPrice;
	    private String mpCode;
	    private String mpItemCode;
	    private List<MainItem> mainItems;
	    private List<Object> replacementItems; // Assuming replacementItems can have a complex structure
	    private List<Object> addOnItems; // Assuming addOnItems can have a complex structure

	    // Getters and Setters
	    public String getProductType() { return productType; }
	    public void setProductType(String productType) { this.productType = productType; }
	    
	    public String getProductName() { return productName; }
	    public void setProductName(String productName) { this.productName = productName; }
	    
	    public String getProductQty() { return productQty; }
	    public void setProductQty(String productQty) { this.productQty = productQty; }
	    
	    public int getMappingStatus() { return mappingStatus; }
	    public void setMappingStatus(int mappingStatus) { this.mappingStatus = mappingStatus; }
	    
	    public String getBasicCost() { return basicCost; }
	    public void setBasicCost(String basicCost) { this.basicCost = basicCost; }
	    
	    public String getSellingPrice() { return sellingPrice; }
	    public void setSellingPrice(String sellingPrice) { this.sellingPrice = sellingPrice; }
	    
	    public String getMpCode() { return mpCode; }
	    public void setMpCode(String mpCode) { this.mpCode = mpCode; }
	    
	    public String getMpItemCode() { return mpItemCode; }
	    public void setMpItemCode(String mpItemCode) { this.mpItemCode = mpItemCode; }
	    
	    public List<MainItem> getMainItems() { return mainItems; }
	    public void setMainItems(List<MainItem> mainItems) { this.mainItems = mainItems; }
	    
	    public List<Object> getReplacementItems() { return replacementItems; }
	    public void setReplacementItems(List<Object> replacementItems) { this.replacementItems = replacementItems; }
	    
	    public List<Object> getAddOnItems() { return addOnItems; }
	    public void setAddOnItems(List<Object> addOnItems) { this.addOnItems = addOnItems; }
	}

	class MainItem {
	    private String itemName;
	    private String itemCode;
	    private int actualItemQty;
	    private String conversionType;
	    private String conversionUnit;
	    private int itemQty;
	    private String hqConvCode;

	    // Getters and Setters
	    public String getItemName() { return itemName; }
	    public void setItemName(String itemName) { this.itemName = itemName; }

	    public String getItemCode() { return itemCode; }
	    public void setItemCode(String itemCode) { this.itemCode = itemCode; }

	    public int getActualItemQty() { return actualItemQty; }
	    public void setActualItemQty(int actualItemQty) { this.actualItemQty = actualItemQty; }

	    public String getConversionType() { return conversionType; }
	    public void setConversionType(String conversionType) { this.conversionType = conversionType; }

	    public String getConversionUnit() { return conversionUnit; }
	    public void setConversionUnit(String conversionUnit) { this.conversionUnit = conversionUnit; }

	    public int getItemQty() { return itemQty; }
	    public void setItemQty(int itemQty) { this.itemQty = itemQty; }

	    public String getHqConvCode() { return hqConvCode; }
	    public void setHqConvCode(String hqConvCode) { this.hqConvCode = hqConvCode; }

}
