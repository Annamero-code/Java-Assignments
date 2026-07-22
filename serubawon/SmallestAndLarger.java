import java.util.Scanner;
public class SmallestAndLarger {
	public static void main(String[] args) {
	Scanner input = new Scanner(System.in);
	
	System.out.print("enter  first integer: ");
	int firstInteger = input.nextInt();


	System.out.print("enter second integer: ");
	int secondInteger = input.nextInt();

	if(firstInteger > secondInteger){
		System.out.println("first integer is larger: "+" firstInteger" );
	}

	else if (secondInteger > firstInteger){
		System.out.println("second integer is larger: "+" secondInteger" );
		
	}

	
		else if (firstInteger < secondInteger){
		System.out.println("first integer is the smaller "+" firstInteger" );

	}

		else if (secondInteger < firstInteger ){
		System.out.println("second integer is the smaller "+" secondInteger" );
	}


		else if (firstInteger == secondInteger){
		System.out.println("equal");
	
	}


  }



 }
	

	