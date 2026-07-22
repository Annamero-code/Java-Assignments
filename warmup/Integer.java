   import java.util.Scanner;
	public class Integer{
	public static void main(String [] args){
	
	Scanner input = new Scanner(System.in);
	System.out.println("Enter first integer");
	int number1 = input.nextInt();
	

	System.out.println("Enter second integer");
	int number2 = input.nextInt();
	
	System.out.println("Enter third integer");
	int number3 = input.nextInt();
	
	System.out.println("Enter fourth integer");
	int number4 = input.nextInt();
	
	System.out.println("Enter fifth integer");
	int number5 = input.nextInt();
	
	System.out.println("Enter sixth integer");
	int number6 = input.nextInt();


	int smallest = number1;

	if(number2 < smallest){
        smallest = number2;

       }

	if(number3 < smallest){
        smallest = number3;


       }

       if(number4 < smallest){
       smallest = number4;

      }

	if(number5 < smallest){
       smallest = number5;

      }

	if(number6 < smallest){
       smallest = number6;

     }
	
      System.out.printf("the smallest number is %d%n", smallest);

      int largest = number1;

	if(number2 > largest){
	largest = number2;


	}

	if(number3 > largest){
	largest = number3;

      }

	if(number4 > largest){
	largest = number4;

      }

	if(number5 > largest){
	largest = number5;
	
     
      }

	if(number6 > largest){
	largest = number6;

     }

	System.out.printf("the largest number is %d%n", largest);


	

     }
	
    }