 
	       //      PSUEDOCODE
	
	 
   //COllect first input 
// first inpput is the largest by defualt
// collect second input
// check if second input is larger than first input
// if second input is larger, second input is the largest 
// Repeat this process and compare the remianing inputs if they are larger than the largest number
// whichever number is the larger becomes the largest number
// print largest number.


	import java.util.Scanner;
	public class LargestInput{
	public static void main(String[] args){
	
	Scanner input = new Scanner(System.in);
	int largest = 0;
	System.out.print(enter first integer);
	int num = input.nextInt();
	largest = num;
	

	for(int counter = 0; counter < 9; counter++ ){
		System.out.print(enter first integer);
		num = input.nextInt();

		if(num > largest){
			largest = num;
		}
	}

	System.out.print("largest number: " + largest);

}
}
