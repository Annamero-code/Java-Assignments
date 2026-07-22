	//psuedocode
	//import scanner 
	//prompt user to enter a price 
	//multiply price with 0.075 to get the tax
	//sum price with tax to get the total
	//printf to display the total
		





import java.util.Scanner;
public class ReadPriceAndTotal {
	public static void main(String[] args) {
	Scanner input = new Scanner(System.in);
		 

		

	System.out.print(" enter a price: ");
	double price = input.nextDouble();
	
	double tax = price * 0.075;
	double total = price + tax;

	System.out.printf(" The Total is: %f%n ", total);
	
	}



     } 