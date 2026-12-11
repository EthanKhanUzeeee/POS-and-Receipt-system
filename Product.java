public class Product {

	private String name;
	private double price;
	private int quantity;

	public Product(String name, double price, int quantity){
		this.name = name;
		this.price = price;
		this.quantity = quantity;
	}

	public String getName() {
		return name;
	}
	
	public double getPrice() {
		return price;
	}

	public int getQuantity() {
		return quantity;
	}

	public double getSubtotal(){
		return price * quantity;

	}

	public void displayInfo(){
		System.out.printf("%-15s PHP %.2f x %d = PHP %.2f%n", getName(), getPrice(), getQuantity(), getSubtotal());
	}
}

