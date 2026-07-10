package TCS_NQT;

public class March_20_1stShift_Q1 {
    public static int Plan(int num){
        if(num == 1){
            return 2000;
        }
        else if(num > 1 && num <= 3){
            return 5000;
        }
        else if(num > 3 && num <= 6){
            return 9000;
        }
        else if(num > 6 && num <= 9){
            return 12000;
        }
        else if(num > 9 && num <= 12){
            return 15000;
        }
        else {
            throw new RuntimeException("Enter Valid Month");
        }
    }

    public static void main(String[] args){
        System.out.println(Plan(11));
    }
}
