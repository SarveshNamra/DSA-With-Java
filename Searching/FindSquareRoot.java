package Searching;

public class FindSquareRoot {
    public static int squareRoot(int x){
        int st = 0;
        int end = x;
        int a = -1;
        while (st <= end){
            int mid = end + (st - end) / 2;
            if (mid * mid == x) return mid;
            else if (mid * mid < x) {
                a = mid;
                st = mid + 1;
            }
            else {
                end = mid - 1;
            }
        }
        return a;
    }

    public static void main(String[] args) {
        int x = 24;
        System.out.println(squareRoot(x));
    }
}
    