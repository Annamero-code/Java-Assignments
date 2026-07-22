 import java.util.Scanner;
 public class Kilograms {
 	public static void main(String[] args) {

	Scanner input = new Scanner(System.in);
	System.out.print("enter weight in Kg: ");
	double weight = input.nextDouble(); 

	System.out.print("enter height in metres: ");
	double height = input.nextDouble(); 
	

	double bMI = weight / (height * height);
	
	System.out.printf("BMI: %f", bMI);

   }

  }


	