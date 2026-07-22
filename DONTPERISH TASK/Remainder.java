import java.util.Scanner;
	public class Remainder {
	public static double remainder (double a, double b){
	double remainder = a % b;
	return remainder;
	}




	public static void main(String [] args){
	Scanner input = new Scanner(System.in);
	System.out.print("enter first number: ");
	double number1 = input.nextDouble();

	System.out.print("enter second number: ");
	double number2 = input.nextDouble();
	
	double remainderResult = remainder(number1, number2);
	System.out.printf("remainder result: %f", remainderResult);



}


}
	