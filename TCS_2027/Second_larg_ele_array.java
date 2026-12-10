package TCS_2027;

import java.util.*;

public class Second_larg_ele_array {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] arr = new int[n];

        if (n < 2) {
            System.out.println(-1);
            return;
        }

        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        Arrays.sort(arr);

        for (int i = n - 2; i >= 0; i--) {
            if (arr[i] < arr[n - 1]) {
                System.out.println(arr[i]);
                break;
            }
        }

        System.out.println(-1);

        sc.close();
    }
}
