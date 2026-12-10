package TCS_2027;

import java.util.Scanner;

public class max_guests_on_cruise {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        int[] entering = new int[t];
        int[] leaving = new int[t];

        for (int i=0; i < t; i++) {
            entering[i] = sc.nextInt();
        }
        for (int i=0; i < t; i++) {
            leaving[i] = sc.nextInt();
        }

        int current = 0;
        int maxCount = 0;

        for (int i = 0; i < t; i++) {
            current = current + entering[i] - leaving[i];
            maxCount = Math.max(current, maxCount);
        }

        System.out.println(maxCount);
        sc.close();
    }
}
