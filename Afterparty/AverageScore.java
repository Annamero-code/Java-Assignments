//psuedocode
//import scanner
//use scanner to collect firt score from the user
//use scanner to collect second  score from the user
//use scanner to collect third score from the user
//to get the average sum all the firt score, second score and third score and use the floor divisor by 3
//use if statemnet to compare the condition 
//and use else statement to finalize the condition
//use print to print the average score  and the letter grade

import java.util.Scanner;
public class AverageScore {
	public static void main(String [] args) {
	
	Scanner input = new Scanner(System.in);
	System.out.print("Enter first score: ");
	int grade1 = input.nextInt();

	System.out.print("Enter second score: ");
	int grade2 = input.nextInt();

	System.out.print("Enter first score: ");
	int grade3 = input.nextInt();

	int average = (grade1 + grade2 + grade3) / 3;
	

	if(grade1 >= 90 && grade1 <= 100){
		grade1 = 'A';
	}
	

	else {
		 grade1 = 'F';
	}
	
	System.out.print("the total average: " + average);
	System.out.print(grade1);

}

}



	
		


	

	  