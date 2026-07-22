	
public class BalanceDeposite {
	public static void main(String[] args) {
	

	double balance = 5000.00;
	double deposite= 1200.50;
	double withdraws = 750.25;
	double interest = 1.5;

	balance = balance + deposite;
	balance = balance - withdraws;
	balance = balance * 1.5;


	System.out.printf("the final balance is: %.2f ", balance);




	}



   }
