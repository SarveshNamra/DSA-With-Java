package Cognizant_PYQ;

import java.util.Scanner;

public class MariaTeacher {
    public static int specialSum(int[] arr,int x){
        int sum = 0;
        int[] temp = new int[arr.length];

        for (int i=0; i<arr.length; i++){
            if (i== arr.length-1) {
                temp[i] = arr[i] + arr[0];
            }
            else {
                temp[i] = arr[i] + arr[i+1];
            }
        }

        for (int i=0; i<temp.length; i++){
            if (temp[i] % x == 0){
                sum += temp[i];
            }
        }
        return sum;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();

        int[] arr = new int[n];
        for (int i=0; i<n; i++){
            arr[i] = sc.nextInt();
        }

        int x = sc.nextInt();

        System.out.println(specialSum(arr,x));
    }
}
