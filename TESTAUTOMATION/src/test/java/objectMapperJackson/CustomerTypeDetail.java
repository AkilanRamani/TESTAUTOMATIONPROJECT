package objectMapperJackson;

public class CustomerTypeDetail {
	
	 private int customerTypeId;
	    private String customerTypeName;
	    private int isApplicable;
		public int getCustomerTypeId() {
			return customerTypeId;
		}
		public void setCustomerTypeId(int customerTypeId) {
			this.customerTypeId = customerTypeId;
		}
		public String getCustomerTypeName() {
			return customerTypeName;
		}
		public void setCustomerTypeName(String customerTypeName) {
			this.customerTypeName = customerTypeName;
		}
		public int getIsApplicable() {
			return isApplicable;
		}
		public void setIsApplicable(int isApplicable) {
			this.isApplicable = isApplicable;
		}


}
