import java.util.Scanner;
	public class DecimalDivision {
	public static double decimal(double a, double b){
	double decimal = a / b;
	return decimal;
	}




	public static void main(String [] args){
	Scanner input = new Scanner(System.in);
	System.out.print("enter first number");
	double number1 = input.nextDouble();

	System.out.print("enter second number");
	double number2 = input.nextDouble();
	
	double decimalResult = decimal(number1, number2);
	System.out.printf("Decimal result: %.2f", decimalResult);



}


}
	