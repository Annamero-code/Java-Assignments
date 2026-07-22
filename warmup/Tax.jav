 import java.util.Scanner;
 public class Tax {
 	public static void main(String[] args) {

	Scanner input = new Scanner(System.in);
	System.out.print("enter hours worked");
	double hoursWorked = input.nextDouble();

	System.out.print("enter hourly rate");
	double hourlyRate = input.nextDouble();

	System.out.print("enter bonus");
	double bonus = input.nextDouble();

	System.out.print("enter tax rate");
	double taxRate = input.nextDouble();

	double grossPay = hoursWorked * hourlyRate + bonus;
	double taxAmount = (grossPay * taxRate) / 100;
	double netPay = grossPay - taxAmount;

	System.out.printf("gross pay:  %f%n tax amount: %f%n net pay: %f%n", grossPay, taxAmount, netPay );


    }

  } 




	