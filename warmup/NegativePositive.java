    
	


	        PSUEDOCODE
	//DECLEAR LARGEST AS ZERO
	//DECLEAR POSITIVE COUNT AS ZERO
	//DECLEAR NEGATIVE COUNT AS ZERO
	//LARGEST IS EQUAL TO NUMBER
	//IF NUMBER GREATER THAN ZERO PRINT POSITIVE ELES PRINT NEGATIVE
	//ADD ONE TO THE COUNTER EACH TIME THE LOOP RUNS




  import java.util.Scanner;
	public class NegativePositive{
	public static void main (String[] args) {

	Scanner input = new Scanner(System.in);

	int largest = 0;
	int positiveCount = 0;
	int negativeCount = 0;
	 
	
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
	
	

	System.out.printf("%n largest value: %d%n positive count: %d%n negative count: %d%n ", largest, positiveCount, negativeCount);

}

}