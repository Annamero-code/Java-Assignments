  import java.util.Scanner;
 public class UserName {
 	public static void main(String[] args) {

	Scanner input = new Scanner(System.in);
	System.out.print("enter user name: ");
	String userName = input.nextLine();

	System.out.print("enter user password: ");
	int password = input.nextInt();

	
	 userName = "admin";
	 password = 1234;

	if (userName == userName && password == password){

	System.out.println("access granted");

	}
	else if (userName != userName && password != password){
		System.out.print("denied");

	
	
	}

	

}


}

		