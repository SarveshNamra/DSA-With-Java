import java.util.Scanner;

public class binary_decimal {
    public static int decimal(int x){
        int pow=0;
        int dec=0;
        int last=0;

        while(x>0){
            last = x % 10;
            dec = dec + (last * (int )(Math.pow(2,pow)));
            pow++;
            x = x/10;
        }
        return dec;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int x = sc.nextInt();

        int call = decimal(x);
        System.out.println(call);
    }
}
