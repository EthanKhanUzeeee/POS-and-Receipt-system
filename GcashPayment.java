public class GcashPayment implements Payment{
	
	private String mobileNumber;

	GcashPayment(String mobileNumber){
		this.mobileNumber = mobileNumber;
	}

	@Override
	public double pay(double amount){
		return 0;
	}

	@Override
	public String getMethodName(){
		return "GCash (" + mobileNumber + ")";
	}
}