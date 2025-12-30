package objectMapperJackson;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonUnwrapped;

public class PurchaseApproval {
	
	private int grnPk;
    private String grnNo;

    @JsonUnwrapped
    private ApprovalDetails approvalDetails;

    // Getters and Setters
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

    public ApprovalDetails getApprovalDetails() {
        return approvalDetails;
    }

    public void setApprovalDetails(ApprovalDetails approvalDetails) {
        this.approvalDetails = approvalDetails;
    }

    // Inner Class to Hold Approval Details
    public static class ApprovalDetails {

        private String approvalInvoiceNo;

        @JsonFormat(pattern = "yyyy-MM-dd")
        private String approvalInvoiceDate;
        
        private String approvalInvoiceRemarks;
        private int outletId;
        private int approvalStatus;
        private String approvalRemarks;

        // Getters and Setters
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

}
