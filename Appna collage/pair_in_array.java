public class pair_in_array {

    // Pair in array

//    public static int getpair(int arr[]){
//
//        for(int i=0; i<arr.length; i++){
//            int first = arr[i];
//            for (int j=i+1; j<arr.length; j++) {
//                System.out.print("("+first+","+arr[j]+")");
//            }
//            System.out.println();
//        }
//        return 0;
//    }


    // Subarrays

    public static int subarray(int arr[]){
        int ts=0;
        for(int i=0; i<arr.length; i++){
            for(int j=i; j<arr.length; j++){
                for(int k=i; k<=j; k++){
                    System.out.print(arr[k]+" ");
                }
                ts++;
                System.out.println();
            }
            System.out.println();
        }
        System.out.println("Total no. of subarrays : "+ts);
        return 0;
    }


    public static void main(String[] args) {
        int arr[] = {1,3,5,7,9};
        subarray(arr);
    }
}
