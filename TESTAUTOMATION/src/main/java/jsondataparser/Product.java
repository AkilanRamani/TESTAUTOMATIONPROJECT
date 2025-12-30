package jsondataparser;


public class Product {
	
	
	@Override
	public String toString() {
		return "Product [status=" + status + ", message=" + message + ", data=" + data + "]";
	}
	public String getStatus() {
		return status;
	}
	public void setStatus(String status) {
		this.status = status;
	}
	public Product(String status, String message, ResponseDataHeaderModel data) {
		this.status = status;
		this.message = message;
		this.data = data;
	}
	
	
	
	
	public String getMessage() {
		return message;
	}
	public void setMessage(String message) {
		this.message = message;
	}
	public ResponseDataHeaderModel getData() {
		return data;
	}
	public void setData(ResponseDataHeaderModel data) {
		this.data = data;
	}
	private String status;
	private String message;
	private ResponseDataHeaderModel data;
	
	
	private String productType;
    private String type;
	private String base;
	private String groupCode;
	private String bulkType;
	private String spBasedOn;
	private String applyFor;
	private String refOutlet;
	private String refArea;
	private String catCode;
	private String catValueCode;
	private String itemCode;
	private String isChildItems;
	private String hstock;
	private String catName;

	public Product(String productType, String type, String base, String groupCode, String bulkType, String spBasedOn,
			String applyFor, String refOutlet, String refArea, String catCode, String catValueCode, String itemCode,
			String isChildItems, String hstock, String catName) {
		
		this.productType = productType;
		this.type = type;
		this.base = base;
		this.groupCode = groupCode;
		this.bulkType = bulkType;
		this.spBasedOn = spBasedOn;
		this.applyFor = applyFor;
		this.refOutlet = refOutlet;
		this.refArea = refArea;
		this.catCode = catCode;
		this.catValueCode = catValueCode;
		this.itemCode = itemCode;
		this.isChildItems = isChildItems;
		this.hstock = hstock;
		this.catName = catName;
	}
	
	public Product() {
		
	}
	public String getProductType() {
		return productType;
	}

	public void setProductType(String productType) {
		this.productType = productType;
	}

	public String getType() {
		return type;
	}

	public void setType(String type) {
		this.type = type;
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

	public String getBulkType() {
		return bulkType;
	}

	public void setBulkType(String bulkType) {
		this.bulkType = bulkType;
	}

	public String getSpBasedOn() {
		return spBasedOn;
	}

	public void setSpBasedOn(String spBasedOn) {
		this.spBasedOn = spBasedOn;
	}

	public String getApplyFor() {
		return applyFor;
	}

	public void setApplyFor(String applyFor) {
		this.applyFor = applyFor;
	}

	public String getRefOutlet() {
		return refOutlet;
	}

	public void setRefOutlet(String refOutlet) {
		this.refOutlet = refOutlet;
	}

	public String getRefArea() {
		return refArea;
	}

	public void setRefArea(String refArea) {
		this.refArea = refArea;
	}

	public String getCatCode() {
		return catCode;
	}

	public void setCatCode(String catCode) {
		this.catCode = catCode;
	}

	public String getCatValueCode() {
		return catValueCode;
	}

	public void setCatValueCode(String catValueCode) {
		this.catValueCode = catValueCode;
	}

	public String getItemCode() {
		return itemCode;
	}

	public void setItemCode(String itemCode) {
		this.itemCode = itemCode;
	}

	public String getIsChildItems() {
		return isChildItems;
	}

	public void setIsChildItems(String isChildItems) {
		this.isChildItems = isChildItems;
	}

	public String getHstock() {
		return hstock;
	}

	public void setHstock(String hstock) {
		this.hstock = hstock;
	}

	public String getCatName() {
		return catName;
	}

	public void setCatName(String catName) {
		this.catName = catName;
	}

	
	
	
	
	
	
	
}
