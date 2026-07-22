 import java.util.Scanner;
 public class Electricity {
 	public static void main(String[] args) {

	Scanner input = new Scanner(System.in);
	System.out.print("Enter unit consumed:  ");
	double unitConsumed = input.nextDouble();
	
	System.out.print("Enter cost per unit:  ");
	double perUnit = input.nextDouble();

	double totalBill = unitConsumed * perUnit;

	System.out.printf("totalBill: %f", totalBill );


   }

 }

	
	