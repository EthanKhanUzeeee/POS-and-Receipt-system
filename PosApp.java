class PosApp{

	public static void main(String[] args){
		Product[] products = {
			new Product("Coke Mismo", 20.00, 3),
			new Product("Pancit Canton", 18.50, 2),
			new Product("Bread Loaf", 65.00, 1),
			new DiscountedProduct("Rice 5kg", 280.00, 1, 0.10)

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

		Payment payment = new CashPayment(500.00);
		Payment payment2 = new GcashPayment("09171234567");
		payment.pay(total);
		payment2.pay(total);
		
		System.out.println("Payment method: " + payment.getMethodName() + "\n" +
				   "Change: PHP" + payment.pay(total));

		System.out.println();

		System.out.println("Payment method: " + payment2.getMethodName() + "\n" +
				   "Change: PHP" + payment2.pay(total));
		
	}
}