package Payment;

public class UPay extends Pay {
	
	@Override
	public void pay(double amt) {
		System.out.println("UPI Payment successfull...");
		System.out.println("Amount Paid: "+amt);
		}

}
