package objectMapperJackson;

public class ItemDetailsModelResponse {
	
	  private int purchaseDiscPerc;
      private int purchaseDiscAmount;
      private int uomQty;
      private String uomType;
      private int itemCode;
      private int costPrice;
      private int orderRate; // Added orderRate field
      private int orderQty;
      private int convFactor;

      // Getters and Setters
      public int getPurchaseDiscPerc() {
          return purchaseDiscPerc;
      }

      public void setPurchaseDiscPerc(int purchaseDiscPerc) {
          this.purchaseDiscPerc = purchaseDiscPerc;
      }

      public int getPurchaseDiscAmount() {
          return purchaseDiscAmount;
      }

      public void setPurchaseDiscAmount(int purchaseDiscAmount) {
          this.purchaseDiscAmount = purchaseDiscAmount;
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

      public int getItemCode() {
          return itemCode;
      }

      public void setItemCode(int itemCode) {
          this.itemCode = itemCode;
      }

      public int getCostPrice() {
          return costPrice;
      }

      public void setCostPrice(int costPrice) {
          this.costPrice = costPrice;
      }

      public int getOrderRate() {
          return orderRate;
      }

      public void setOrderRate(int orderRate) {
          this.orderRate = orderRate;
      }

      public int getOrderQty() {
          return orderQty;
      }

      public void setOrderQty(int orderQty) {
          this.orderQty = orderQty;
      }

      public int getConvFactor() {
          return convFactor;
      }

      public void setConvFactor(int convFactor) {
          this.convFactor = convFactor;
      }

	@Override
	public String toString() {
		return "ItemDetailsModelResponse [purchaseDiscPerc=" + purchaseDiscPerc + ", purchaseDiscAmount="
				+ purchaseDiscAmount + ", uomQty=" + uomQty + ", uomType=" + uomType + ", itemCode=" + itemCode
				+ ", costPrice=" + costPrice + ", orderRate=" + orderRate + ", orderQty=" + orderQty + ", convFactor="
				+ convFactor + "]";
	}
  }

