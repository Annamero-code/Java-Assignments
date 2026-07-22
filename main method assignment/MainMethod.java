public class MainMethod {

//question 1
	public static String welcome(String a){
	String message = a;
	return message;
	}

//question 2	
	public static int doubleIt(int n){
	int multi = n * 2;
	return multi;
	}

//question 3
	public static boolean isNegative(int n){
	int integer = n;
	if(n < 0 ){
	 return true;
	}
	else {
	return false;
	}
	}
//question 5	
	public static int Average(int a, int b, int c){
	int Average = (a + b + c) / 3;
	return Average;
	}

//question 4
	public static int timeTable(int n ){
	int timeTable = 1;
	for(int counter = 1; counter <= 5; counter ++){
	timeTable = n * counter;
	returm timeTable;
	}
	}

//question 6	
	public static boolean isRange(int n, int low, int high){
	int number = n;
	if (number > low && number < high){
	return true;
	 }
	}
	public static void main(String [] args){
		String messageResult = welcome("welcome to java");		
		int multiResult = doubleIt(2);
		boolean integerResult = isNegative(6);
		int AverageResult = Average(8, 6, 4);
		int timeTableResult = timeTable(5);
		boolean numberResult = isRange(3, 4, 5);

		System.out.println("welcome to java");
		System.out.println(multiResult);
		System.out.println(integerResult);
		System.out.println(AverageResult);
		System.out.println(timeTableResult);
		System.out.println(numberResult);
}

}