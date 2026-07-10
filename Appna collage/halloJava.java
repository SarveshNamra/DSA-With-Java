import java.util.*;
public class halloJava {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Please enter the no. : ");
        int n = sc.nextInt();
//        int rev = 0;
//        while(n>0){
//            int a = n % 10;
//            n = n / 10;
//            rev = (rev * 10) + a;
//
//        }
//        System.out.print(rev);

//
//        while(true){
//            if(n % 10 != 0 ){
//                System.out.print("Please enter the no. : ");
//                n = sc.nextInt();
//            }
//            else{
//                break;
//            }

        boolean primeno = true;
        if(n == 2){
            System.out.print("Prime");
        }
        for(int i=2; i<Math.sqrt(n); i++){
            if(n % i == 0){
                primeno = false;
            }
        }
        if(primeno == false){
            System.out.println("Non prime");
        }
        else{
            System.out.println("Prime");
        }
    }
}
