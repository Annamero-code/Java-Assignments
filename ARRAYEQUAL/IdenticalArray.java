import java.util.Scanner;
public class IdenticalArray {
    public static boolean equal(int[] array1, int[] array2){
    if(array1.length == array2.length){
    return true;
    }else{
        return false;
    
    }
    
    }
    
    public static void main(String [] args){
    Scanner input = new Scanner (System.in);
    System.out.print("enter size of first array : ");
    int size1  = input.nextInt();
    int [] array1 = new int [size1];
    System.out.println("enter element in the first array: ");
    for(int counter = 0; counter < array1.length; counter ++){
    array1[counter] = input.nextInt();
    }
    
    System.out.print("enter size of second array2 : ");
    int size2  = input.nextInt();
    int [] array2 = new int [size2];
    System.out.println("enter elements in the second array: ");
    for(int counter = 0; counter < array2.length; counter ++){
    array1[counter] = input.nextInt();
    }
    
    boolean result = equal(array1,array2);
    System.out.println(result);
    }
}



