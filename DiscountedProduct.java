class DiscountedProduct extends Product{

	private double discountRate;
	
	public DiscountedProduct(String name, double price, int quantity, double discountRate){
		super(name, price, quantity);
		this.discountRate = discountRate;
	}

	public double getDiscountRate(){
		return discountRate;
	}

	public double getDiscountAmount(){
		return super.getSubtotal() * discountRate;
	}

	public void displayDiscount(){
		System.out.printf("  Discount (%.0f%%): -PHP %.2f%n", getDiscountRate() * 100, getDiscountAmount());
	}

	@Override
	public double getSubtotal(){
		return super.getSubtotal() * (1 - discountRate);
	}

	@Override
	public void displayInfo(){
		super.displayInfo();
		displayDiscount();
	}

}
	