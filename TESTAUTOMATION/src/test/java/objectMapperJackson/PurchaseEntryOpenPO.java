package objectMapperJackson;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;

@XmlAccessorType(XmlAccessType.FIELD)

public class PurchaseEntryOpenPO {
	
	@XmlElement
    private int itemCode;

    @XmlElement
    private String itemName;

    public PurchaseEntryOpenPO() {
		super();
	}

	public PurchaseEntryOpenPO(int itemCode, String itemName, int qty) {
		super();
		this.itemCode = itemCode;
		this.itemName = itemName;
		this.qty = qty;
	}

	@XmlElement
    private int qty;

    // Getters and Setters
    public int getItemCode() {
        return itemCode;
    }

    public void setItemCode(int itemCode) {
        this.itemCode = itemCode;
    }

    public String getItemName() {
        return itemName;
    }

    public void setItemName(String itemName) {
        this.itemName = itemName;
    }

    public int getQty() {
        return qty;
    }

    public void setQty(int qty) {
        this.qty = qty;
    }

}
