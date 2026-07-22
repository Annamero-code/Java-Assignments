 	  
 	    		//PSUEDOCODE
		//INITIALIZE COUNTER 5
		//FACTORIAL EQUAL 1
		//WHILE COUNTER GREATER OR EQUAL 1
		//FACTORIAL *=COUNTER 
		//COUNTER  DECREMENT MINUS MINUS
		//PRINTF TO DISPLAY THE RESULT 
		


public class FactorialOf5 {
	public static void main(String [] args) {

		int counter = 5;
		int factorial = 1;
		
		while(counter >= 1){
			factorial  = factorial *= counter;


		counter--;

		}
		System.out.printf("factorial of 5 is: %d ",factorial);


       }

   }

	