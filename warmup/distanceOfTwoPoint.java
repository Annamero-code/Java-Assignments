		//PSUEDOCODE
	//PROMPT USER TO ENTER 4 INPUT
	//SQUARE EVERYTHING
	//USING MATH.POW
	//PRINT THE DISTANCE SETING THE ANSWER TO 15 DECIMAL PLACE








import java.util.Scanner;
public class DistanceOfTwoPoint {
	public static void main(String [] args) {

		Scanner input = new Scanner (System.in);
		System.out.print("enter x1 and y1: ");
		double x1 = input.nextDouble();
		double y1 = input.nextDouble();

		System.out.print("enter x2 and y2: ");
		double x2 = input.nextDouble();
		double y2 = input.nextDouble();

		double a = ((x2 - x1) * (x2 - x1)) + ((y2 - y1) * (y2 - y1));
		double distance = Math.pow(a, 0.5);
	
		System.out.printf("The distance between the two point is: %.15f", distance );
	

	}

}

	