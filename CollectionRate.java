import java.util.Scanner;

public class CollectionRate {

    public static int dailyDelivery(int successfulDelivery){

    int delivery = 0;

    if(successfulDelivery < 50){
        delivery = (successfulDelivery) * (160) + 5000;
    }

    else if(successfulDelivery >= 50 && successfulDelivery <= 59){
        delivery = (successfulDelivery) * (200) + 5000;
    }

    else if(successfulDelivery >= 60 && successfulDelivery <= 69){
        delivery = (successfulDelivery) * (250) + 5000;
    }

    else if(successfulDelivery >= 70){
        delivery = (successfulDelivery) * (500) + 5000;
    }
    
    return delivery;
    }



    public static void main(String [] args){
    Scanner input = new Scanner(System.in);

    System.out.print("Enter successful delivery: ");
    int successfulDelivery = input.nextInt();

    System.out.println(dailyDelivery(successfulDelivery));



    }


  }




  

