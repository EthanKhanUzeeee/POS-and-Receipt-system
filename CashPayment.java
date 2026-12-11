public class CashPayment implements Payment{
	
	private double cashGiven;
	
	public CashPayment(double cashGiven){
		this.cashGiven = cashGiven;
	}

	@Override
	public double pay(double amount){
		return cashGiven - amount;
	}
	
	@Override
	public String getMethodName(){
		return "Cash";
	}
	
}