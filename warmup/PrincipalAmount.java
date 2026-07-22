 import java.util.Scanner;
 public class PrincipalAmount {
 	public static void main(String[] args) {

	Scanner input = new Scanner(System.in);
	System.out.print("enter principal: ");
	double principal = input.nextDouble();
	
	System.out.print("enter rate: ");
	double rate = input.nextDouble();

	System.out.print("enter time: ");
	double time = input.nextDouble();

	double simpleInterest = (principal * rate * time) / 100;
	double totalAmount = principal + simpleInterest;
	
	System.out.printf("Simple Interest %f%n Total Amount %f", simpleInterest, totalAmount);


  }

}



	PSUEDOCODE
	PROMPTING A USER TO ENTER THE FOLLOWING:
	PRINCIPAL AMOUNT
	THE RATE
	AND THE TIME THAT CAN MEAN THE YEARS OR MONTH
	CALCULATE THE SIMPLE INTEREST BY MULTILYING THE PRINCIPAL AMOUNT, THE RATE AND THE TIME.
	CALCULATE THE TOTAL INTEREST BY ADDIND THE SIMPLE INTEREST AND THE PRINCIPAL AMOUNT TOGETHER
	