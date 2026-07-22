public class SmallerInteger {
	public static int smallerInt(int a, int b){
		int smaller;
	
		if(a < b){
			smaller = a;
		}
		else{
 			smaller = b;
		}
		return smaller;
	}
	public static void main(String [] args){
		int smallerResult = smallerInt(2, 6);
		System.out.println(smallerResult);
	}
}
