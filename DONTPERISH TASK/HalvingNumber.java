//question 3
//psuedocode
//import scanner
//prompt the user to enter a number 
//use double as the data type because of the decimal
//round the answer up to 1 decimal place 
//use printf to display the result


	
import java.util.Scanner;
public class HalvingNumber {
	public static double division(double a){
	double split = a / 2;
	return split;
	}


	public static void main(String [] args){
	Scanner input = new Scanner(System.in);
	System.out.print("enter a number: ") ;
	double number = input.nextDouble();
	double splitResult = division(number);
	System.out.printf("half of the number is: %.1f" ,splitResult);

}

}