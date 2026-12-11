class PosApp{

	public static void main(String[] args){
		Product[] products = {
			new Product("Coke Mismo", 20.00, 3),
			new Product("Pancit Canton", 18.50, 2),
			new Product("Bread Loaf", 65.00, 1)
		};

		double total = 0;
		for(Product d : products){
			d.displayInfo();
		}
		System.out.println();
		for(Product c : products){
			total += c.getSubtotal();
		}
		System.out.printf("TOTAL: PHP %.2f%n", total);
		
	}
}