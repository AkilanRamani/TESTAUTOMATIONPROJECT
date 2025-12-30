package objectMapperJackson;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;

@XmlAccessorType(XmlAccessType.FIELD)

public class purchaseEntryItemsList {
	
	 @XmlElement
	    private int cp_id;

	    @XmlElement
	    private int itemCode;

	    @XmlElement
	    private int freeQty;

	    public purchaseEntryItemsList() {
			super();
		}

		public purchaseEntryItemsList(int cp_id, int itemCode, int freeQty, double orderRate, double purchaseDiscPerc,
				double purchaseDiscAmount, double tax, double taxAmount, double amount, double netOrderRate, double mrp,
				double sellingPrice, double margin, double cashDiscAmount, double orderQty, double cpFreightCharge,
				double saletaxPerc, String combinationId, double profit, int formulaId, double surchargePerc,
				double surchargeAmount, double additionalTaxAmount, double additionalTaxPerc, double cessAmount,
				double cessPerc, double edCessAmount, double edCessPerc, double addiEdCessAmount, double addiEdCessPerc,
				double extraCessAmount, double exciseDutyAmount, double exciseDutyPerc, double packAmount,
				double uomQty, String uomType, double convFactor, double costPrice, double tempCostPrice,
				int gstTaxCode, String itemName, int supPurType, double suggestedQty, double uomPackUnit, double qty,
				double netCost, double costDiscPerc, double costDiscAmt, int openPO, int decimalPoint, double salesTax,
				double netAmt, int outletId, double rordQty, double itemMaxStock, double combMargin,
				boolean ingredient) {
			super();
			this.cp_id = cp_id;
			this.itemCode = itemCode;
			this.freeQty = freeQty;
			this.orderRate = orderRate;
			this.purchaseDiscPerc = purchaseDiscPerc;
			this.purchaseDiscAmount = purchaseDiscAmount;
			this.tax = tax;
			this.taxAmount = taxAmount;
			this.amount = amount;
			this.netOrderRate = netOrderRate;
			this.mrp = mrp;
			this.sellingPrice = sellingPrice;
			this.margin = margin;
			this.cashDiscAmount = cashDiscAmount;
			this.orderQty = orderQty;
			this.cpFreightCharge = cpFreightCharge;
			this.saletaxPerc = saletaxPerc;
			this.combinationId = combinationId;
			this.profit = profit;
			this.formulaId = formulaId;
			this.surchargePerc = surchargePerc;
			this.surchargeAmount = surchargeAmount;
			this.additionalTaxAmount = additionalTaxAmount;
			this.additionalTaxPerc = additionalTaxPerc;
			this.cessAmount = cessAmount;
			this.cessPerc = cessPerc;
			this.edCessAmount = edCessAmount;
			this.edCessPerc = edCessPerc;
			this.addiEdCessAmount = addiEdCessAmount;
			this.addiEdCessPerc = addiEdCessPerc;
			this.extraCessAmount = extraCessAmount;
			this.exciseDutyAmount = exciseDutyAmount;
			this.exciseDutyPerc = exciseDutyPerc;
			this.packAmount = packAmount;
			this.uomQty = uomQty;
			this.uomType = uomType;
			this.convFactor = convFactor;
			this.costPrice = costPrice;
			this.tempCostPrice = tempCostPrice;
			this.gstTaxCode = gstTaxCode;
			this.itemName = itemName;
			this.supPurType = supPurType;
			this.suggestedQty = suggestedQty;
			this.uomPackUnit = uomPackUnit;
			this.qty = qty;
			this.netCost = netCost;
			this.costDiscPerc = costDiscPerc;
			this.costDiscAmt = costDiscAmt;
			this.openPO = openPO;
			this.decimalPoint = decimalPoint;
			this.salesTax = salesTax;
			this.netAmt = netAmt;
			this.outletId = outletId;
			this.rordQty = rordQty;
			this.itemMaxStock = itemMaxStock;
			this.combMargin = combMargin;
			this.ingredient = ingredient;
		}

		@XmlElement
	    private double orderRate;

	    @XmlElement
	    private double purchaseDiscPerc;

	    @XmlElement
	    private double purchaseDiscAmount;

	    @XmlElement
	    private double tax;

	    @XmlElement
	    private double taxAmount;

	    @XmlElement
	    private double amount;

	    @XmlElement
	    private double netOrderRate;

	    @XmlElement
	    private double mrp;

	    @XmlElement
	    private double sellingPrice;

	    @XmlElement
	    private double margin;

	    @XmlElement
	    private double cashDiscAmount;

	    @XmlElement
	    private double orderQty;

	    @XmlElement
	    private double cpFreightCharge;

	    @XmlElement
	    private double saletaxPerc;

	    @XmlElement
	    private String combinationId;

	    @XmlElement
	    private double profit;

