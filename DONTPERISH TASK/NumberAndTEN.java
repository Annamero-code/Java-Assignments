//question 2
//import scanner 
//request the user to an integer
//use add to sum the integer the user enter and 10
//and then use print statement  to display te result

import java.util.Scanner;
public class NumberAndTEN {
	public static int add(int a){
	int sum = a + 10;
	return sum;
	}


	public static void main(String [] args){
	Scanner input = new Scanner(System.in);
	System.out.print("enter an integer: ") ;
	int integer = input.nextInt();
	int sumResult = add(integer);
	System.out.print(sumResult);

}

}