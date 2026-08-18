public class Star2 {
	public static void main(String [] args){
	
	

	for(int counter = 1; counter <= 10; counter ++){
	
	    for(int star = 10; star >= counter; star --){
			System.out.print("*");
	    }
		
        for(int space = 10; space >= counter; space--){
	        System.out.print("");
	    }
		
			System.out.println();
   	}

   }


}
	
