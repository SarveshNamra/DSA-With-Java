package OOPQue;

import java.util.Scanner;

public class Lcm_Hcf {

    public static int lcm(int n1, int n2){
        int max = Math.max(n1,n2);
        for(int i=max; ;i++){
            if(i%n1 == 0 && i%n2==0) return i;
        }
    }

    public static int gcf(int n1, int n2){
        int min = Math.min(n1, n2);
        int temp = 0;
        for (int i=1; i<=min; i++){
            if(n1%i == 0 && n2%i == 0) {temp = i;}
        }
        return temp;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int num1 = sc.nextInt();
        int num2 = sc.nextInt();

        System.out.println(lcm(num1,num2));
        System.out.println(gcf(num1,num2));
    }

}
