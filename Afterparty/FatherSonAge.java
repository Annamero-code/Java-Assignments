
//psuedocode
//import scanner
//declear father's current age as zero
//declear son's current age as zero	
//collect father's current age from the user also
//set the minimum and maximum ranging number the user can input which is 1 to 80
//collect son's current age from the user
//set the minimum and maximum ranging number the user can input which is 1 to 80
//calculate how many years ago the father was twice as old as as his son by 
//multilplying son's age and subtract it from father's age 
//use printf to display the result

import java.util.Scanner;
public class FatherSonAge {
	public static void main(String [] args){
	
	Scanner input = new Scanner(System.in);
	
	int fatherAge = 0;
	int sonAge = 0;
	
	
	System.out.print("Enter father's age (ranging from 1 - 80): ");
	fatherAge = input.nextInt();

	System.out.print("Enter son's age (ranging from 1 - 80): ");
	sonAge = input.nextInt();

	fatherAge = fatherAge - (sonAge * 2);
	System.out.printf("the father was twice as old as his son at: %d ", fatherAge);

	
}

}






	
	
	




	

