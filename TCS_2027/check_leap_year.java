package TCS_2027;

import java.util.Scanner;

public class check_leap_year {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int y = sc.nextInt();

        if (y % 400 == 0 || (y % 4 == 0 && y % 100 != 0))
            System.out.println("Leap Year");
        else
            System.out.println("Not a Leap Year");
        sc.close();
    }
}
