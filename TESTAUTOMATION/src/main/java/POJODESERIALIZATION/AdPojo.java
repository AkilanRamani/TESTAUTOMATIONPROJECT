package POJODESERIALIZATION;

public class AdPojo {

	

	@Override
	public String toString() {
		return "AdPojo [url=" + url + ", text=" + text + "]";
	}
	public String getUrl() {
		return url;
	}
	public void setUrl(String url) {
		this.url = url;
	}
	public String getText() {
		return text;
	}
	public void setText(String text) {
		this.text = text;
	}
	private String url;
	private String text;
}

