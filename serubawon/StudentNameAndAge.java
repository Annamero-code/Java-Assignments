		//psuedocode
	//import scanner 
	//prompt student to enter name
	//prompt student to enter age
	//printf to display the result






 import java.util.Scanner;
	public class StudentNameAndAge {
	public static void main(String [] args) {

	Scanner input = new Scanner(System.in);
	System.out.print("enter student's name: ");
	String name = input.nextLine();

	System.out.print("enter Stendent's age: ");
	int age = input.nextInt();

	System.out.printf("'Hello %s you are %d years old' ",name, age);

	}


 }