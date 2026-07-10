import java.util.*;

public class timepass {
    public static int factorial(int n){
        int f=1;

        if(n==0){
            return 1;
        }

        for(int i=1; i<=n; i++){
            f = i*f;
        }

        return f;
    }

    public static int ncr(int nx,int rx){
        int nf = factorial(nx);
        int rf = factorial(nx);

        int nmr = factorial(nx-rx);
        int c = nf/ (nmr*rf);

        return c;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int r = sc.nextInt();

        int h = ncr(n,r);
        System.out.println("Answer : "+h);

    }
}
