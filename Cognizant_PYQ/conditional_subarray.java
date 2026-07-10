package Cognizant_PYQ;

import java.util.Arrays;
import java.util.Scanner;

public class conditional_subarray {
    public static int validSubarrays(int[] arr,int n,int x){
        int count = 0;

        for(int i=0; i < n; i++){
            for (int j=i; j < n; j++){
                if(arr[i] + arr[j] <= x){
                    count++;
                }
                else break;
            }
        }
        return count;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int x = sc.nextInt();
        int[] arr = new int[n];
        for (int i=0; i < n; i++){
            arr[i] = sc.nextInt();
        }
        Arrays.sort(arr);
        System.out.println(validSubarrays(arr,n,x));
    }
}
