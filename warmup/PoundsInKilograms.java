	//PSUEDOCODE
	//IMPORT SCANNER 
	//PROMPT THE USER TO ENETR AN INTEGER IN POUNDS
	//COLLECT NUMBER FOR POUNDS
	//DECLEAR KILOGRAMS EQUAL TO POUNDS MULTIPLIED BY 0.454
	//PRINT POUNDS IN KILOGRAMS
		


   import java.util.Scanner;
	public class PoundsInKilograms{
	public static void main (String[] args) {

	Scanner input = new Scanner (System.in);
	System.out.print("enetr pounds number: ");
	double pounds = input.nextDouble();
	
	double kilograms = pounds * 0.454;

	System.out.printf("%f if pounds is %.3f kilograms", pounds, kilograms);
	
}

}