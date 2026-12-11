package TCS_2027;

import java.util.Scanner;

public class sum_digits_until_single_digit {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
//        int sum = Integer.MAX_VALUE;
//        int added = 0;
//
//        while (sum >= 10) {
//            int digit = n % 10;
//            added += digit;
//            n /= 10;
//            if (n == 0) {
//                sum = added;
//                n = added;
//                added = 0;
//            }
//        }
//
//        System.out.println(sum);

        while (n >= 10) {
            int sum = 0;
            while (n > 0) {
                sum = sum + (n % 10);
                n /= 10;
            }
            n = sum;
        }

        System.out.println(n);
        sc.close();
    }
}
