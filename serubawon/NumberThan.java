import java.util.Scanner;
 public class NumberThan {
 	public static void main(String[] args) {

	Scanner input = new Scanner(System.in);
	System.out.print("enter an score: ");
	int grade = input.nextInt();

	if ( grade >= 90 && grade <= 100 ){
		System.out.println("A");
	
	}

	

      else if ( grade >= 80 && grade <= 89 ){
		System.out.println("B");
	
	}


	else if ( grade >= 70 && grade <= 79){
		System.out.println("C");
	
	}


	else if ( grade >= 60 && grade <= 69){
		System.out.println("D");
	}
	
	else if ( grade < 60 && grade == 0){
		System.out.println("F");

	}	

	else {
		System.out.println("input number between 0 - 100");

	}

     

    }

    }

   

   

  






