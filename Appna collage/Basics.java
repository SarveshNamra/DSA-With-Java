import java.util.Scanner;

public class Basics {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
//        for (int i=0; i<n; i++) {
//            for(int j=0; j<=i; j++){
//                System.out.print("*");
//            }
//            System.out.println();
//        }

//        for(int i=0; i<n; i++){
//            for(int j=n; j>i; j--){
//                System.out.print("*");
//            }
//            System.out.println();
//        }


//        for(int i=1; i<=n; i++){
//            for(int j=1; j<=i; j++){
//                System.out.print(j);
//            }
//            System.out.println();
//        }

//        char c = 'A';
//        for(int i=0; i<n; i++){
//            for(int j=0; j<=i; j++){
//                System.out.print(c);
//                c++;
//            }
//            System.out.println();
//        }

        for(int i=0; i<n; i++){
            for(int j=n; j>i; j--){
                System.out.print(" ");
            }
            for(int k=0; k<=i; k++){
                System.out.print("*");
            }
            for(int l=1; l<=i; l++){
                System.out.print("*");
            }
            System.out.println();
        }

        for(int i=0; i<n; i++){
            for(int j=0; j<i; j++){
                System.out.print(" ");
            }
            for(int k=n; k>i; k--){
                System.out.print("*");
            }
            for(int l=n-1; l>i; l--){
                System.out.print("*");
            }
            System.out.println();
        }
    }
}
