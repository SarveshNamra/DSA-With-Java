package TCS_2027;

import java.util.Scanner;

public class automobile_company {
    public static void main (String[] args) {
        Scanner sc = new Scanner(System.in);
        int v = sc.nextInt();
        int w = sc.nextInt();

        if (w < 2 || w % 2 != 0 || v >= w)
            System.out.println("INVALID INPUT");
        else {
            int fw = (w - 2 * v) / 2;
            int tw = v - fw;
            if (tw < 0 || fw < 0)
                System.out.println("INVALID INPUT");
            else
                System.out.println("TW=" + tw + "FW=" + fw);
        }

        sc.close();
    }
}
