package POJOCLASS;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonProperty;

public class ItemModel {

	  @JsonProperty("supplierName")
	    private String supplierName;

	    @JsonProperty("hqItemCode")
	    private int hqItemCode;

	    @JsonProperty("cat1")
	    private int cat1;

	    @JsonProperty("cat2")
	    private int cat2;

	    @JsonProperty("cat3")
	    private int cat3;

	    @JsonProperty("cat4")
	    private int cat4;

	    @JsonProperty("cat5")
	    private int cat5;

	    @JsonProperty("cat6")
	    private int cat6;

	    @JsonProperty("cat7")
	    private int cat7;

	    @JsonProperty("cat8")
	    private int cat8;

	    @JsonProperty("cat9")
	    private int cat9;

	    @JsonProperty("cat10")
	    private int cat10;

	    @JsonProperty("matrixCatDisplayName")
	    private String matrixCatDisplayName;

	    @JsonProperty("matrixCatFilterValue")
	    private String matrixCatFilterValue;

	    @JsonProperty("itemAliasCode")
	    private String itemAliasCode;

	    @JsonProperty("itemName")
	    private String itemName;

	    @JsonProperty("costPrice")
	    private double costPrice;

	    @JsonProperty("sellingPrice")
	    private double sellingPrice;

	    @JsonProperty("mrp")
	    private double mrp;

	    @JsonProperty("margin")
	    private double margin;

	    @JsonProperty("discPer")
	    private double discPer;

	    @JsonProperty("validFrom")
	    private String validFrom;

	    @JsonProperty("validTo")
	    private String validTo;

	    @JsonProperty("productionCost")
	    private double productionCost;

	    @JsonProperty("packingCost")
	    private double packingCost;

	    @JsonProperty("uomList")
	    private List<Uom> uomList;

	    @JsonProperty("oldCostPrice")
	    private double oldCostPrice;

	    @JsonProperty("oldSellingPrice")
	    private double oldSellingPrice;

	    @JsonProperty("oldMrp")
	    private double oldMrp;

	    @JsonProperty("validMrp")
	    private double validMrp;

	    @JsonProperty("uom")
	    private String uom;

	    // Constructor
	    public ItemModel(String supplierName, int hqItemCode, int cat1, int cat2, int cat3, int cat4, int cat5, int cat6, int cat7, int cat8, int cat9, int cat10,
	                     String matrixCatDisplayName, String matrixCatFilterValue, String itemAliasCode, String itemName, double costPrice, double sellingPrice, 
	                     double mrp, double margin, double discPer, String validFrom, String validTo, double productionCost, double packingCost, List<Uom> uomList, 
	                     double oldCostPrice, double oldSellingPrice, double oldMrp, double validMrp, String uom) {
	        this.supplierName = supplierName;
	        this.hqItemCode = hqItemCode;
	        this.cat1 = cat1;
	        this.cat2 = cat2;
	        this.cat3 = cat3;
	        this.cat4 = cat4;
	        this.cat5 = cat5;
	        this.cat6 = cat6;
	        this.cat7 = cat7;
	        this.cat8 = cat8;
	        this.cat9 = cat9;
	        this.cat10 = cat10;
	        this.matrixCatDisplayName = matrixCatDisplayName;
	        this.matrixCatFilterValue = matrixCatFilterValue;
	        this.itemAliasCode = itemAliasCode;
	        this.itemName = itemName;
	        this.costPrice = costPrice;
	        this.sellingPrice = sellingPrice;
	        this.mrp = mrp;
	        this.margin = margin;
	        this.discPer = discPer;
	        this.validFrom = validFrom;
	        this.validTo = validTo;
	        this.productionCost = productionCost;
	        this.packingCost = packingCost;
	        this.uomList = uomList;
	        this.oldCostPrice = oldCostPrice;
	        this.oldSellingPrice = oldSellingPrice;
	        this.oldMrp = oldMrp;
	        this.validMrp = validMrp;
	        this.uom = uom;
	    }

	    // Getters and Setters
	    public String getSupplierName() {
	        return supplierName;
	    }

	    public void setSupplierName(String supplierName) {
	        this.supplierName = supplierName;
	    }

	    public int getHqItemCode() {
	        return hqItemCode;
	    }

	    public void setHqItemCode(int hqItemCode) {
	        this.hqItemCode = hqItemCode;
	    }

	    public int getCat1() {
	        return cat1;
	    }

	    public void setCat1(int cat1) {
	        this.cat1 = cat1;
	    }

	    public int getCat2() {
	        return cat2;
	    }

