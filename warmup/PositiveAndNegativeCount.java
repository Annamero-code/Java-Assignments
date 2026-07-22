    //QUESTION3

import java.util.Scanner;
	public class PositiveAndNegativeCount{
	public static void main (String[] args) {

	Scanner input = new Scanner(System.in);

	int largest = 0;
	int positiveCount = 0;
	int negativeCount = 0;
	 
	//System.out.print("Enter the integer: ");
	//int number = input.nextInt();
	//largest = number;

	int counter = 0;
	while (counter < 10){
	
	System.out.print("Enter your Integer: ");
	int number = input.nextInt();
	 largest = number;

	if (number > 0){
	positiveCount++;
	}
	
	if (number < 0){
	negativeCount++;
	}


	if (number > largest){
	largest = number;
	
	}

	counter++;

	}
	
	System.out.println("\n The Largest Number: " + largest);
	System.out.println("\n The Positve Count: " + positiveCount);
	System.out.println("\n The Negative Count: " + negativeCount);

}

}