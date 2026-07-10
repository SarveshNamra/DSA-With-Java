/* Give a string s, retun the number of palindromic substring in it.
* Input: s = "adc"
* Output: 3 */

package Strings;

public class palindrome {
    public static boolean isPalindrome(String input){
        int i = 0;
        int j = input.length()-1;
        while(i<j){
            if(input.charAt(i) != input.charAt(j)) return false;
            i++;
            j--;
        }
        return true;
    }

    public static void main(String[] args) {
        String str = "abcbba";
        System.out.println(str.length());
        int count = 0;
        for(int i=0; i<str.length(); i++){
            for(int j=i+1; j<=str.length(); j++){
                if(isPalindrome(str.substring(i,j)) == true){
                    System.out.print(str.substring(i,j) + " ");
                    count ++;
                }
            }
        }
        System.out.println("\nThe total no. of palindromic substring are : " + count);
    }
}
