package TCS_2027;

import java.util.Scanner;

public class GCD {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int num1 = sc.nextInt();
        int num2 = sc.nextInt();
//        int gcd = 0;
//        int small = Math.min(num1, num2);
//
//        for (int i = small; i >= 1; i--) {
//            if (num1 % i == 0 && num2 % i == 0) {
//                gcd = i;
//                break;
//            }
//        }

//        System.out.println(gcd);

        // By using eculidean formula
        while (num2 != 0) {
            int rem = num1 % num2;
            num1 = num2;
            num2 = rem;
        }

        System.out.println(num1);
    }
}
