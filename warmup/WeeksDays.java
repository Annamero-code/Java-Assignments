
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
public class WeeksDays {
	public static void main(String [] args){
	Scanner input = new Scanner(System.in);

	System.out.print("enter a number of days: ");
	int number = input.nextInt();


	 int day = number  % 7;
	
	

	if(day == 0){
	System.out.printf("%d days from now  will be wenesday ", number);
	}

	if( day == 1){
	System.out.printf(" %d the day will be thursday ", number);
	}

	if(day == 2){
	System.out.printf(" %d the day will be friday", number);
	}

	if(day == 3){
	System.out.printf(" %d the day will be saturday", number);
	}

	if(day == 4){
	System.out.printf(" %d the day will be sunday ", number);
	}


	if(day == 5){
	System.out.printf(" %d the day will be monday ", number);
	}

	if(day == 6){
	System.out.printf(" %d the day will be tuesday ", number);
	}

   }

 }
	
	
	
	