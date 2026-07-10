package Stacks;

public class LinedlistImplementation {
    public static class Node{    // User defined data type
        int val;
        Node next;
        Node(int val){
            this.val = val;
        }
    }
    public static class LLStack{   // User defined data Structure
        private Node head = null;
        private int size = 0;
        void push(int x){
            Node newNode = new Node(x);
            newNode.next = head;
            head = newNode;
            size++;
        }

        int pop(){
            if(head != null) {
                int x = head.val;
                head = head.next;
                size--;
                return x;
            }
            else {
                System.out.println("Stack is Empty !");
            }
            return -1;
        }

        int peek(){
            if (head == null){
                System.out.println("Stack is Empty !");
                return -1;
            }
            return head.val;
        }

        void displayRev(){
            Node temp = head;
            while(temp != null){
                System.out.print(temp.val + " ");
                temp = temp.next;
            }
            System.out.println();
        }

        void display_rev(Node h){
            if(h == null) return;
            display_rev(h.next);
            System.out.print(h.val + " ");
        }
        void display(){
            display_rev(head);
            System.out.println();
        }

        int size(){    // getter
            return size;
        }

        boolean isEmpty(){
            if(size==0) return true;
            return false;
        }
    }

    public static void main(String[] args) {
        LLStack st = new LLStack();
        st.push(4);
        st.display();
        st.push(5);
        st.display();
        st.push(1);
        st.display();
        st.peek();
        st.pop();
        st.push(2);
        st.display();
        System.out.println(st.size());
        st.displayRev();
    }
}
