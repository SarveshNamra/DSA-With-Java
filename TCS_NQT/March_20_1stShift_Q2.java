package TCS_NQT;

import java.util.*;

public class March_20_1stShift_Q2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        sc.nextLine();

        String s[] = new String[n];
        String r[] = new String[n];
        Double a[] = new Double[n];
        Long t[] = new Long[n];

        for(int i=0; i < n; i++){
            String line = sc.nextLine();
            String[] parts = line.split(" ");

            s[i] = parts[0];
            r[i] = parts[1];
            a[i] = Double.parseDouble(parts[2]);
            t[i] = Long.parseLong(parts[3]);
        }
        
        for(int i=0; i < n; i++){
            for (int j = i+1; j < n; j++) {
                if( (t[j] - t[i]) <= 60){
                    if (s[i].equals(s[j]) && r[i].equals(r[j]) && Math.abs(a[i] - a[j]) < 0.0001){
                        System.out.printf("%s %s %.2f %d\n", s[j], r[j], a[j], t[j]);
                    }
                }
            }
        }
    }
}
