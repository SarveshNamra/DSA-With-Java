package Cognizant_PYQ;

public class LongestEvenVowelWord {
    public static String findLongestWord(String sentence){
        if (sentence.length() == 0) return "00";
        String result = "00";

        String[] words = sentence.split("\\s+");
        int max = 0;

        for(int i=0; i < words.length; i++){
            char ch = words[i].charAt(0);
            if(words[i].length() % 2 == 0 && ( ch == 'a' || ch == 'e' || ch == 'i' || ch == 'o' || ch == 'u' )){
                if ( words[i].length() > max ){
                    max = words[i].length();
                    result = words[i];
                }
            }
        }
        return result;
    }

    public static void main(String[] args) {
        System.out.println(findLongestWord("I am enjoying the online education"));
    }
}
