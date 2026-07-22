ui  import java.util.Scanner;
  public class Temperaturee{
  public static void main(String[]args){


	Scanner input = new Scanner(System.in);
	System.out.print("Enter temperature : ");
	double Celsius = input.nextDouble();

	double fahrenheit = Celsius * 9/5 + 32;
	
	System.out.printf("Value in Celsius: %f%n Value in Fahrenheit: %f%n",  Celsius, fahrenheit);

}
}






		psuedocode

		prompt user to input temperature celsius 
		conververt to fahrenheit then display
		