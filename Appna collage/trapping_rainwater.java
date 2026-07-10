public class trapping_rainwater {
    public static int rainwater(int arr[]){
        int[] rightmax = new int[arr.length];
        int[] leftmax = new int[arr.length];

        leftmax[0] = arr[0];
        for(int i=1; i<leftmax.length; i++){
            leftmax[i] = Math.max(arr[i], leftmax[i-1]);
        }

        rightmax[arr.length-1] = arr[arr.length-1];
        for(int j=arr.length-2; j>=0; j--){
            rightmax[j] = Math.max(arr[j], rightmax[j+1]);
        }

        int trap_water = 0;
        for(int i=0; i<arr.length; i++){
            int water_level = Math.min(rightmax[i], leftmax[i]);
            trap_water += water_level - arr[i];
        }

        return trap_water;
    }

    public static void main(String[] args) {
        int arr[] = {4,2,0,6,3,2,5};
        System.out.println("Ans : "+ rainwater(arr));
    }
}
