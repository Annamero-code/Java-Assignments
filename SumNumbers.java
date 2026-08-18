public class SumNumbers {
    public static void main (String [] args){
        int [] numbers = {1,2,3,4};
        int  totalSum = calculateSum(numbers);
        System.out.print( totalSum);
    }
    
        public static int calculateSum(int[] numbers) {
            int index = 0;
            int sum = 0;
            for(int count = 0; count < numbers.length; count ++){
            sum += numbers[count];
            index += 1;
            }
            
            return  index;
            
    }
    
    
 }   




//
//
//
//public static int  calculateSum (int [] numbers){
//        int sum = 0;
//        return numbers;
//        }
//           
//        public static void main (String [] args){
//        for(int count = 0; count < numbers.length; count ++)
//        sum += numbers[count];
//       
//}
//        int [] numbers = {1,2,3,4};
//        System.out.print (SumNumbers(number));
//        
//}
//
//
//
//}
//
//
//
