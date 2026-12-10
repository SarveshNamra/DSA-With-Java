package TCS_2027;

import java.util.Scanner;

public class Chocolate_Factory {
    // Push empty packets to the end.
    // n = 8, arr = 4 5 0 1 9 0 5 0
    // 4 5 1 9 5 0 0 0

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] arr = new int[n];

        for (int i=0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        int[] newArr = new int[n];
        int curr = 0;
        for (int i=0; i < n; i++) {
            if (arr[i] != 0) {
                newArr[curr] = arr[i];
                curr++;
            }
        }

        for (int i=0; i < n; i++) {
            if (i <= curr)
                System.out.print(newArr[i] + (i < n - 1 ? " " : ""));
            else {
                newArr[i] = 0;
                System.out.print(newArr[i] + (i < n - 1 ? " " : ""));
            }
        }

        sc.close();
    }
}
