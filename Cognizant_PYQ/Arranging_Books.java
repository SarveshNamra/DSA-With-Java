package Cognizant_PYQ;

import java.util.Scanner;

public class Arranging_Books {
    public static int countFilledShelves(int[] arr, int n, int k){
        int count = 0;
        int carry = 0;
        for(int i=0; i<n; i++){
            carry += arr[i];
            count = count + (carry / k);
            carry = carry % k;
        }

        return count;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int k = sc.nextInt();

        int[] arr = new int[n];
        for (int i=0; i<n; i++){
            arr[i] = sc.nextInt();
        }

        System.out.println(countFilledShelves(arr,n,k));
    }
}
