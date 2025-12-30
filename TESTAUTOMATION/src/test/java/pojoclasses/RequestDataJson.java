package pojoclasses;

import java.util.List;

public class RequestDataJson {
	private List<ItemData> itemData;
    private String processtype;
    private String sender;

    public RequestDataJson(List<ItemData> itemData, String processtype, String sender) {
        this.itemData = itemData;
        this.processtype = processtype;
        this.sender = sender;
    }
    // Getters and setters
    public List<ItemData> getItemData() {
        return itemData;
    }

    public void setItemData(List<ItemData> itemData) {
        this.itemData = itemData;
    }

    public String getProcesstype() {
        return processtype;
    }

    public void setProcesstype(String processtype) {
        this.processtype = processtype;
    }

    public String getSender() {
        return sender;
    }

    public void setSender(String sender) {
        this.sender = sender;
    }

    // toString method for debugging
    @Override
    public String toString() {
        return "RequestDataJson{" +
                "itemData=" + itemData +
                ", processtype='" + processtype + '\'' +
                ", sender='" + sender + '\'' +
                '}';
    }
}
