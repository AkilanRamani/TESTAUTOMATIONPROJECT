package objectMapperJackson;

import java.util.List;

public class Payload {
	 @Override
	public String toString() {
		return "Payload [itemMinMaxDetailsList=" + itemMinMaxDetailsList + ", outletId=" + outletId + "]";
	}

	private List<ItemMinMaxDetail> itemMinMaxDetailsList;
	    private int outletId;
	    
	    public Payload() {}


	    // Constructor
	    public Payload(List<ItemMinMaxDetail> itemMinMaxDetailsList, int outletId) {
	        this.itemMinMaxDetailsList = itemMinMaxDetailsList;
	        this.outletId = outletId;
	    }

		public List<ItemMinMaxDetail> getItemMinMaxDetailsList() {
			return itemMinMaxDetailsList;
		}

		public void setItemMinMaxDetailsList(List<ItemMinMaxDetail> itemMinMaxDetailsList) {
			this.itemMinMaxDetailsList = itemMinMaxDetailsList;
		}

		public int getOutletId() {
			return outletId;
		}

		public void setOutletId(int outletId) {
			this.outletId = outletId;
		}
	    
	    

}
