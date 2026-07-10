// Copy List with random pointer.

package LinkList;

public class RandomPointers {
    public static class Node{
        int val;
        Node next;
        Node random;

        Node(int val){
            this.val = val;
            this.next = null;
            this.random = null;
        }
    }

    public static Node copyRandomList(Node head){
        Node head2 = new Node(0);
        Node temp1 = head;
        Node temp2 = head2;
        // 7 13 11 10 1  head > 7  temp > head
        // n  7  1 11 7
        // 0 > 7          h > 0  temp2 > h

        // Creating deep copy
        while(temp1 != null){
            Node dp = new Node(temp1.val);
            temp2.next = dp;
            temp1 = temp1.next;
            temp2 = temp2.next;
        }
        head2 = head2.next;
        temp2 = head2;
        temp1 = head;

        // Alternate connection
        Node h = new Node(0);
        Node t = h;
        while (temp1 != null && temp2 != null){
            t.next = temp1;
            temp1 = temp1.next;
            t = t.next;

            t.next = temp2;
            temp2 = temp2.next;
            t = t.next;
        }
        //h = h.next;
        t = h;
        temp1 = head;
        temp2 = head2;

        // Assigning random pointers
        while (temp1 != null){
            if (temp1.random == null) temp2.random = null;
            else temp2.random = temp1.random.next;
            temp1 = temp1.next.next;
            if (temp2.next != null) temp2 = temp2.next.next;
        }
        temp1 = head;
        temp2 = head2;


        // Sepelrating the lists
        while(temp1 != null){
            temp1.next = temp2.next;
            temp1 = temp1.next;
            if (temp1 == null) break;
            temp2.next = temp1.next;
            if (temp2.next == null) break;
            temp2 = temp2.next;
        }
        return head2;
    }

    public static void display(Node head){
        Node temp = head;
        while(temp != null){
            System.out.print(temp.val + " ");
            temp = temp.next;
        }
    }

    public static void main(String[] args) {
        Node a = new Node(7);
        Node b = new Node(13);
        Node c = new Node(11);
        Node d = new Node(10);
        Node e = new Node(1);

        a.next = b;
        b.next = c;
        c.next = d;
        d.next = e;

        a.random = null;
        b.random = a;
        c.random = e;
        d.random = c;
        e.random = a;

        Node x = copyRandomList(a);
        display(x);
    }
}
