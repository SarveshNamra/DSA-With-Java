package Recursion;

import java.util.Scanner;

public class reverse_number {
    public static void reverse(int n){
        int r = n % 10; // remender
        if(n <= 0) return;
        System.out.println(r + " ");
        n = n / 10;
        reverse(n);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        reverse(n);
    }
}
