 		//PSUEDOCODE
	
	//DECLEAR SECOND LARGEST AS ZERO
	//DECLEAR LARGEST ZERO
	//PROMPT A USER TO ENTER A NUMBER 
	//MAKE THE NUMBER LARGEST
	//PROMPT THE USER TO NUMBER AGAIN THEN COMPARE NUMBERS
	//CREATE COUNTER ++ LOOP TO RUN THROUGH THE CODE 
	//IF NUMBER IS GREATER THAN LARGEST THEN SECONDLARGEST IS LARGEST
	//PRINT LARGEST NUMBER AND SECONDLARGEST
	



import java.util.Scanner;
	public class LargestAndSecondLargestNumber {
	public static void main (String[] args) {

	Scanner input = new Scanner(System.in);
	
	int secondLargest = 0;
	int largest = 0;

	System.out.print("Enter first integer: ");
	int number = input.nextInt();
	largest = number;

	int counter = 1;

	while(counter < 10){
	System.out.print("Enter first integer: ");
	number = input.nextInt();


	if (number > largest) {
	secondLargest = largest;
	largest = number;
	}
	
	if (number < largest && number > secondLargest){
	secondLargest = number; 
	}

	counter++;
	}
	
	System.out.printf("%n largest value %d%n secondlargest value %d%n " , largest, secondLargest);
	

}

}