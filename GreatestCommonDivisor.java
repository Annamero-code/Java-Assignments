public class GreatestCommonDivisor {
    public static void main(String [] args){
       int firstNumber = 15;
       int secondNumber = 5;
       int divisor = 0;
       
       for(int counter = 1; counter <= 20; counter ++){
           if(firstNumber % counter == 0 && secondNumber % counter ==0){
                divisor = counter;
           }
       }
            System.out.println(divisor);
    }
}
