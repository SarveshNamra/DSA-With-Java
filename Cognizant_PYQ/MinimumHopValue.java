package Cognizant_PYQ;

public class MinimumHopValue {
    public static int hopCount(int[] arr){
        if (arr.length == 0) return -1;

        int i = 0;
        int h = 1;

        while (i < arr.length){
            if (h > arr.length) return -1; // No valid hop found

            if( arr[i] % 2 == 0 ) i = i + h;
            else {
                i = 0;
                h = h + 1;
            }
        }
        return h;
    }

    public static void main(String[] args) {
        int[] arr1 = {2,4,5,6,8,10};
        System.out.println(hopCount(arr1));

        int[] arr2 = {2,3,4,6,8,10,12};
        System.out.println(hopCount(arr2));

        int[] arr3 = {2,4,6,8,10,12};
        System.out.println(hopCount(arr3));

        int[] arr4 = {};
        System.out.println(hopCount(arr4));

        int[] arr5 = {1,3,5};
        System.out.println(hopCount(arr5));
    }
}
