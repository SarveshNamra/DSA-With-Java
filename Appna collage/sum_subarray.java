public class sum_subarray {

    // Time complexity is O(n**3).

    public static int subarraySum(int arr[]){
        int currunt=0;
        int maxSum = Integer.MIN_VALUE;

        for(int i=0; i<arr.length; i++){
            int start = i;

            for(int j=i; j<arr.length; j++){
                int end = j;
                currunt = 0;
                for(int k=start; k<=end; k++){
                    currunt += arr[k];
                }
                System.out.println(currunt);
                if(maxSum<currunt){
                    maxSum = currunt;
                }
            }
            System.out.println();
        }
        System.out.print(maxSum);
        return 0;
    }

    // Or use prefix array to decrease time complexity to O(n**2).



    // Kadanes algorithm have time complexity O(n).

    public static void kadanes(int arr[]){
        int cs = 0;
        int ms = Integer.MIN_VALUE;
        for(int i=0; i<arr.length; i++){
            cs = cs + arr[i];
            if(cs<0){
                cs = 0;
            }
            ms = Math.max(cs , ms);
        }
        System.out.print("Max no. : "+ ms);
    }

    public static void main(String[] args) {
        int arr[] = {-2,-3,4,-1,-2,1,5,-3};
        //subarraySum(arr);
        kadanes(arr);
    }
}
