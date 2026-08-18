public class SumArray {
    public static void main(String [] args){
        //int [] numbers; //declearation of the array
        //int [] numbers = new int [10]; //instantiation of the array
        int [] numbers = new int  []{4,6,4,2,4,6,9,3,5,8}; //initialazation of the array
        int sum = 0;
        for(int count = 0; count < numbers.length; count ++){
        sum += numbers[count];

        }
        System.out.println(sum);

        

    }



}
