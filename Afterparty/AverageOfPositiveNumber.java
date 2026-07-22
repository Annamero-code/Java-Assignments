import java.util.Scanner;
	public class AverageOfPositiveNumber {
	public static void main(String [] args){

	double sum = 0;
	double counter = 0;
	double average = 0;

	Scanner input = new Scanner(System.in);
	System.out.print("enter a number: ");
	double number = input.nextDouble();

	while(number > 0){
	
	System.out.print("enter a number: ");
	number = input.nextDouble();

	if(number < 0){
	break;
	}
	sum =  sum + number;
	average = sum / counter;
	counter ++;



}
	System.out.printf("the average of the positive number enter is: %f ", average);
}
	
}
	
	

	