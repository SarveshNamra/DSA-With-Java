package Stacks;

import java.util.Stack;

public class basics {
    public static void main(String[] args) {
        Stack<Integer> st = new Stack<>();
        System.out.println("size is : "+ st.size());
        System.out.println(st);
        st.push(32);
        st.push(2);
        st.push(3);
        st.push(53);
        st.push(23);

        System.out.println(st.peek());
        System.out.println(st);

        st.pop();
        System.out.println(st);
        System.out.println("size is : "+ st.size());

        Stack<Integer> rt = new Stack<>();
        while (!st.isEmpty()){
            rt.push(st.pop());
        }

        System.out.println(rt);
    }
}
