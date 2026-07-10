package Arrays;

import java.util.*;

public class AddToArrays {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter arr1 size : ");
        int n1 = sc.nextInt();
        System.out.println();

        System.out.println("Enter arr1 values : ");
        int[] arr1 = new int[n1];
        for (int i=0; i < n1; i++) {
            arr1[i] = sc.nextInt();
        }

        System.out.print("Enter arr2 size : ");
        int n2 = sc.nextInt();
        System.out.println();

        System.out.println("Enter arr2 values : ");
        int[] arr2 = new int[n2];
        for (int i=0; i < n2; i++) {
            arr2[i] = sc.nextInt();
        }

        // 1,2,5,0,9  + 9,5,3
        // 2,3,4 + 9,9,6,7
        // 9,9 + 9,9
        ArrayList<Integer> ans = new ArrayList<>();
        int carry = 0;
        int i = n1 -1;
        int j = n2 - 1;

        if (n1 > n2) {
            while (i >= 0) {
                int sum = arr1[i] + carry;
                if (j >=0 ) {
                    sum += arr2[j];
                    j--;
                }
                ans.add(sum % 10);
                carry = sum / 10;
                i--;
            }
        }

        else if (n2 > n1) {
            while (j >= 0) {
                int sum = arr2[j] + carry;
                if (i >= 0) {
                    sum += arr1[i];
                    i--;
                }
                ans.add(sum % 10);
                carry = sum / 10;
                j--;
            }
        }
        else {
            while (i >= 0) {
                int sum = arr1[i] + arr2[j] + carry;
                ans.add(sum % 10);
                carry = sum / 10;
                i--;
                j--;
            }
        }

        if (carry != 0) ans.add(carry);

        Collections.reverse(ans);

        System.out.println("Resulting Array after addition : ");
        for (int n=0; n < ans.size(); n++) {
            System.out.println(ans.get(n));
        }
    }
}
