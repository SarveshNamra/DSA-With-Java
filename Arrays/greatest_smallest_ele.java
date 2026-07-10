package Arrays;

import java.util.*;


public class greatest_smallest_ele {
    public static void g_s(int[] arr){
        int[] dummy = new int[2];
        OptionalInt min = Arrays.stream(arr).min();
        OptionalInt max = Arrays.stream(arr).max();
        if(min.isPresent() && max.isPresent()){
            dummy[0] = min.getAsInt();
            dummy[1] = max.getAsInt();
            System.out.println("g and s " + Arrays.toString(dummy));
        }
    }

    public static int[] gratest_smallest(int[] arr){
        Arrays.sort(arr);
        int[] ans = {arr[0], arr[arr.length-1]};
        return ans;
    }

    public static void main(String[] args) {
        int[] arr = {1,4,2,5,6};
        //System.out.println("The g and s are " + g_s(arr));
        g_s(arr);
        int[] a = gratest_smallest(arr);
        System.out.println("gratest and smallest element : " + "["+a[0] + ", " + a[1] +"]");
    }
}
