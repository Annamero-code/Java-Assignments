public class PrimeNumber{
    public static void main(String [] args){
    int prime = 0;
    int number = 100;
    
        for(int counter = 1; counter <= 100; counter ++){    
            for(int check = 1; check <= counter; check ++){
            if(number % check == 0){
                prime ++;
            }
        }
        
        
         System.out.println(prime);
    }
    
}
