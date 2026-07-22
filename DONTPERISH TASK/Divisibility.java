//question 5
//psuedocode
//import scanner
//prompt the user to enter a number 
//if the number the user enter is divisible by 3 it should return true
//else it should return false
//use if statement to compare the condition
//use print statement to display the result 


import java.util.Scanner;
public class Divisibility {
	public static boolean division(int number){
	if(number % 3 == 0){
	return true;
	} 
	return false;
	}
	

	public static void main(String [] args){
	Scanner input = new Scanner(System.in);
	System.out.print("enter a number: ") ;
	int number = input.nextInt();
	System.out.print(division(number));

}

}

