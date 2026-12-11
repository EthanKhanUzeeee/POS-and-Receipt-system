class PosApp{

	public static void main(String[] args){
		Product[] products = {
			new Product("Coke Mismo", 20.00, 3),
			new Product("Pancit Canton", 18.50, 2),
			new Product("Bread Loaf", 65.00, 1)
		};

		DiscountedProduct p1 = new DiscountedProduct("Rice 5kg", 280.00, 1, 0.10);

		double total = 0;
		for(Product d : products){
			d.displayInfo();
		}
		System.out.println();
		for(Product c : products){
			total += c.getSubtotal();
		}
		System.out.printf("TOTAL: PHP %.2f%n", total);
		
		System.out.println();
		p1.displayInfo();
		p1.displayDiscount();
		
	}
}