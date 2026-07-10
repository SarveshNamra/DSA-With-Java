package Searching;

public class Binary {
    // 1. Whithout recursion
    public static boolean b_search(int[] arr, int target){
        int l = 0;
        int r = arr.length-1;
        while(l <= r){
            int mid = l + (r - l) / 2;
            if(arr[mid] == target) return true;

            else if (arr[mid] < target){
                l = mid+1;
            }

            else {
                r = mid-1;
            }
        }
        return false;
    }

    // 2. Using recersion
    public static boolean recersive_b_search(int arr[], int st, int end, int target){
        if(st > end) return false;
        int mid = end + (st - end) / 2;
        if(arr[mid] == target) return true;
        else if (arr[mid] < target) {
            return recersive_b_search(arr,mid+1,end,target);
        }
        else {
            return recersive_b_search(arr, st, mid-1, target);
        }
    }

    public static void main(String[] args) {
        int[] arr = {0,1,2,3,4,5,6,7,8,9};
        System.out.println(b_search(arr, 7));

        System.out.println(recersive_b_search(arr,0, arr.length-1, 3));
    }
}
