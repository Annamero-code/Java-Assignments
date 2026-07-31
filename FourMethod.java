public class FourMethod {
    public static double multiplication(double number1, double number2){
    double multiplication = number1 * number2;
    return multiplication;
    }


    public static double add(double number1, double number2){
    double add = number1 + number2;
    return add;
    }


    public static double division(double number1, double number2){
    double division = number1 / number2;
    return division;
    }

    public static double subtraction(double number1, double number2){
    double subtraction = number1 - number2;
    return subtraction;
    }

    public static double choice(double number1, double number2, char charaterOperator){

    int solution = 0;
    if(charaterOperator == '*' ){
    return multiplication(number1, number2);
    }

    else if(charaterOperator == '+' ){
    return add(number1, number2);
    }

    
    else if(charaterOperator == '/'){
    return division(number1, number2);
    }

    
    else if(charaterOperator == '-' ){
    return subtraction(number1, number2);
    }

    return solution;



}




    public static void main(String [] args){
    System.out.println(choice(3,5,'/'));

    
    }


    }




    
