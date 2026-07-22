
		PSUEDOCODE
	//PROMPT USER TO ENTER AN INTEGER
	//SET COUNTER NUMBER TO ZERO
	//WHILE COUNTER NUMBER IS LESS THAN NINE 
	//PROMPT USER TO ENTER NEXT NUMBER 
	//INPUT THE NEXT NUMBER 
	//IF THE NEXT NUMBER IS LESS THAN THE SMALLEST
	//SMALLEST NIS EQUAL TO NUMBER
	//ADD ONE TO COUNTER NUMBER 
	//PRINT THE SMALLEST
	


     



	

	import java.util.Scanner;
	public class SmallestValue{
	public static void main(String[] args){
	

	int smallest = 0;

	Scanner input = new Scanner(System.in);
	System.out.print("enter integer: ");
	int num = input.nextInt();
	//int smallest = 0;
	smallest = num;

	for(int counter = 0; counter < 9; counter++ ){
		System.out.print("enter integer: ");
		num = input.nextInt();

		if(num < smallest){
			smallest = num;
		}
	}
	

	System.out.print("smallest number: " + smallest);

}
}
	