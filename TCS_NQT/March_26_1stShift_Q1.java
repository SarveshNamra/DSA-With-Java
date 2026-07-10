package TCS_NQT;

import java.util.Scanner;
import java.util.Arrays;

// "-1 2 3 4"
// print max multiplacation of it

public class March_26_1stShift_Q1 {
    public static void main(String[] args) {
        Scanner obj = new Scanner(System.in);
        String st = obj.nextLine();
        System.out.println("Input String : " + st);

        String[] arrSt = st.split(",");
        int[] arrInt = new int[arrSt.length];

        for (int i = 0; i < arrInt.length; i++){
            arrInt[i] = Integer.parseInt(arrSt[i]);
        }

        Arrays.sort(arrInt);

        int max = 0;
        for (int i = 0; i < arrInt.length; i++) {
            int mul = 1;
            for (int j = i; j < arrInt.length; j++) {
                mul = mul * arrInt[j];
            }

            max = Math.max(mul, max);
        }

        System.out.println(max);
    }
}
