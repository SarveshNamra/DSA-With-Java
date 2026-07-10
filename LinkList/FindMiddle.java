// Q. Find middle element of a Linked List.

package LinkList;

public class FindMiddle {
    public static class Node{
        int data;
        Node next;
        Node(int data){
            this.data = data;
        }
    }

    public static Node findingMiddleEle(Node head){    // My own logic based on hint- use slow and fast
        Node slow = head;
        Node fast = head;

        if (fast.next == null) return fast;

        int size = 0;
        while (fast != null){
            int x = Math.floorDiv(size , 2);
            int y = size / 2;
            size++;
            fast = fast.next;
            System.out.println(size+ " Size");

            if (fast.next == null){
                for (int i=0; i<=y; i++){
                    slow = slow.next;
                }
                return slow;
            }
            //if (fast.next == null) return slow;
        }

        //for(int i=1; i<=fast.next)
        return slow;
    }

    public static Node middleEleFromRight(Node head){
        Node slow = head;
        Node fast = head;

        if (fast.next == null) return fast;

        while (fast != null && fast.next != null){
            slow = slow.next;
            fast = fast.next.next;
        }
        return slow;
    }

    public static Node middleEleFromLeft(Node head){
        Node slow = head;
        Node fast = head;

        if (fast.next == null) return fast;

        while (fast.next != null && fast.next.next != null){
            slow = slow.next;
            fast = fast.next.next;
        }
        return slow;
    }

    public static void main(String[] args) {
        Node a = new Node(19);
        Node b = new Node(5);
        Node c = new Node(18);
        Node d = new Node(49);
        Node e = new Node(7);
        Node f = new Node(3);
        Node g = new Node(20);

        a.next = b;
        b.next = c;
        c.next = d;
        d.next = e;
        e.next = f;
        //f.next = g;

        Node as = findingMiddleEle(a);
        System.out.println(as.data);

        Node bs = middleEleFromRight(a);
        System.out.println(bs.data);

        Node cs = middleEleFromLeft(a);
        System.out.println(cs.data);
    }
}
