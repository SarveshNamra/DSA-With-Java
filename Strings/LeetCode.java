// String Compression
/* The string should be compressed such that consecutive deplication of characters
* are replaced with the character and followed by the number of consecutive duplications.
* Input - aaabbbbccddde
* Output - a3b4c2e */

package Strings;

public class LeetCode {
    public static void main(String[] args) {
//        String str = "aaabbbbcdddee";
//        String ans = "" + str.charAt(0);  // To print 0 index i.e. 'a' in output
//
//        int count = 1;
//        for(int i=1; i<str.length(); i++){
//            char curr = str.charAt(i);
//            char pre = str.charAt(i-1);
//            if(curr == pre){
//                count++;
//            }
//            else{
//                if(count > 1) ans += count;
//                count = 1;
//                ans += curr;
//            }
//        }
//        if(count > 1
//        ) ans += count; // This is because of the last char in string to show its count.
//        System.out.println(ans);

        String str = "aaabbbbccddde";
        String ans = "" + str.charAt(0);
        int count = 1;
        for(int i=1; i<str.length(); i++){
            char curr = str.charAt(i);
            char prev = str.charAt(i-1);
            if(curr == prev){
                count++;
            }
            else{
                if(count > 1) ans += count;
                count = 1;
                ans += curr;
            }
        }
        if(count > 1) ans += count;
        System.out.println(ans);
    }
}
