	//psuedocode 
	//import a scanner
	//prompt user to enter a temperature 
	//use double as the data type to do the calculation
	//fahrenheit = Celsius * 9/5 + 32;
	//printf to print the result
	




import java.util.Scanner;
  public class ConvertsTemperatue {
  public static void main(String[]args){


	Scanner input = new Scanner(System.in);
	System.out.print("Enter temperature : ");
	double Celsius = input.nextDouble();

	double fahrenheit = Celsius * 9/5 + 32;
	
	System.out.printf("Value in Celsius: %f%n Value in Fahrenheit: %f%n",  Celsius, fahrenheit);

}
}

