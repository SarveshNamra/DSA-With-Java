package TCS_2027;
import java.util.Scanner;

public class Harshad_number{
    // num = 18 -> 1 + 8 = 9 -> 18 % 9 == 0 -> return 9
    // num = 23 -> 2 + 3 = 5 -> 23 % 5 !=0 -> return -1
    // Range: 1 <= num <= 100
    public static int is_harshad_number(int num) {
        int x = num;
        int sum = 0;
        while(num != 0) {
            int digit = num % 10;
            num = num / 10;
            sum = sum + digit;
        }
        if (x % sum == 0)
            return sum;
        return -1;
    }

    public static void main (String[] args) {
        Scanner sc = new Scanner(System.in);
        int num = sc.nextInt();
        int result = is_harshad_number(num);
        System.out.println(result);
    }
}
