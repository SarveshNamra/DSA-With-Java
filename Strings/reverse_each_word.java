/* Java Program to reverse each word in String.
* Input - I am an educator
* Output - I ma na rotacude */

package Strings;

public class reverse_each_word {
    public static void main(String[] args) {
        String str = "I am an online educator";
        StringBuilder gtr = new StringBuilder("");
        String ans = "";
        for (int i = 0; i < str.length(); i++) {
            char ch = str.charAt(i);
            if (ch != ' ') {
                gtr.append(ch);
            } else {
                gtr.reverse();
                ans += gtr;
                ans += " ";
                gtr = new StringBuilder("");   //  This empties the stringBuilder.
            }
        }
        gtr.reverse();
        ans += gtr;
        System.out.println(ans);
    }
}