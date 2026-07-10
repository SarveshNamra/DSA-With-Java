package Cognizant_PYQ;

import java.util.Arrays;
import java.util.HashSet;

public class UniqueAirportCode {
    public static int uniqueCode(String str, int n){
        HashSet<Object> unique = new HashSet<>();

        for (int i=0; i<n; i+=3){
            String part = str.substring(i,i+3);

            char[] ch = part.toCharArray();
            Arrays.sort(ch);
            String normalized = new String(ch);

            unique.add(normalized);
        }

        return unique.size();
    }

    public static void main(String[] args) {
        int n = 12;
        String str = "ABCZABCADDAC";
        System.out.println(uniqueCode(str, n));
    }
}
