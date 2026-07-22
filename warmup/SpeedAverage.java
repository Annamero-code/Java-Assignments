  import java.util.Scanner;
  public class SpeedAverage{
  public static void main(String[]args){


	Scanner input = new Scanner(System.in);
        System.out.print("enter distanceTravel: ");
	double  distanceTravel = input.nextDouble();

	System.out.print("enter hours: ");
	double hours = input.nextDouble();

	System.out.print("enter minutes : ");
	double  minutes = input.nextDouble();

	double time = hours + minutes / 60;
	double averageSpeed = distanceTravel / time;

	System.out.printf("average speed is  %.2f km/h", averageSpeed);

   }


 }


	

	 

	

	