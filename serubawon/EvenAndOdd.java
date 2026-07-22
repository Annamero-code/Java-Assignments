 import java.util.Scanner;
 public class EvenAndOdd {
 	public static void main(String[] args) {

	Scanner input = new Scanner(System.in);
	System.out.print("enter an integer: ");
	int number = input.nextInt();

	if (number % 2==0){
	System.out.print("even");
	}

	else{
	System.out.print("odd");
	}


}


}