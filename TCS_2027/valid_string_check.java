package TCS_2027;

import java.util.Scanner;

public class valid_string_check {
    // Print a +ve int if the number of * is greater than #.
    // Print a -ve int if the number of # is greater than *.
    // Print 0 if both counts are equal.
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String st = sc.nextLine();
        int stCount = 0, haCount = 0;

        for (int i = 0; i < st.length(); i++) {
            char ch = st.charAt(i);
            if (ch == '*')
                stCount++;
            else
                haCount++;
        }

        if (stCount > haCount)
            System.out.println(1);
        else if (haCount > stCount)
            System.out.println(-1);
        else
            System.out.println(0);

        sc.close();
    }
}
