 import java.util.Scanner;
 public class Principal{
 public static void main(String [] args){
 
	Scanner input = new Scanner(System.in);
	System.out.print("enter principal amount: ");
	double principalAmount = input.nextDouble();

	System.out.print("enter rate: ");
	double rate = input.nextDouble();

	System.out.print("enter time in years: ");
	int time = input.nextInt();

	double simpleInterest = (principalAmount * rate * time)/100;
	System.out.println("simpleInterest: " + simpleInterest);

     }
  }

	