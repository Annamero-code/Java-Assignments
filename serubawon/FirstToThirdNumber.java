		//psuedocode
	//initial first number to = 4
	//initial second number to = 6
	//initial third number to = 0
	//sum first number with second number to get the third number
	//minus 2 from third number to get the actual value of first number
	//multiply 3 by the first number to get the second number 
	use printf to display all the value
	




public class FirstToThirdNumber {
	public static void main(String[] args) {
	
		 
	int firstNumber = 4;
	int secondNumber = 6;
	int thirdNumber = 0;

	thirdNumber = firstNumber + secondNumber;
	firstNumber = thirdNumber - 2;
	secondNumber = firstNumber * 3;

	System.out.printf(" The final value of third number is: %d%n The final value of first number is: %d%n the final value of second number is: %d%n  ", thirdNumber , firstNumber , secondNumber );


	}

   }
		

	
	