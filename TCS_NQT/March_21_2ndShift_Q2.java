package TCS_NQT;

import java.util.*;

public class March_21_2ndShift_Q2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();

        int[] w = new int[n];

        for(int i=0; i < n; i++){
            w[i] = sc.nextInt();
        }

        Arrays.sort(w);
        int capacity = sc.nextInt();
        int k = 0;
        int count = 0;
        for(int i=0; i < n; i++){
            if(k+w[i] <= capacity){
                k += w[i];
                count++;
            }
            else{
                break;
            }
        }
        System.out.println(count);
    }
}
