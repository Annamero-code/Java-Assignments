import java.util.Scanner;
  public class ItemPriceAndQuantity {
  public static void main(String[]args){


	Scanner input = new Scanner(System.in);
	System.out.print("Enter item price : ");
	double price = input.nextDouble();

	System.out.print("Enter quantity : ");
	double quantity = input.nextDouble();

	
	double subTotal = price * quantity;
	double VAT = subTotal * 0.20;
	double gradeTotal = subTotal + VAT;
	System.out.printf(" Grade Tota:  %f ", gradeTotal );


	}


   }
	
	