   import java.util.Scanner;
	public class LargestSmallest{
	public static void main(String [] args){

	Scanner input = new Scanner (System.in);
	System.out.println("Enter firt integer");
	int number1 = input.nextInt();
	
	System.out.println("Enter second integer");
	int number2 = input.nextInt();

	System.out.println("Enter third integer");
	int number3 = input.nextInt();

	System.out.println("Enter fourth integer");
	int number4 = input.nextInt();
	
	int sum = number1 + number2 + number3 + number4;
	System.out.printf("the sum is %d%n", + sum);

	int average = sum/4;
	System.out.printf("the average is %d%n", + average);

	int product = number1* number2* number3* number4;
	System.out.printf("the product is %d%n", + product);

	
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

	System.out.printf("the largest number is %d%n", largest);


	

     }

  }
	
	
	
    
 