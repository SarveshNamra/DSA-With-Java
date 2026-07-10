package Arrays;

public class findTheLastIndex {
    public static int lastIndex(int[] arrt, int x){
        int idx = 0;
        for(int i=0; i < arrt.length; i++){
            if (arrt[i] > x) idx++;
        }
        return idx;
    }

    public static void main(String[] args) {
        int[] arr = {1,3,2,4,2,2};
        System.out.println(lastIndex(arr,2));
    }
}
