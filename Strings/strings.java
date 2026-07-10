package Strings;

import java.util.Scanner;

public class strings {
    public static void main(String[] args) {
//        char[] arr = new char[10];   // String is an character array
//        Scanner scanner = new Scanner(System.in);
//
//        System.out.println("Enter 10 characters:");
//
//        for (int i = 0; i < arr.length; i++) {
//            String input = scanner.next();  // Read next token
//            arr[i] = input.charAt(0);       // Take the first character
//        }
//
//        System.out.println("You entered:");
//        for (char c : arr) {
//            System.out.print(c + " ");
//        }
//
//        scanner.close();

        Scanner sc = new Scanner(System.in);
        String s = "Hallo World";
////  .length()
//        System.out.println(s.length());
////  .charAt()
//        System.out.println(s.charAt(3));
////  .indexOf()
//        System.out.println(s.indexOf('o'));
//
// compareTo()
        /*str == gtr => 0
        * str > gtr (lexographically) => +ve
        * str < gtr => -ve*/

//        System.out.println("compareTo()");
        String str = "abc";
        String gtr = "abc";
        String str1 = "acc";
        String gtr1 = "zbc";
//        System.out.println(str.compareTo(gtr));
//        System.out.println(str.compareTo(gtr1));
//        System.out.println(str1.compareTo(gtr));

//        System.out.println(s.contains("allo"));
//        System.out.println(s.startsWith("Hal"));
//        System.out.println(s.endsWith("rlh"));
//
//        System.out.println(s.toUpperCase());
//        System.out.println(str.concat(gtr));

        System.out.println(str+10+20);
        System.out.println(10+20+str);

        str += 'r';
        System.out.println(str);

    }
}
