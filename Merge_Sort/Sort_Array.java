package Merge_Sort;

public class Sort_Array {
    public static void main(String[] args) {
        int[] arr = {3,1,5,2,-3,-5,43,142,0};
        mergerSort(arr);

        for (int ele : arr) System.out.print(ele + " ");
    }

    private static void mergerSort(int[] arr) {
        int n = arr.length;
        if (n == 1) return;     // Array of lenght 1 is already a sorted array.

        // 1. divide arr in 2 halfs.
        int[] a = new int[n / 2];
        int[] b = new int[n - n / 2];

        int idx = 0;
        for(int i=0; i < a.length; i++) a[i] = arr[idx++];
        for(int i=0; i < b.length; i++) b[i] = arr[idx++];

        // 2. magic of recursion baba
        mergerSort(a);
        mergerSort(b);

        // 3. merge the sorted array
        merge(a, b, arr);
    }

    private static void merge(int[] a, int[] b, int[] arr) {
        int i = 0, j= 0, k = 0;
        while (i < a.length && j < b.length) {
            if (a[i] <= b[j]) arr[k++] = a[i++];
            else arr[k++] = b[j++];
        }

        while (i < a.length) arr[k++] = a[i++];
        while (j < b.length) arr[k++] = b[j++];
    }
}
