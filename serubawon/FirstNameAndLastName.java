			//psuedocode
	//import scanner 
	//prompt the uer to enter the first name 
	//prompt the user to enter last name 
	//prompt user to enter year of birth
	//initializ current year = 2025
	//current year minus birth year to get the age
	//use printf to print and the result	



import java.util.Scanner;
public class FirstNameAndLastName {
	public static void main(String[] args) {
	
	Scanner input = new Scanner(System.in);
	System.out.print("enter first name: ");
	String firstName = input.nextLine();

	System.out.print("enter last name: ");
	String lastName = input.nextLine();

	System.out.print("enter year of birth: ");
	int birthYear = input.nextInt();

	int currentYear = 2025;
	int age = currentYear - birthYear;
 
	System.out.printf(" my first name is:  %s%n my last name is: %S%n  I was born in the year: %d%n and Im %d years old ", firstName, lastName , birthYear , age );



	}


    }

	

	

	


		 
	