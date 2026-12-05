package TCS_2027;

import java.util.Scanner;

public class Armstrong_Number {
    // n = 153 -> 1^3 + 5^3 + 3^3 -> 1+125+27 -> 153
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int x = n;
        int total = 0;
        while (x > 0) {
            x /= 10;
            total++;
        }

        int y = n;
        int amNum = 0;
        while (y > 0) {
            int digit = y % 10;
            int pow = 1;
            for (int i=0; i < total; i++) {
                pow *= digit;
            }
            amNum += pow;
            y /= 10;
        }

        if (amNum == n) System.out.println("Yes");
        else System.out.println("No");

        sc.close();
    }
}
