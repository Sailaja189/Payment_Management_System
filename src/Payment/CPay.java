package Payment;

public class CPay extends Pay {
	
	@Override
	public void pay(double amt) {
		System.out.println("Card Payment successfull...");
		System.out.println("Amount Paid: "+amt);
		}

}
