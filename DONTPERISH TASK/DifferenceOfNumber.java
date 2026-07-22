import java.util.Scanner;
	public class DifferenceOfNumber {
	public static int difference(int a, int b){
	int difference = a - b;
	return difference;
	}




	public static void main(String [] args){
	Scanner input = new Scanner(System.in);
	System.out.print("enter first number");
	int number1 = input.nextInt();

	System.out.print("enter second number");
	int number2 = input.nextInt();
	
	int differnceResult = difference(number2, number1);
	System.out.print(differnceResult);



}


}
	