package TCS_2027;
import java.util.Scanner;

public class count_ele_grater_than_all_prev_ele {
    // n = 5 -> arr = 7 4 8 2 9
    // 7 < 8 < 9 -> count = 3
    public static int totalGreaterNumber(int[] arr) {
        int count = 1;
        int currentMax = arr[0];
        for (int i = 1; i < arr.length; i++) {
            if (currentMax < arr[i]) count++;
            currentMax = Math.max(currentMax, arr[i]);
        }
        return count;
    }
    public static void main (String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();

        int[] arr = new int[n];

        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        int result = totalGreaterNumber(arr);
        System.out.println(result);
    }
}
