import java.util.Arrays;

    // Bubble Sort

public class sort {
    public static void bubble_sort(int arr[]){
        for(int i=0; i<arr.length-1; i++){
            for(int j=0; j<arr.length-i-1; j++){
                if(arr[j]>arr[j+1]){
                    int temp = arr[j];
                    arr[j] = arr[j+1];
                    arr[j+1] = temp;
                }
            }
        }
    }

    // Selection Sort

    public static void selection_sort(int arr[]){
        for(int i=0 ; i<arr.length-1; i++){
            int min_pos = i;
            for(int j=i+1; j< arr.length; j++){
                if(arr[min_pos] > arr[j]){
                    min_pos = j;
                }
            }
            int temp = arr[min_pos];
            arr[min_pos] = arr[i];
            arr[i] = temp;
        }
    }


    public static void main(String[] args) {
        int arr[] = {1,5,2,3,4};
        //bubble_sort(arr);
        selection_sort(arr);
        System.out.println(Arrays.toString(arr));
    }
}
