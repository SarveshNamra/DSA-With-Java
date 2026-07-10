package Arrays;

import java.util.Scanner;

public class Merge2ArrInSortedOrder {
    public static void merge(int[] arr1, int[] arr2, int[] ans){
        int i = 0, j = 0, k = 0;
        while (i < arr1.length && j < arr2.length) {
            if (arr1[i] < arr2[j])
                ans[k++] = arr1[i++];
            else
                ans[k++] = arr2[j++];
        }

        while (i < arr1.length)
            ans[k++] = arr1[i++];

        while (j < arr2.length)
            ans[k++] = arr2[j++];
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the size of arr1 : ");
        int n = sc.nextInt();

        int[] arr1 = new int[n];
        System.out.println("Enter the values : ");
        for (int i=0; i < n; i++){
            arr1[i] = sc.nextInt();
        }

        System.out.println("Enter the size of arr2 : ");
        int m = sc.nextInt();

        int[] arr2 = new int[m];
        System.out.println("Enter the values : ");
        for (int i=0; i < m; i++){
            arr2[i] = sc.nextInt();
        }

        int[] ans = new int[n + m];
        merge(arr1, arr2, ans);

        for (int ele : ans) {
            System.out.print(ele + " ");
        }
    }
}
