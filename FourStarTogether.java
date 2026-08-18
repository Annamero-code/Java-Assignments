public class FourStarTogether {
	public static void main(String [] args){
	
	

	for(int counter = 1; counter <= 10; counter ++){
		for(int column = 1; column <= counter; column ++){
			System.out.print("*");

		}
			//System.out.println();
			
	    for(int space = 10; space >= counter; space--){
	        System.out.print(" ");
	    }
	    for(int star = 10; star >= counter; star --){
			System.out.print("*");
	    }
		
        for(int space = 1; space <= counter; space ++){
	        System.out.print(" ");
	    }
		
			//System.out.println();
			
		for(int star = 10; star >= counter; star --){
			System.out.print("*");
		}	
		for(int space = 10; space >= counter; space --){
			System.out.print(" ");
		}
		for(int star = 1; star <= counter; star ++){
			System.out.print("*");

		}
		
		System.out.println();
	}	
		
}
		
		
}		
		
			//System.out.println();
			
//			for(int counter = 10; counter >= 1; counter --){
//		for(int space = 1; space <= counter; space ++){
//			System.out.print(" ");
//		}
//		for(int column = 10; column >= counter; column --){
//			System.out.print("*");
//
//		}
//			System.out.println();		
//			
//   	}
//
//   }
//
//
//}
