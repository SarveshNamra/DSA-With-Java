package Stacks;

import java.util.Stack;

public class removeConsecutiveSubsequences {
    public  static int[] consecutive(int[] arr){
        Stack<Integer> st = new Stack<>();

        for(int i=0; i < arr.length; i++){
            if( st.size() == 0 || st.peek() != arr[i]) st.push(arr[i]);

            else if( st.peek() == arr[i] ){
                if(  i == arr.length - 1 || arr[i] != arr[i+1] ) st.pop();
            }
        }

        int[] ans = new int[st.size()];
        for (int i = ans.length-1; i >= 0; i--){
            ans[i] = st.pop();
        }
        return ans;
    }

    public static void main(String[] args) {
        int[] arr = {1,2,2,2,3,3,4,3,5,5,5,2};
        int[] res = consecutive(arr);
        for(int i=0; i < res.length; i++){
            System.out.print(res[i] + " ");
        }
    }
}
