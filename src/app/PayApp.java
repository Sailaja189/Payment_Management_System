package app;

import java.util.*;
import Payment.Pay;
import Payment.CPay;
import Payment.UPay;
import Payment.NPay;

public class PayApp {
	public static void main(String args[]) {
		
		Scanner s = new Scanner(System.in);
		
		System.out.println("!..**** PAYMENT SYSTEM ****..!");
		System.out.println("1.UPI Payment");
		System.out.println("2.Card Payment");
		System.out.println("3.NetBanking\n");
		
		System.out.print("Enter your choice: ");
		int ch = s.nextInt();
		System.out.print("Enter your Amount: ");
		double amt = s.nextDouble();
		
		Pay p = null;
		
		switch(ch) {
		case 1:
			p = new UPay();
			break;
		case 2:
			p = new CPay();
			break;
		case 3:
			p = new NPay();
			break;
		default: 
			System.out.println("Invalid Choices!...");
		}
		p.pay(amt);
		s.close();
	}

}
