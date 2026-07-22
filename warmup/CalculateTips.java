	
	//PSUEDOCODDE
	//PROMPT USER TO ENTER SUB TOTAL
	//PROMPT USER TO GRATUITY RATE
	//MULTIPLY SUBTOTAL BY GRATUITY RATE THEN DIVIDE BY 100 TO GET GRATUITY
	//SUM GRATUITY AND SUBTOTAL TO GET THE TOTAL
	//PRINT GRATUITY RATE AND TOTAL
	
	
	
	





 import java.util.Scanner;
 public class CalculateTips{
 public static void main(String[] args){

	Scanner input = new Scanner(System.in);
	System.out.print("enter sub total: ");
	double subTotal = input.nextDouble();

	System.out.print("enter gratuity rate: ");
	double gratuityRate = input.nextDouble();

	double gratuity = subTotal * gratuityRate/ 100;
	double total = gratuity + subTotal;

	System.out.printf("gratuity rate: %f%n sub Total: %f", gratuity, total);

}

}

	

	


















