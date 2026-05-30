package Payment;

public class NPay extends Pay {
	
	@Override
	public void pay(double amt) {
		System.out.println("NetBanking Payment successfull...");
		System.out.println("Amount Paid: "+amt);
		}

}
