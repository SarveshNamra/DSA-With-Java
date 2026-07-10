package Cognizant_PYQ;

import java.util.Scanner;

public class isPrime {
    public static boolean checkPrime(int i){
        if (i < 2) return false;
        int n = 2;
        while (n*n <= i){
            if (i % n == 0){
                return false;
            }
            n++;
        }

        return true;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int a = sc.nextInt();
        int b = sc.nextInt();
        if (a<=0 || b<=0 || a >= b){
            System.out.println("Provide valid input");
        }
        else {
            for (int i=a; i <= b; i++){
                if (checkPrime(i)){
                    System.out.print(i+" ");
                }
            }
        }
    }
}
