		//psuedocode 
	//import scanner 
	//collect the radius from a user
	//math.pi * radius * radius to get the area of the circle
	//use printf to display the result 





import java.util.Scanner;
public class AreaOfCircle {
	public static void main(String[] args) {
	Scanner input = new Scanner(System.in);
		 

		

	System.out.print(" enter a radius: ");
	double radius = input.nextDouble();
	
	double area = Math.PI * radius * radius;
	
	System.out.printf(" area of the circle is: %f ", area);

	}


     }
	
	