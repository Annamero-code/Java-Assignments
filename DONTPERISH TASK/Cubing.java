//psuedocode
//import scanner 
//prompt the user to enter a number 
//multiply the number 3 time to get the cube 
//and display the result using print 


import java.util.Scanner;
public class Cubing {
        public static int cube(int a){
	int cube = a * a * a;
	return cube;
	}
	
	public static void main(String [] args){
	Scanner input = new Scanner(System.in);
	System.out.print("enter a number: ") ;
	int number = input.nextInt();
	int cubeResult = cube(number);
	System.out.print(cubeResult);
}

}	
	