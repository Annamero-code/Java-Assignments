  import java.util.Scanner;
  public class Height{
  public static void main(String[]args){


	Scanner input = new Scanner(System.in);
        System.out.print("enter first side: ");
	int sideA = input.nextInt();

	System.out.print("enter second side: ");
	int sideB = input.nextInt();

	System.out.print("enter third side: ");
	int sideC = input.nextInt();

	System.out.print("enter height: ");
	int height = input.nextInt();

	int perimeter = sideA + sideB + sideC;
	int area = sideB * height /2;

	System.out.printf("Perimeter %d%n Area %d", perimeter, area);

   }


  }
	
	
	