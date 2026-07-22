import java.util.Scanner;
	public class sumNumber {
	public static int sum(int a, int b){
	int sum = a + b;
	return sum;
	}


	public static void main(String [] args){
	Scanner input = new Scanner(System.in);
	System.out.print("enter a fist number: ");
	int number1 = input.nextInt();
	System.out.print("enter a second number: ");
	int number2 = input.nextInt();
	int sumResult = sum(number1, number2);
	System.out.print(sumResult);
}

}	