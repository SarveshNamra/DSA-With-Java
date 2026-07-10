package LTIMineTree;

public class self_Sufficient {
    public static int output(int n, int[] a1, int[] a2){
//        int carry = 0;
//        int borrow = 0;
//        for (int i = 0; i < n; i++) {
//            a2[i] = a2[i] - a1[i];
//        }
//        // 2,-1,2
//        Arrays.sort(a2);
//        for (int i = 0; i < n; i++) {
//            carry =
//            if ()
//        }
//    }
        int borrow = 0;
        int carry = 0;
        for(int i=0; i<a1.length; i++){
            int sub = (a1[i] + carry) - a2[i]; // 3 - 5 = -2 // b = 2 // 4 - 3 = 1 // carry = 1 // 2+carry - 4 = -1 // b = 3
            // 1 - 5 = -4 // b = 4 // 10 - 1 = 9 // carry = 9 // carry = 9 - 4 = 5 // 1+carry - 5 = 1 // carry = 1 // b = 4x return 0;
            if(sub < 0){
                while(sub!=0){
                    sub++;
                    borrow++;
                }
                carry = 0;
            }
            else {
                carry = sub;
                if(carry>borrow)  carry = carry - borrow;
            }
        }
        if (carry>0){
            return 0;
        }
        return borrow;
    }

    public static void main(String[] args) {
        int n = 3;
        int[] a1 = {1, 10, 1};
        int[] a2 = {5, 1, 5};

        System.out.println(output(n,a1,a2));
    }
}
// 5
// 1,2,3,4,5
// 1,1,1,1,1
// B = 3
// HHBCCCHHHH