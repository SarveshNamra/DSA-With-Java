package Cognizant_PYQ;

import java.util.Arrays;
import java.util.Scanner;

public class MaxWeigth {
    public static int liftCapacity(int[] arr, int n, int x){
        Arrays.sort(arr);
        int count = 0;
        int sum = 0;
        for(int i=0; i<n; i++){
            if(sum + arr[i] <= x){
                sum += arr[i];
                count++;
            }
            else break;
        }

        return count;
    }
    // 9
// 5,3,1,6,9,2
    //1,2,3,5,6,9
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int x = sc.nextInt();

        int[] arr = new int[n];
        for (int i=0; i<n; i++){
            arr[i] = sc.nextInt();
        }

        System.out.println(liftCapacity(arr,n,x));
    }
}
