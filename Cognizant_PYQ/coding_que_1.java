package Cognizant_PYQ;

public class coding_que_1 {
    public static int totalPowerReduce(int B, String seq){
        int count = 0;
        int power = B;

        for (int i = 0; i < seq.length(); i++) {
            char ch = seq.charAt(i);

            if (ch == 'C'){
                power++;
            }
            else if (ch == 'H'){
                if (power > 0){
                    power--;
                    count++;
                }
                if (power == 0){
                    break;
                }
            }
        }
        return count;
    }

    public static void main(String[] args) {
        int B = 3;
        String seq = "HHBCCCHHHH";
        //String seq = "HBH";
        //String seq = "CBC";
        //String seq = "HHHHHHHH";

        int result = totalPowerReduce(B, seq);
        System.out.println(result);
    }
}
