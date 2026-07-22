		//PSUEDOCODE
	//import scanner
	//declare sum = 0
	//declare difference = 0
	//declare product = 0
	//prompt users to enter first number 
	//prompt users to enter second number 
	//add first number to second number to get the sum
	//minus first number from second number to get the difference
	//multiply first number with the second number to get the product
	//divid first number by the second number to get the quotient
	//use printf to dispaly the output
	





import java.util.Scanner;
public class SumToQuotient {
	public static void main(String[] args) {
	Scanner input = new Scanner(System.in);
		 

		double sum = 0;
		double difference = 0;
		double product = 0;
		double quotient = 0;

	System.out.print("enter a first number: ");
	double firstNumber = input.nextDouble();

	System.out.print("enter a second number: ");
	double secondNumber = input.nextDouble();

	sum = firstNumber + secondNumber;
	difference = firstNumber - secondNumber;
	product = firstNumber * secondNumber;
	quotient = firstNumber / secondNumber;

	System.out.printf(" sum of the number is: %f%n difference of the number is: %f%n product of the number is: %f%n quotient of the number is: %f%n ", sum , difference , product , quotient );

}

}

		