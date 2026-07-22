
public class LargerInteger {
	public static int largerInt(int a, int b){
		int larger;
	
		if(a > b){
			larger = a;
		}
		else{
 			larger = b;
		}
		return larger;
	}
	public static void main(String [] args){
		int largerResult = largerInt(5, 6);
		System.out.println(largerResult);
	}
}

	
	