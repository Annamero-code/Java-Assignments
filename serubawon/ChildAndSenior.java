import java.util.Scanner;
  public class ChildAndSenior {
  public static void main(String[]args){


	Scanner input = new Scanner(System.in);
	System.out.print("enter a number: ");
	int number = input.nextInt();

	if(number <= 13){
		System.out.println("Child");
	
	}

	else if(number >13 && number <= 17  ){
		System.out.println("Teenager");

	}

	else if(number >18 && number <= 64 ){
		System.out.println("Adult");

	}
	
	else if (number > 65){		
		System.out.println("Senior");

	}



     }



   }
		

	


	
	

	