 import java.util.Scanner;
 public class Destination {
 	public static void main(String [] args) {
	Scanner input = new Scanner(System.in);
	System.out.print("enter destination: ");
	String destination = input.nextLine();


	System.out.print("enter total distance: ");
	double totalDistance = input.nextDouble();

	System.out.print("enter price of fuel: ");
	double fuelPrice = input.nextDouble();

	System.out.print("enter car's fuel efficiency: ");
	double fuelEfficiency = input.nextDouble();

	double fuelNeeded = totalDistance / fuelEfficiency;

	double totalCost = fuelPrice * fuelNeeded;

	double splitCost = totalCost / 2;

	System.out.printf("Fuel Needed to go to %s is %.2f liters%n Total Cost is N%.2f%n Split Cost is N%.2f%n", destination, fuelNeeded, totalCost, splitCost);

     }

   }

	

	

	

	

	

	