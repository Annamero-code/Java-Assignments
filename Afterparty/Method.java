public class Method {
	public static int multiplication(int a, int b){
	int multiply = a * b;
	return multiply;
	}


	public static int division(int a, int b){
	int div = a / b;
	return div;
	}

	public static void main(String [] args) {
		int multiplyResult = multiplication(15, 10);
		int divResult = division(15, 3);
		System.out.println(multiplyResult);
		System.out.println(divResult);

}

}