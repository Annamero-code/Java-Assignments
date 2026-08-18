public class PalindromeCheck{
    public static int isPalindrome(int number){
//        if (number < 0){ //
//        return false;
//        }
        int original = number;
        int reversed = 0;
        int lastDigit ;
        
        while (original > 0){ 
             lastDigit = original % 10; 
            reversed = (reversed * 10) + lastDigit; // 54320 + 1
            original /= 10; // 0 loop ends
        }
        return reversed;
    }
    public static void main(String[] args){
        int rasheedPalindrome = 12345;
        int rasheedPalindromeResult = isPalindrome(rasheedPalindrome);
        System.out.println(rasheedPalindromeResult);
    }

}
