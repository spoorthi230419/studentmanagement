package javaprj.studentmanagement;

public class Product {
	private long prdId;
	private String prdName;
	private double prdPrice;
	private  double prdRating;
	private  double prdQty;
	public Product(long prdId, String prdName, double prdPrice, double prdRating, double prdQty) {
		super();
		this.prdId = prdId;
		this.prdName = prdName;
		this.prdPrice = prdPrice;
		this.prdRating = prdRating;
		this.prdQty = prdQty;
	}
	@Override
	public String toString() {
		return "Product [prdId=" + prdId + ", prdName=" + prdName + ", prdPrice=" + prdPrice + ", prdRating="
				+ prdRating + ", prdQty=" + prdQty + "]";
	}


}
