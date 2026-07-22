 import java.util.Scanner;
public class AgeName {
	public static void main(String [] args){
	Scanner input = new Scanner(System.in);

	System.out.print("enter a user name: ");
	String userName = input.nextLine();

	System.out.print("enter a user age: ");
	int userAge = input.nextInt();

	if (userAge < 18){
	System.out.printf(" %s is a child ", userName);

	}

	else if (userAge >= 18){
	System.out.printf(" %s is an adult ", userName);

	}		
   }

  }