	    PSUEDOCODE
	//DOUBLE AS THE DATA TYPE
	//PROMPT USER TO INPUT A NUMBER IN KILOGRAMS
	//PROMPT USER TO INPUT INITIAL TEMPERATURE AMOUNT 
	//PROMPT USER TO INPUT FINAL TEMPERATURE AMOUNT 
	//SUBTRACT finalTemperature FROM initialTemperature, MULTILY BY 4184 AND ALSO MUITILY IT WITH waterInKilograms ON THE SAME LINE 
	//PRINT THE ENERGY NEEDED USING PRINTF 







 import java.util.Scanner;
 public class WaterHeat{
 public static void main(String [] args){

	Scanner input = new Scanner(System.in);
	System.out.print("enter amount of water in kilograms: ");
	double waterInKilograms = input.nextDouble();
	

	System.out.print("enter initial temperature : ");
	double initialTemperature = input.nextDouble();

	System.out.print("enter final temperature: ");
	double finalTemperature = input.nextDouble();

	double energyNeeded = waterInKilograms * (finalTemperature - initialTemperature) * 4184;
	
	System.out.printf("energy needed is: %f", energyNeeded);

}

}
	
	