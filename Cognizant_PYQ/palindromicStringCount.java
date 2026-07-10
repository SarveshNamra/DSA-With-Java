package Cognizant_PYQ;

import java.util.Scanner;

public class palindromicStringCount {
    public static int countPalindromicString(String str,int m){
        int size = str.length();
        int count = 1;

        for (int i=0; i < size / 2; i++){
            char left = str.charAt(i);
            char right = str.charAt(size - 1 - i);
            if (left == '?' && right == '?'){
                count = (count * 26) % m;
            }
            else if (left == '?' || right == '?'){
                count = (count * 1) % m;
            }
            else if(right != left){
                return 0;
            }
        }
        if(size % 2 == 1 && str.charAt(size/2) == '?'){
            count = (count * 26) % m;
        }
        return count % m;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int m = sc.nextInt();
        Scanner sc1 = new Scanner(System.in);
        // input: ca?d
        // input: ac?
        // input: d?s?d
        String str = sc1.nextLine();
        System.out.println(countPalindromicString(str,m));
    }
}
