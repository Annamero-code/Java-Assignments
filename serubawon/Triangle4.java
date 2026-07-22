public class Triangle4 {
	public static void main(String [] args){
	
	

	for(int counter = 10; counter >= 1; counter --){
		for(int space = 10; space >= counter; space --){
			System.out.print(" ");
		}
		for(int column = 1; column <= counter; column ++){
			System.out.print("*");

		}
			System.out.println();
   	}

   }


}