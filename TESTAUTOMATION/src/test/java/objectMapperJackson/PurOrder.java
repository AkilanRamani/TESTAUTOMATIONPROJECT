package objectMapperJackson;

import com.fasterxml.jackson.annotation.JacksonInject;
import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonProperty;

public class PurOrder {
	
	 @JacksonInject("itemSelection")
	private String itemSelection;
    private int poNo;
    private String distCode;
    private String isDC;
    private String isCST;
    private String purType;
    private String isGST;
    private String cstTax;
    private String category;
    private int outletId;
    private boolean csvUpload;
    private int itemType;

    @JsonCreator
    public PurOrder(
           
            @JsonProperty("poNo") int poNo,
            @JsonProperty("distCode") String distCode,
            @JsonProperty("isDC") String isDC,
            @JsonProperty("isCST") String isCST,
            @JsonProperty("purType") String purType,
            @JsonProperty("isGST") String isGST,
            @JsonProperty("cstTax") String cstTax,
            @JsonProperty("category") String category,
            @JsonProperty("outletId") int outletId,
            @JsonProperty("csvUpload") boolean csvUpload,
            @JsonProperty("itemType") int itemType) {

        this.poNo = poNo;
        this.distCode = distCode;
        this.isDC = isDC;
        this.isCST = isCST;
        this.purType = purType;
        this.isGST = isGST;
        this.cstTax = cstTax;
        this.category = category;
        this.outletId = outletId;
        this.csvUpload = csvUpload;
        this.itemType = itemType;
    }

    // Getters and Setters


    public String getItemSelection() {
        return itemSelection;
    }

    public void setItemSelection(String itemSelection) {
        this.itemSelection = itemSelection;
    }

    public int getPoNo() {
        return poNo;
    }

    public void setPoNo(int poNo) {
        this.poNo = poNo;
    }

    public String getDistCode() {
        return distCode;
    }

    public void setDistCode(String distCode) {
        this.distCode = distCode;
    }

    public String getIsDC() {
        return isDC;
    }

    public void setIsDC(String isDC) {
        this.isDC = isDC;
    }

    public String getIsCST() {
        return isCST;
    }

    public void setIsCST(String isCST) {
        this.isCST = isCST;
    }

    public String getPurType() {
        return purType;
    }

    public void setPurType(String purType) {
        this.purType = purType;
    }

    public String getIsGST() {
        return isGST;
    }

    public void setIsGST(String isGST) {
        this.isGST = isGST;
    }

    public String getCstTax() {
        return cstTax;
    }

    public void setCstTax(String cstTax) {
        this.cstTax = cstTax;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public int getOutletId() {
        return outletId;
    }

    public void setOutletId(int outletId) {
        this.outletId = outletId;
    }

    public boolean isCsvUpload() {
        return csvUpload;
    }

    public void setCsvUpload(boolean csvUpload) {
        this.csvUpload = csvUpload;
    }

    public int getItemType() {
        return itemType;
    }

    public void setItemType(int itemType) {
        this.itemType = itemType;
    }
}

