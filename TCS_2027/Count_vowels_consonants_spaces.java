package TCS_2027;

import java.util.Scanner;

public class Count_vowels_consonants_spaces {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String st = sc.nextLine();
        st = st.toLowerCase();

        int vowCount = 0;
        int consonCount = 0;
        int spaceCount = 0;

        for (int i = 0; i < st.length(); i++) {
            char ch = st.charAt(i);
            if (ch == 'a' || ch == 'e' || ch == 'i' || ch == 'o' || ch == 'u')
                vowCount++;
            else if (ch == ' ')
                spaceCount++;
            else
                consonCount++;
        }

        System.out.println("Vowels: " + vowCount);
        System.out.println("Consonants: " + consonCount);
        System.out.println("Spaces: " + spaceCount);

        sc.close();
    }
}
