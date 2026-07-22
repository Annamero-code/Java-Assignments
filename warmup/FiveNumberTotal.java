 			//PSUEDOCODE 
	//INITIALIZE TOTAL TO ZERO
	//INITIALIZE COUNTER TO ONE 
	//ITERATION COUNTER LESS THAN AND EQUAL TO 5
	//PROMPT A USER TO USER A NUMBER 5 TIMES 
	//SUM TOTAL WITH NUMBER 
	//COUNTER INCREMENT PLUS PLUS
	//PRINTF TO PRINT THE RESULT 		



			

	import java.util.Scanner;
        public class FiveNumberTotal {
	public static void main(String[] args) {


	Scanner input = new Scanner(System.in);
		int total = 0;
		int counter = 1;
		while(counter <= 5){

	System.out.print("enter number: ");
	int number = input.nextInt();
	

		 total = total + number;
		
		counter++;
   }


	System.out.printf(" total of 5 number is : %d ", total);
		
  }

 }