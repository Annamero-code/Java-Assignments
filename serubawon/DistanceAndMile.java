 import java.util.Scanner;
public class DistanceAndMile {
	public static void main(String[] args) {
	Scanner input = new Scanner(System.in);
	
	System.out.print("Enter distance in mile: ");
	double mileDistance = input.nextDouble();
	

	double kilometres = mileDistance * 1.60934 ;
	mileDistance =  kilometres + mileDistance;

	System.out.printf("the kilometres is: %f%n  the mile distance is: %f%n ",kilometres , mileDistance );


	}




   }
	