	    public void setCat2(int cat2) {
	        this.cat2 = cat2;
	    }

	    public int getCat3() {
	        return cat3;
	    }

	    public void setCat3(int cat3) {
	        this.cat3 = cat3;
	    }

	    public int getCat4() {
	        return cat4;
	    }

	    public void setCat4(int cat4) {
	        this.cat4 = cat4;
	    }

	    public int getCat5() {
	        return cat5;
	    }

	    public void setCat5(int cat5) {
	        this.cat5 = cat5;
	    }

	    public int getCat6() {
	        return cat6;
	    }

	    public void setCat6(int cat6) {
	        this.cat6 = cat6;
	    }

	    public int getCat7() {
	        return cat7;
	    }

	    public void setCat7(int cat7) {
	        this.cat7 = cat7;
	    }

	    public int getCat8() {
	        return cat8;
	    }

	    public void setCat8(int cat8) {
	        this.cat8 = cat8;
	    }

	    public int getCat9() {
	        return cat9;
	    }

	    public void setCat9(int cat9) {
	        this.cat9 = cat9;
	    }

	    public int getCat10() {
	        return cat10;
	    }

	    public void setCat10(int cat10) {
	        this.cat10 = cat10;
	    }

	    public String getMatrixCatDisplayName() {
	        return matrixCatDisplayName;
	    }

	    public void setMatrixCatDisplayName(String matrixCatDisplayName) {
	        this.matrixCatDisplayName = matrixCatDisplayName;
	    }

	    public String getMatrixCatFilterValue() {
	        return matrixCatFilterValue;
	    }

	    public void setMatrixCatFilterValue(String matrixCatFilterValue) {
	        this.matrixCatFilterValue = matrixCatFilterValue;
	    }

	    public String getItemAliasCode() {
	        return itemAliasCode;
	    }

	    public void setItemAliasCode(String itemAliasCode) {
	        this.itemAliasCode = itemAliasCode;
	    }

	    public String getItemName() {
	        return itemName;
	    }

	    public void setItemName(String itemName) {
	        this.itemName = itemName;
	    }

	    public double getCostPrice() {
	        return costPrice;
	    }

	    public void setCostPrice(double costPrice) {
	        this.costPrice = costPrice;
	    }

	    public double getSellingPrice() {
	        return sellingPrice;
	    }

	    public void setSellingPrice(double sellingPrice) {
	        this.sellingPrice = sellingPrice;
	    }

	    public double getMrp() {
	        return mrp;
	    }

	    public void setMrp(double mrp) {
	        this.mrp = mrp;
	    }

	    public double getMargin() {
	        return margin;
	    }

	    public void setMargin(double margin) {
	        this.margin = margin;
	    }

	    public double getDiscPer() {
	        return discPer;
	    }

	    public void setDiscPer(double discPer) {
	        this.discPer = discPer;
	    }

	    public String getValidFrom() {
	        return validFrom;
	    }

	    public void setValidFrom(String validFrom) {
	        this.validFrom = validFrom;
	    }

	    public String getValidTo() {
	        return validTo;
	    }

	    public void setValidTo(String validTo) {
	        this.validTo = validTo;
	    }

	    public double getProductionCost() {
	        return productionCost;
	    }

	    public void setProductionCost(double productionCost) {
	        this.productionCost = productionCost;
	    }

	    public double getPackingCost() {
	        return packingCost;
	    }

	    public void setPackingCost(double packingCost) {
	        this.packingCost = packingCost;
	    }

	    public List<Uom> getUomList() {
	        return uomList;
	    }

	    public void setUomList(List<Uom> uomList) {
	        this.uomList = uomList;
	    }

	    public double getOldCostPrice() {
	        return oldCostPrice;
	    }

	    public void setOldCostPrice(double oldCostPrice) {
	        this.oldCostPrice = oldCostPrice;
	    }

	    public double getOldSellingPrice() {
	        return oldSellingPrice;
	    }

	    public void setOldSellingPrice(double oldSellingPrice) {
	        this.oldSellingPrice = oldSellingPrice;
	    }

	    public double getOldMrp() {
	        return oldMrp;
	    }

	    public void setOldMrp(double oldMrp) {
	        this.oldMrp = oldMrp;
	    }

	    public double getValidMrp() {
	        return validMrp;}

	    public void setValidMrp(double validMrp) {
	        this.validMrp = validMrp;
	    }

	    public String getUom() {
	        return uom;
	    }

	    public void setUom(String uom) {
	        this.uom = uom;
	    }
	
}
