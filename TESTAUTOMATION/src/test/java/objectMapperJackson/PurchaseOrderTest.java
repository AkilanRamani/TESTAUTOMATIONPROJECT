package objectMapperJackson;

import java.util.Date;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonFormat;

public class PurchaseOrderTest {
	
	private String buttonCaption;
    private int targetOutletId;
    private int shipToOutletId;
    private String locationId;

    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd")
    private Date expiryDate;

    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "dd/MM/yyyy")
    private Date poDate;

    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd")
    private Date deliveryDate;

    private String supplierId;
    private String poRemarks;
    private String poType;
    private int categoryId;
    private double freightCharge;
    private String cashDiscPerc;
    private double cashDiscAmount;
    private double cessAmount;
    private double cessPerc;
    private double edCessAmount;
    private double edCessPerc;
    private double addiEdCessAmount;
    private double addiEdCessPerc;
    private double exciseDutyAmount;
    private double exciseDutyPerc;
    private double packAmount;
    private double extraCessAmount;
    private String poNo;
    private double poAmount;

    private List<ItemDetails> itemDetails;
    private String[] storeAllocation = new String[0];

    // Getters and setters

    public String getButtonCaption() {
        return buttonCaption;
    }

    public void setButtonCaption(String buttonCaption) {
        this.buttonCaption = buttonCaption;
    }

    public int getTargetOutletId() {
        return targetOutletId;
    }

    public void setTargetOutletId(int targetOutletId) {
        this.targetOutletId = targetOutletId;
    }

    public int getShipToOutletId() {
        return shipToOutletId;
    }

    public void setShipToOutletId(int shipToOutletId) {
        this.shipToOutletId = shipToOutletId;
    }

    public String getLocationId() {
        return locationId;
    }

    public void setLocationId(String locationId) {
        this.locationId = locationId;
    }

    public Date getExpiryDate() {
        return expiryDate;
    }

    public void setExpiryDate(Date expiryDate) {
        this.expiryDate = expiryDate;
    }

    public Date getPoDate() {
        return poDate;
    }

    public void setPoDate(Date poDate) {
        this.poDate = poDate;
    }

    public Date getDeliveryDate() {
        return deliveryDate;
    }

    public void setDeliveryDate(Date deliveryDate) {
        this.deliveryDate = deliveryDate;
    }

    public String getSupplierId() {
        return supplierId;
    }

    public void setSupplierId(String supplierId) {
        this.supplierId = supplierId;
    }

    public String getPoRemarks() {
        return poRemarks;
    }

    public void setPoRemarks(String poRemarks) {
        this.poRemarks = poRemarks;
    }

    public String getPoType() {
        return poType;
    }

    public void setPoType(String poType) {
        this.poType = poType;
    }

    public int getCategoryId() {
        return categoryId;
    }

    public void setCategoryId(int categoryId) {
        this.categoryId = categoryId;
    }

    public double getFreightCharge() {
        return freightCharge;
    }

    public void setFreightCharge(double freightCharge) {
        this.freightCharge = freightCharge;
    }

    public String getCashDiscPerc() {
        return cashDiscPerc;
    }

    public void setCashDiscPerc(String cashDiscPerc) {
        this.cashDiscPerc = cashDiscPerc;
    }

    public double getCashDiscAmount() {
        return cashDiscAmount;
    }

    public void setCashDiscAmount(double cashDiscAmount) {
        this.cashDiscAmount = cashDiscAmount;
    }

    public double getCessAmount() {
        return cessAmount;
    }

    public void setCessAmount(double cessAmount) {
        this.cessAmount = cessAmount;
    }

    public double getCessPerc() {
        return cessPerc;
    }

    public void setCessPerc(double cessPerc) {
        this.cessPerc = cessPerc;
    }

    public double getEdCessAmount() {
        return edCessAmount;
    }

    public void setEdCessAmount(double edCessAmount) {
        this.edCessAmount = edCessAmount;
    }

    public double getEdCessPerc() {
        return edCessPerc;
    }

    public void setEdCessPerc(double edCessPerc) {
        this.edCessPerc = edCessPerc;
    }

    public double getAddiEdCessAmount() {
        return addiEdCessAmount;
    }

    public void setAddiEdCessAmount(double addiEdCessAmount) {
        this.addiEdCessAmount = addiEdCessAmount;
    }

    public double getAddiEdCessPerc() {
        return addiEdCessPerc;
    }

    public void setAddiEdCessPerc(double addiEdCessPerc) {
        this.addiEdCessPerc = addiEdCessPerc;
    }

    public double getExciseDutyAmount() {
        return exciseDutyAmount;
    }

    public void setExciseDutyAmount(double exciseDutyAmount) {
        this.exciseDutyAmount = exciseDutyAmount;
    }

    public double getExciseDutyPerc() {
        return exciseDutyPerc;
    }

    public void setExciseDutyPerc(double exciseDutyPerc) {
        this.exciseDutyPerc = exciseDutyPerc;
    }

    public double getPackAmount() {
        return packAmount;
    }

    public void setPackAmount(double packAmount) {
        this.packAmount = packAmount;
    }

    public double getExtraCessAmount() {
        return extraCessAmount;
    }

    public void setExtraCessAmount(double extraCessAmount) {
        this.extraCessAmount = extraCessAmount;
    }

    public String getPoNo() {
        return poNo;
    }

    public void setPoNo(String poNo) {
        this.poNo = poNo;
    }

    public double getPoAmount() {
        return poAmount;
    }

    public void setPoAmount(double poAmount) {
        this.poAmount = poAmount;
    }

    public List<ItemDetails> getItemDetails() {
        return itemDetails;
    }

    public void setItemDetails(List<ItemDetails> itemDetails) {
        this.itemDetails = itemDetails;
    }

    public String[] getStoreAllocation() {
        return storeAllocation;
    }

    public void setStoreAllocation(String[] storeAllocation) {
        this.storeAllocation = storeAllocation;
    }

    public static class ItemDetails {

        private int cpId;
        private long itemCode;
        private double costPrice;
        private int uomQty;
        private String uomType;
        private int convFactor;
        private String purchaseDiscPerc;
        private double purchaseDiscAmount;
        private double sellingPrice;
        private double mrp;
        private int freeQty;
        private double tax;
        private double taxAmount;
        private double amount;
        private double surchargePerc;
        private double surchargeAmount;
        private double additionalTaxPerc;
        private double additionalTaxAmount;
        private double cessPerc;
        private double cessAmount;
        private double edCessPerc;
        private double edCessAmount;
        private double addiEdCessPerc;
        private double addiEdCessAmount;
        private double extraCessAmount;
        private double exciseDutyPerc;
        private double exciseDutyAmount;
        private double packAmount;
        private int formulaId;
        private String combinationId;
        private double saletaxPerc;
        private double cpFreightCharge;
        private int orderQty;
        private double cashDiscAmount;
        private double margin;
        private double netOrderRate;
        private int gstTaxCode;

        // Getters and setters for ItemDetails class
        // (Omitted for brevity)
        public int getCpId() {
            return cpId;
        }

        public void setCpId(int cpId) {
            this.cpId = cpId;
        }

        public long getItemCode() {
            return itemCode;
        }

        public void setItemCode(long itemCode) {
            this.itemCode = itemCode;
        }

        public double getCostPrice() {
            return costPrice;
        }

        public void setCostPrice(double costPrice) {
            this.costPrice = costPrice;
        }

        public int getUomQty() {
            return uomQty;
        }

        public void setUomQty(int uomQty) {
            this.uomQty = uomQty;
        }

        public String getUomType() {
            return uomType;
        }

        public void setUomType(String uomType) {
            this.uomType = uomType;
        }

        public int getConvFactor() {
            return convFactor;
        }

        public void setConvFactor(int convFactor) {
            this.convFactor = convFactor;
        }

        public String getPurchaseDiscPerc() {
            return purchaseDiscPerc;
        }

        public void setPurchaseDiscPerc(String purchaseDiscPerc) {
            this.purchaseDiscPerc = purchaseDiscPerc;
        }

        public double getPurchaseDiscAmount() {
            return purchaseDiscAmount;
        }

        public void setPurchaseDiscAmount(double purchaseDiscAmount) {
            this.purchaseDiscAmount = purchaseDiscAmount;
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

        public int getFreeQty() {
            return freeQty;
        }

        public void setFreeQty(int freeQty) {
            this.freeQty = freeQty;
        }

        public double getTax() {
            return tax;
        }

        public void setTax(double tax) {
            this.tax = tax;
        }

        public double getTaxAmount() {
            return taxAmount;
        }

        public void setTaxAmount(double taxAmount) {
            this.taxAmount = taxAmount;
        }

        public double getAmount() {
            return amount;
        }

        public void setAmount(double amount) {
            this.amount = amount;
        }

        public double getSurchargePerc() {
            return surchargePerc;
        }

        public void setSurchargePerc(double surchargePerc) {
            this.surchargePerc = surchargePerc;
        }

        public double getSurchargeAmount() {
            return surchargeAmount;
        }

        public void setSurchargeAmount(double surchargeAmount) {
            this.surchargeAmount = surchargeAmount;
        }

        public double getAdditionalTaxPerc() {
            return additionalTaxPerc;
        }

        public void setAdditionalTaxPerc(double additionalTaxPerc) {
            this.additionalTaxPerc = additionalTaxPerc;
        }

        public double getAdditionalTaxAmount() {
            return additionalTaxAmount;
        }

        public void setAdditionalTaxAmount(double additionalTaxAmount) {
            this.additionalTaxAmount = additionalTaxAmount;
        }

        public double getCessPerc() {
            return cessPerc;
        }

        public void setCessPerc(double cessPerc) {
            this.cessPerc = cessPerc;
        }

        public double getCessAmount() {
            return cessAmount;
        }

        public void setCessAmount(double cessAmount) {
            this.cessAmount = cessAmount;
        }

        public double getEdCessPerc() {
            return edCessPerc;
        }

        public void setEdCessPerc(double edCessPerc) {
            this.edCessPerc = edCessPerc;
        }

        public double getEdCessAmount() {
            return edCessAmount;
        }

        public void setEdCessAmount(double edCessAmount) {
            this.edCessAmount = edCessAmount;
        }

        public double getAddiEdCessPerc() {
            return addiEdCessPerc;
        }

        public void setAddiEdCessPerc(double addiEdCessPerc) {
            this.addiEdCessPerc = addiEdCessPerc;
        }

        public double getAddiEdCessAmount() {
            return addiEdCessAmount;
        }

        public void setAddiEdCessAmount(double addiEdCessAmount) {
            this.addiEdCessAmount = addiEdCessAmount;
        }

        public double getExtraCessAmount() {
            return extraCessAmount;
        }

        public void setExtraCessAmount(double extraCessAmount) {
            this.extraCessAmount = extraCessAmount;
        }

        public double getExciseDutyPerc() {
            return exciseDutyPerc;
        }

        public void setExciseDutyPerc(double exciseDutyPerc) {
            this.exciseDutyPerc = exciseDutyPerc;
        }

        public double getExciseDutyAmount() {
            return exciseDutyAmount;
        }

        public void setExciseDutyAmount(double exciseDutyAmount) {
            this.exciseDutyAmount = exciseDutyAmount;
        }

        public double getPackAmount() {
            return packAmount;
        }

        public void setPackAmount(double packAmount) {
            this.packAmount = packAmount;
        }

        public int getFormulaId() {
            return formulaId;
        }

        public void setFormulaId(int formulaId) {
            this.formulaId = formulaId;
        }

        public String getCombinationId() {
            return combinationId;
        }

        public void setCombinationId(String combinationId) {
            this.combinationId = combinationId;
        }

        public double getSaletaxPerc() {
            return saletaxPerc;
        }

        public void setSaletaxPerc(double saletaxPerc) {
            this.saletaxPerc = saletaxPerc;
        }

        public double getCpFreightCharge() {
            return cpFreightCharge;
        }

        public void setCpFreightCharge(double cpFreightCharge) {
            this.cpFreightCharge = cpFreightCharge;
        }

        public int getOrderQty() {
            return orderQty;
        }

        public void setOrderQty(int orderQty) {
            this.orderQty = orderQty;
        }

        public double getCashDiscAmount() {
            return cashDiscAmount;
        }

        public void setCashDiscAmount(double cashDiscAmount) {
            this.cashDiscAmount = cashDiscAmount;
        }

        public double getMargin() {
            return margin;
        }

        public void setMargin(double margin) {
            this.margin = margin;
        }

        public double getNetOrderRate() {
            return netOrderRate;
        }

        public void setNetOrderRate(double netOrderRate) {
            this.netOrderRate = netOrderRate;
        }

        public int getGstTaxCode() {
            return gstTaxCode;
        }

        public void setGstTaxCode(int gstTaxCode) {
            this.gstTaxCode = gstTaxCode;
        }
    }
}
