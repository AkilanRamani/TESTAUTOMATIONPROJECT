package objectMapperJackson;

import com.fasterxml.jackson.annotation.JsonView;

public class PurchaseOrderGrnApproval {
	
	 @JsonView(Views.PublicView.class)
	    private int grnPk;

	    @JsonView(Views.PublicView.class)
	    private String grnNo;

	    @JsonView(Views.PublicView.class)
	    private String approvalInvoiceNo;

	    @JsonView(Views.PublicView.class)
	    private String approvalInvoiceDate;

	    @JsonView(Views.PublicView.class)
	    private String approvalInvoiceRemarks;

	    @JsonView(Views.PublicView.class)
	    private int outletId;

	    @JsonView(Views.PublicView.class)
	    private int approvalStatus;

	    @JsonView(Views.PublicView.class)
	    private String approvalRemarks;

	    // Getters and setters for all fields
	    public int getGrnPk() {
	        return grnPk;
	    }

	    public void setGrnPk(int grnPk) {
	        this.grnPk = grnPk;
	    }

	    public String getGrnNo() {
	        return grnNo;
	    }

	    public void setGrnNo(String grnNo) {
	        this.grnNo = grnNo;
	    }

	    public String getApprovalInvoiceNo() {
	        return approvalInvoiceNo;
	    }

	    public void setApprovalInvoiceNo(String approvalInvoiceNo) {
	        this.approvalInvoiceNo = approvalInvoiceNo;
	    }

	    public String getApprovalInvoiceDate() {
	        return approvalInvoiceDate;
	    }

	    public void setApprovalInvoiceDate(String approvalInvoiceDate) {
	        this.approvalInvoiceDate = approvalInvoiceDate;
	    }

	    public String getApprovalInvoiceRemarks() {
	        return approvalInvoiceRemarks;
	    }

	    public void setApprovalInvoiceRemarks(String approvalInvoiceRemarks) {
	        this.approvalInvoiceRemarks = approvalInvoiceRemarks;
	    }

	    public int getOutletId() {
	        return outletId;
	    }

	    public void setOutletId(int outletId) {
	        this.outletId = outletId;
	    }

	    public int getApprovalStatus() {
	        return approvalStatus;
	    }

	    public void setApprovalStatus(int approvalStatus) {
	        this.approvalStatus = approvalStatus;
	    }

	    public String getApprovalRemarks() {
	        return approvalRemarks;
	    }

	    public void setApprovalRemarks(String approvalRemarks) {
	        this.approvalRemarks = approvalRemarks;
	    }

}
