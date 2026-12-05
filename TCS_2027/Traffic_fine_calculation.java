package TCS_2027;

import java.util.Scanner;

public class Traffic_fine_calculation {
    // n = 4 -> arr = 5 2 3 7 -> date = 12 -> fineAmount = 200
    // if the date is even, vechiles with odd numbers are fined x amount each.
    // if the date is odd, vechiles even numbers are fined x amount each.

    public static int calculateTotalFine(int[] arr, int date, int fineAmount) {
        int totalAmount = 0;

        if (date % 2 == 0) {
            for (int i=0; i < arr.length; i++) {
                if (arr[i] % 2 != 0) totalAmount += fineAmount;
            }
        }

        if (date % 2 != 0) {
            for (int i=0; i < arr.length; i++) {
                if (arr[i] % 2 == 0) totalAmount += fineAmount;
            }
        }

        return totalAmount;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] arr = new int[n];

        for (int i=0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        int date = sc.nextInt();
        int fineAmount = sc.nextInt();

        int result = calculateTotalFine(arr, date, fineAmount);
        System.out.println(result);
    }
}
