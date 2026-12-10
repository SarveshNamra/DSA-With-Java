package TCS_2027;

import java.util.Scanner;

public class LCM {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int num1 = sc.nextInt();
        int num2 = sc.nextInt();
//        int small = Math.min(num1, num2);
//        int large = Math.max(num1, num2);
//        int lcm = large;
//
//        while (lcm % small != 0) {
//            lcm += large;
//        }
//
//        System.out.println(lcm);

        // By using Mathematical Formula -> LCM(a,b) = (a / GCD(a,b)) * b
        int a = num1;
        int b = num2;
        while (num2 != 0) {
            int rem = num1 % num2;
            num1 = num2;
            num2 = rem;
        }

        int gcd = num1;
        System.out.println((long) (a / gcd) * b);
    }
}
