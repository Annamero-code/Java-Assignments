
		//psuedocode


	//collect number from a user
	//calculate days in week
	//use % =number 7
	//initialize day to zero
	//while weekday is ==1 print wenesday
	//eles  day is ==2 print thursday
	//eles day is ==3 print friday
	//eles day is ==4 print saturday
	//eles day is == 5 print sunday
	





import java.util.Scanner;
public class DaysOfTheWeek {
	public static void main(String [] args){
	Scanner input = new Scanner(System.in);

	System.out.print("enter a number of days: ");
	int number = input.nextInt();


	 int day = number  % 7;
	
	

	if(day == 0){
	System.out.printf("%d the day will be ", number);
	}

	if( day == 1){
	System.out.printf(" %d the day will be: %d ", number);
	}

	if(day == 2){
	System.out.printf(" %d the day will be: %d ", number);
	}

	if(day == 3){
	System.out.printf(" %d the day will be: %d ", number);
	}

	if(day == 4){
	System.out.printf(" %d the day will be: %d ", number);
	}


   }

 }
	
	
	
	