package objectMapperJackson;

import java.util.List;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;

@XmlAccessorType(XmlAccessType.FIELD)

public class Data {

	
	@XmlElement
    private String deliveryDate;

    @XmlElement
    private String expiryDate;

    @XmlElement
    private String termsAndCondition;
    
    public String getDeliveryDate() {
		return deliveryDate;
	}

	public void setDeliveryDate(String deliveryDate) {
		this.deliveryDate = deliveryDate;
	}

	@Override
	public String toString() {
		return "Data [deliveryDate=" + deliveryDate + ", expiryDate=" + expiryDate + ", termsAndCondition="
				+ termsAndCondition + ", purchaseOrderReturnHdrList=" + purchaseOrderReturnHdrList
				+ ", gstRegistrationType=" + gstRegistrationType + ", purchaseEntryItemsList=" + purchaseEntryItemsList
				+ ", purchaseEntryOpenPOList=" + purchaseEntryOpenPOList + ", calcExtraCess=" + calcExtraCess
				+ ", itemAvailable=" + itemAvailable + "]";
	}

	public String getExpiryDate() {
		return expiryDate;
	}

	public void setExpiryDate(String expiryDate) {
		this.expiryDate = expiryDate;
	}

	public String getTermsAndCondition() {
		return termsAndCondition;
	}

	public void setTermsAndCondition(String termsAndCondition) {
		this.termsAndCondition = termsAndCondition;
	}

	public List<purchaseOrderReturnHdrList> getPurchaseOrderReturnHdrList() {
		return purchaseOrderReturnHdrList;
	}

	public void setPurchaseOrderReturnHdrList(List<purchaseOrderReturnHdrList> purchaseOrderReturnHdrList) {
		this.purchaseOrderReturnHdrList = purchaseOrderReturnHdrList;
	}

	public String getGstRegistrationType() {
		return gstRegistrationType;
	}

	public void setGstRegistrationType(String gstRegistrationType) {
		this.gstRegistrationType = gstRegistrationType;
	}

	public List<purchaseEntryItemsList> getPurchaseEntryItemsList() {
		return purchaseEntryItemsList;
	}

	public void setPurchaseEntryItemsList(List<purchaseEntryItemsList> purchaseEntryItemsList) {
		this.purchaseEntryItemsList = purchaseEntryItemsList;
	}

	public List<PurchaseEntryOpenPO> getPurchaseEntryOpenPOList() {
		return purchaseEntryOpenPOList;
	}

	public void setPurchaseEntryOpenPOList(List<PurchaseEntryOpenPO> purchaseEntryOpenPOList) {
		this.purchaseEntryOpenPOList = purchaseEntryOpenPOList;
	}

	public boolean isCalcExtraCess() {
		return calcExtraCess;
	}

	public void setCalcExtraCess(boolean calcExtraCess) {
		this.calcExtraCess = calcExtraCess;
	}

	public boolean isItemAvailable() {
		return itemAvailable;
	}

	public void setItemAvailable(boolean itemAvailable) {
		this.itemAvailable = itemAvailable;
	}

	@XmlElement
    private List<purchaseOrderReturnHdrList> purchaseOrderReturnHdrList;


    @XmlElement
    private String gstRegistrationType;

    @XmlElement
    private List<purchaseEntryItemsList> purchaseEntryItemsList;

    @XmlElement
    private List<PurchaseEntryOpenPO> purchaseEntryOpenPOList;

    @XmlElement
    private boolean calcExtraCess;

    @XmlElement
    private boolean itemAvailable;
    
}