	    @XmlElement
	    private int formulaId;

	    @XmlElement
	    private double surchargePerc;

	    @XmlElement
	    private double surchargeAmount;

	    @XmlElement
	    private double additionalTaxAmount;

	    @XmlElement
	    private double additionalTaxPerc;

	    @XmlElement
	    private double cessAmount;

	    @XmlElement
	    private double cessPerc;

	    @XmlElement
	    private double edCessAmount;

	    @XmlElement
	    private double edCessPerc;

	    @XmlElement
	    private double addiEdCessAmount;

	    @XmlElement
	    private double addiEdCessPerc;

	    @XmlElement
	    private double extraCessAmount;

	    @XmlElement
	    private double exciseDutyAmount;

	    @XmlElement
	    private double exciseDutyPerc;

	    @XmlElement
	    private double packAmount;

	    @XmlElement
	    private double uomQty;

	    @XmlElement
	    private String uomType;

	    @XmlElement
	    private double convFactor;

	    @XmlElement
	    private double costPrice;

	    @XmlElement
	    private double tempCostPrice;

	    @XmlElement
	    private int gstTaxCode;

	    @XmlElement
	    private String itemName;

	    @XmlElement
	    private int supPurType;

	    @XmlElement
	    private double suggestedQty;

	    @XmlElement
	    private double uomPackUnit;

	    @XmlElement
	    private double qty;

	    @XmlElement
	    private double netCost;

	    @XmlElement
	    private double costDiscPerc;

	    @XmlElement
	    private double costDiscAmt;

	    @XmlElement
	    private int openPO;

	    @XmlElement
	    private int decimalPoint;

	    @XmlElement
	    private double salesTax;

	    @XmlElement
	    private double netAmt;

	    @XmlElement
	    private int outletId;

	    @XmlElement
	    private double rordQty;

	    @XmlElement
	    private double itemMaxStock;

	    @XmlElement
	    private double combMargin;

	    @XmlElement
	    private boolean ingredient;

	    // Getters and Setters for each field
	    public int getCp_id() {
	        return cp_id;
	    }

	    public void setCp_id(int cp_id) {
	        this.cp_id = cp_id;
	    }

	    public int getItemCode() {
	        return itemCode;
	    }

	    public void setItemCode(int itemCode) {
	        this.itemCode = itemCode;
	    }

	    public int getFreeQty() {
	        return freeQty;
	    }

	    public void setFreeQty(int freeQty) {
	        this.freeQty = freeQty;
	    }

	    public double getOrderRate() {
	        return orderRate;
	    }

	    public void setOrderRate(double orderRate) {
	        this.orderRate = orderRate;
	    }

	    public double getPurchaseDiscPerc() {
	        return purchaseDiscPerc;
	    }

	    public void setPurchaseDiscPerc(double purchaseDiscPerc) {
	        this.purchaseDiscPerc = purchaseDiscPerc;
	    }

	    public double getPurchaseDiscAmount() {
	        return purchaseDiscAmount;
	    }

