package OOPQue;

import java.util.ArrayList;
import java.util.Arrays;

public class MakingArrayList {
    public static class Arraylist{
        int[] arr = new int[5];
        int idx = 0;
        int count = 0;

        public void add(int i){
            if(count == arr.length){
                int[] newArr = Arrays.copyOf(arr, arr.length*2);
                arr = newArr;
            }
            arr[idx] = i;
            idx++;
        }

        public int size(){
            for (int i=0; i<=idx; i++){
                count = i;
            }
            return count;
        }

        public void set(int i, int v){
            arr[i] = v;
        }

        @Override
        public String toString(){
            StringBuilder sb = new StringBuilder();
            sb.append("[");
            for (int i=0; i<idx; i++){
                sb.append(arr[i]);
                if (i < idx-1){
                    sb.append(", ");
                }
            }
            sb.append("]");
            return sb.toString();
        }
    }


    public static void main(String[] args) {
        Arraylist arr1 = new Arraylist();
        arr1.add(1);
        arr1.add(2);
        arr1.set(1, 3);

        System.out.println(arr1);
        System.out.println(arr1.size());

        ArrayList ar = new ArrayList<>();
        ar.add(1);
        ar.add(4);
        ar.size();
        System.out.println(ar);
        System.out.println(ar.size());

    }
}
