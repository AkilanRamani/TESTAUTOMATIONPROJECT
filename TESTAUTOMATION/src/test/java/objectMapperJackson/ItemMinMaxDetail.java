package objectMapperJackson;

public class ItemMinMaxDetail {
	
	   private int min;
	    private int max;
	    private int itemCode;
	    private String itemName;

	    public ItemMinMaxDetail() {
	    	
	    }
	    @Override
		public String toString() {
			return "ItemMinMaxDetail [min=" + min + ", max=" + max + ", itemCode=" + itemCode + ", itemName=" + itemName
					+ "]";
		}
		// Constructor
	    public ItemMinMaxDetail(int min, int max, int itemCode, String itemName) {
	        this.min = min;
	        this.max = max;
	        this.itemCode = itemCode;
	        this.itemName = itemName;
	    }

		public int getMin() {
			return min;
		}

		public void setMin(int min) {
			this.min = min;
		}

		public int getMax() {
			return max;
		}

		public void setMax(int max) {
			this.max = max;
		}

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
	    

}
