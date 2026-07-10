package Recursion;

public class Find_No_In_Array {
    private static boolean flag = false;

    public static boolean exists(int[] arr, int ele, int idx) {
//        if (arr[idx] == ele) {
//            return flag = true;
//        }
//        if (idx == arr.length - 1) return false;
//        exists(arr, ele, idx + 1);
//        if (flag == false) return false;
//        return true;

        if (idx == arr.length) return false;
        if (arr[idx] == ele) return true;
        return exists(arr, ele, idx + 1);
    }

    public static void main(String[] args) {
        int[] arr = {1,3,5,2,89,23,45,0};

        int ele = 10;
        System.out.println(exists(arr, ele, 0));
    }
}
