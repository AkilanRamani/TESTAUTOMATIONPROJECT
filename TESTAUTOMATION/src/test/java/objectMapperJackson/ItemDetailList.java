package objectMapperJackson;

import com.fasterxml.jackson.annotation.JsonProperty;

public class ItemDetailList {
	
	 @JsonProperty("cp_id")
	    private int cpId;

	    @JsonProperty("itemCode")
	    private int itemCode;

	    @JsonProperty("costPrice")
	    private double costPrice;

	    @JsonProperty("uomQty")
	    private double uomQty;

	    @JsonProperty("uomType")
	    private String uomType;

	    @JsonProperty("convFactor")
	    private double convFactor;

	    @JsonProperty("purchaseDiscPerc")
	    private double purchaseDiscPerc;

	    @JsonProperty("purchaseDiscAmount")
	    private double purchaseDiscAmount;

	    @JsonProperty("sellingPrice")
	    private double sellingPrice;

	    @JsonProperty("mrp")
	    private double mrp;

	    @JsonProperty("freeQty")
	    private double freeQty;

	    @JsonProperty("tax")
	    private double tax;

	    @JsonProperty("taxAmount")
	    private double taxAmount;

	    @JsonProperty("amount")
	    private double amount;

	    @JsonProperty("surchargePerc")
	    private double surchargePerc;

	    @JsonProperty("surchargeAmount")
	    private double surchargeAmount;

	    @JsonProperty("additionalTaxPerc")
	    private double additionalTaxPerc;

	    @JsonProperty("additionalTaxAmount")
	    private double additionalTaxAmount;

	    @JsonProperty("cessPerc")
	    private double cessPerc;

	    @JsonProperty("cessAmount")
	    private double cessAmount;

	    @JsonProperty("edCessPerc")
	    private double edCessPerc;

	    @JsonProperty("edCessAmount")
	    private double edCessAmount;

	    @JsonProperty("addiEdCessPerc")
	    private double addiEdCessPerc;

	    @JsonProperty("addiEdCessAmount")
	    private double addiEdCessAmount;

	    @JsonProperty("extraCessAmount")
	    private double extraCessAmount;

	    @JsonProperty("exciseDutyPerc")
	    private double exciseDutyPerc;

	    @JsonProperty("exciseDutyAmount")
	    private double exciseDutyAmount;

	    @JsonProperty("packAmount")
	    private double packAmount;

	    @JsonProperty("formulaId")
	    private int formulaId;

	    @JsonProperty("combinationId")
	    private String combinationId;

	    @JsonProperty("saletaxPerc")
	    private double saletaxPerc;

	    @JsonProperty("cpFreightCharge")
	    private double cpFreightCharge;

	    @JsonProperty("orderQty")
	    private double orderQty;

	    @JsonProperty("cashDiscAmount")
	    private double cashDiscAmount;

	    @JsonProperty("margin")
	    private double margin;

	    @JsonProperty("netOrderRate")
	    private double netOrderRate;

	    @JsonProperty("gstTaxCode")
	    private int gstTaxCode;

		public int getCpId() {
			return cpId;
		}

		public void setCpId(int cpId) {
			this.cpId = cpId;
		}

		public int getItemCode() {
			return itemCode;
		}

		public void setItemCode(int itemCode) {
			this.itemCode = itemCode;
		}

		public double getCostPrice() {
			return costPrice;
		}

		public void setCostPrice(double costPrice) {
			this.costPrice = costPrice;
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

		public double getFreeQty() {
			return freeQty;
		}

		public void setFreeQty(double freeQty) {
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

		public double getOrderQty() {
			return orderQty;
		}

		public void setOrderQty(double orderQty) {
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
