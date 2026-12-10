package TCS_2027;

import java.util.ArrayList;
import java.util.*;

public class Divisors_of_Number {
    public static List<Integer> getDivisors(int num) {
        List<Integer> divisor = new ArrayList<>();
        for (int i = 1; i <= num; i++) {
            if (num % i == 0)
                divisor.add(i);
        }
        return divisor;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int num = sc.nextInt();
        List<Integer> result = getDivisors(num);
        System.out.println("Output: " + result);
        sc.close();
    }
}
