package Searching;

public class find1stOccurance {
    public static int finding(int[] arr,int n){
        int st = 0;
        int end = arr.length-1;
        int fo = -1;
        while(st <= end){
            int mid = end + (st - end) / 2;
            if (arr[mid] == n){
                fo = mid;
                end = mid-1;
            }
            else if (arr[mid] < n) {
                st = mid+1;
            }
            else {
                end = mid-1;
            }
        }
        return fo;
    }

    public static void main(String[] args) {
        int[] arr = {1,1,2,2,2,5,5,5,5,5,3,3,3};
        int x = 5;
        System.out.println("First Occurance : " + finding(arr,x));
    }
}
