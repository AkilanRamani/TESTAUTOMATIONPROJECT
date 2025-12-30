package tests;


public class Offer {

	@Override
	public String toString() {
		return "Offer [newOfferName=" + newOfferName + "]";
	}

	public Offer() {
		super();
	}

	public Offer(String newOfferName) {
		
		this.newOfferName = newOfferName;
	}

	private String newOfferName;

	public String getNewOfferName() {
		return newOfferName;
	}

	public void setNewOfferName(String newOfferName) {
		this.newOfferName = newOfferName;
	}
	
	
	
	
}