	    public void setPurchaseDiscAmount(double purchaseDiscAmount) {
	        this.purchaseDiscAmount = purchaseDiscAmount;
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

	    public double getNetOrderRate() {
	        return netOrderRate;
	    }

	    public void setNetOrderRate(double netOrderRate) {
	        this.netOrderRate = netOrderRate;
	    }

	    public double getMrp() {
	        return mrp;
	    }

	    public void setMrp(double mrp) {
	        this.mrp = mrp;
	    }

	    public double getSellingPrice() {
	        return sellingPrice;
	    }

	    public void setSellingPrice(double sellingPrice) {
	        this.sellingPrice = sellingPrice;
	    }

	    public double getMargin() {
	        return margin;
	    }

	    public void setMargin(double margin) {
	        this.margin = margin;
	    }

	    public double getCashDiscAmount() {
	        return cashDiscAmount;
	    }

	    public void setCashDiscAmount(double cashDiscAmount) {
	        this.cashDiscAmount = cashDiscAmount;
	    }

	    public double getOrderQty() {
	        return orderQty;
	    }

	    public void setOrderQty(double orderQty) {
	        this.orderQty = orderQty;
	    }

	    public double getCpFreightCharge() {
	        return cpFreightCharge;
	    }

	    public void setCpFreightCharge(double cpFreightCharge) {
	        this.cpFreightCharge = cpFreightCharge;
	    }

	    public double getSaletaxPerc() {
	        return saletaxPerc;
	    }

	    public void setSaletaxPerc(double saletaxPerc) {
	        this.saletaxPerc = saletaxPerc;
	    }

	    public String getCombinationId() {
	        return combinationId;
	    }

	    public void setCombinationId(String combinationId) {
	        this.combinationId = combinationId;
	    }

	    public double getProfit() {
	        return profit;
	    }

	    public void setProfit(double profit) {
	        this.profit = profit;
	    }

	    public int getFormulaId() {
	        return formulaId;
	    }

	    public void setFormulaId(int formulaId) {
	        this.formulaId = formulaId;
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

	    public double getAdditionalTaxAmount() {
	        return additionalTaxAmount;
	    }

	    public void setAdditionalTaxAmount(double additionalTaxAmount) {
	        this.additionalTaxAmount = additionalTaxAmount;
	    }

	    public double getAdditionalTaxPerc() {
	        return additionalTaxPerc;
	    }

	    public void setAdditionalTaxPerc(double additionalTaxPerc) {
	        this.additionalTaxPerc = additionalTaxPerc;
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

	    public double getExtraCessAmount() {
	        return extraCessAmount;
	    }

	    public void setExtraCessAmount(double extraCessAmount) {
	        this.extraCessAmount = extraCessAmount;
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

	    public double getUomQty() {
	        return uomQty;
	    }

	    public void setUomQty(double uomQty) {
	        this.uomQty = uomQty;
	    }

	    public String getUomType() {
	        return uomType;
	    }

	    public void setUomType(String uomType) {
	        this.uomType = uomType;
	    }

	    public double getConvFactor() {
	        return convFactor;
	    }

	    public void setConvFactor(double convFactor) {
	        this.convFactor = convFactor;
	    }

	    public double getCostPrice() {
	        return costPrice;
	    }

	    public void setCostPrice(double costPrice) {
	        this.costPrice = costPrice;
	    }

	    public double getTempCostPrice() {
	        return tempCostPrice;
	    }

	    public void setTempCostPrice(double tempCostPrice) {
	        this.tempCostPrice = tempCostPrice;
	    }

	    public int getGstTaxCode() {
	        return gstTaxCode;
	    }

	    public void setGstTaxCode(int gstTaxCode) {
	        this.gstTaxCode = gstTaxCode;
	    }

	    public String getItemName() {
	        return itemName;
	    }

	    public void setItemName(String itemName) {
	        this.itemName = itemName;
	    }

	    public int getSupPurType() {
	        return supPurType;
	    }

	    public void setSupPurType(int supPurType) {
	        this.supPurType = supPurType;
	    }

	    public double getSuggestedQty() {
	        return suggestedQty;
	    }

	    public void setSuggestedQty(double suggestedQty) {
	        this.suggestedQty = suggestedQty;
	    }

	    public double getUomPackUnit() {
	        return uomPackUnit;
	    }

	    public void setUomPackUnit(double uomPackUnit) {
	        this.uomPackUnit = uomPackUnit;
	    }

	    public double getQty() {
	        return qty;
	    }

	    public void setQty(double qty) {
	        this.qty = qty;
	    }

	    public double getNetCost() {
	        return netCost;
	    }

	    public void setNetCost(double netCost) {
	        this.netCost = netCost;
	    }

	    public double getCostDiscPerc() {
	        return costDiscPerc;
	    }

	    public void setCostDiscPerc(double costDiscPerc) {
	        this.costDiscPerc = costDiscPerc;
	    }

	    public double getCostDiscAmt() {
	        return costDiscAmt;
	    }

	    public void setCostDiscAmt(double costDiscAmt) {
	        this.costDiscAmt = costDiscAmt;
	    }

	    public int getOpenPO() {
	        return openPO;
	    }

	    public void setOpenPO(int openPO) {
	        this.openPO = openPO;
	    }

	    public int getDecimalPoint() {
	        return decimalPoint;
	    }

	    public void setDecimalPoint(int decimalPoint) {
	        this.decimalPoint = decimalPoint;
	    }

	    public double getSalesTax() {
	        return salesTax;
	    }

	    public void setSalesTax(double salesTax) {
	        this.salesTax = salesTax;
	    }

	    public double getNetAmt() {
	        return netAmt;
	    }

	    public void setNetAmt(double netAmt) {
	        this.netAmt = netAmt;
	    }

	    public int getOutletId() {
	        return outletId;
	    }

	    public void setOutletId(int outletId) {
	        this.outletId = outletId;
	    }

	    public double getRordQty() {
	        return rordQty;
	    }

	    public void setRordQty(double rordQty) {
	        this.rordQty = rordQty;
	    }

	    public double getItemMaxStock() {
	        return itemMaxStock;
	    }

	    public void setItemMaxStock(double itemMaxStock) {
	        this.itemMaxStock = itemMaxStock;
	    }

	    public double getCombMargin() {
	        return combMargin;
	    }

	    public void setCombMargin(double combMargin) {
	        this.combMargin = combMargin;
	    }

	    public boolean isIngredient() {
	        return ingredient;
	    }

	    public void setIngredient(boolean ingredient) {
	        this.ingredient = ingredient;
	    }

}
