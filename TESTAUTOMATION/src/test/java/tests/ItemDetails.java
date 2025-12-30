package tests;

public class ItemDetails {
	public ItemDetails() {
		super();
	}

	public ItemDetails(String itemSelection, int poNo, String distCode, String isDC, String isCST,
			String purType, String isGST, String cstTax, String category, int outletId,
			String searchItemParam, int itemType , String csvUpload) {
		super();
		this.itemSelection = itemSelection;
		this.poNo = poNo;
		this.distCode = distCode;
		this.isDC = isDC;
		this.isCST = isCST;
		this.purType = purType;
		this.isGST = isGST;
		this.cstTax = cstTax;
		this.category = category;
		this.outletId = outletId;
		this.searchItemParam = searchItemParam;
		this.itemType = itemType;
		this.csvUpload = csvUpload;
	}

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
    private String searchItemParam;
    private int itemType;
    private String csvUpload;

    public String getCsvUpload() {
		return csvUpload;
	}

	public void setCsvUpload(String csvUpload) {
		this.csvUpload = csvUpload;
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

    public String getSearchItemParam() {
        return searchItemParam;
    }

    public void setSearchItemParam(String searchItemParam) {
        this.searchItemParam = searchItemParam;
    }

    public int getItemType() {
        return itemType;
    }

    public void setItemType(int itemType) {
        this.itemType = itemType;
    }

	@Override
	public String toString() {
		return "ItemDetails [itemSelection=" + itemSelection + ", poNo=" + poNo + ", distCode=" + distCode + ", isDC="
				+ isDC + ", isCST=" + isCST + ", purType=" + purType + ", isGST=" + isGST + ", cstTax=" + cstTax
				+ ", category=" + category + ", outletId=" + outletId + ", searchItemParam=" + searchItemParam
				+ ", itemType=" + itemType + ", csvUpload=" + csvUpload + "]";
	}

    
}



