import java.util.Scanner;
 public class Cube{
 	public static void main(String [] args){

  Scanner input = new Scanner (System.in);
  System.out.println("Enter first integer");
  int number1 = input.nextInt ();

  	System.out.println("Enter second integer");
  	int number2 = input.nextInt ();

  	int cube1 = number1* number1* number1;
  	System.out.println("the cube of the first number is " + cube1);


  	int cube2 = number2* number2* number2;
  	System.out.println("the cube of the second number is " + cube2);
	
  	int product = cube1* cube2;
  	System.out.println("the product of the cube IS " + product);
	


	int largerCube;
	int smallerCube;

	if(cube1 > cube2){
	 largerCube = cube1;
	 smallerCube = cube2;
     }
   else{
	 largerCube = cube2;
	 smallerCube = cube1;
   }	

	int remainder = largerCube % smallerCube;
	System.out.println("the remaider when the larger cube divided the smaller cube is " + remainder);

      }

    }
	
  	

      
     
     
    
 