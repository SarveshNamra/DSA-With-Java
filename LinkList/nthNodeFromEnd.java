// Q.1. Finding nth node from the end of linked List.
// Q.2. Finging nth node from the end of linked List in one traversal.
// Q.3. Removing nth node from the end of linked List.

package LinkList;

public class nthNodeFromEnd {
    public static class Node{
        int val;
        Node next;
        Node(int val){
            this.val = val;
        }
    }

    // Q.1. ans =>
    public static Node nthNode(Node head, int n){
        int size = 0;
        Node temp = head;
        while(temp != null){
            size++;
            temp = temp.next;
        }
        int m = size;
        int nth = n;
        int cal = m-nth+1;
        temp = head;   // As while loop ends the temp is on null so to make temp node as head, we have to assign temp = head
        for (int i=1; i<cal; i++){
            temp = temp.next;
        }
        return temp;
    }

    // Q.2. ans =>
    public static Node nthNodeInOneT(Node head, int n){
        Node fast = head;
        Node slow = head;
        for (int i=1; i<=n; i++){
            fast = fast.next;
        }
        while(fast != null){
            fast = fast.next;
            slow = slow.next;
        }
        slow.next = slow.next.next;
        return slow;
    }

    // Q.3. =>
    public static Node deleteFormLast(Node head, int n){
        Node slow = head;
        Node fast = head;
        for (int i=1; i<=n; i++){
            fast = fast.next;
        }
        if (fast == null){   // This is because when if n is give nth(head node) node to delete in for loop fast goes till null
            // and because of that while gives error as fast(i.e. null).next != null is error so this checkmark is needed.
            head = head.next;
            return head;
        }
        while (fast.next != null){
            slow = slow.next;
            fast = fast.next;
        }
        slow.next = slow.next.next;
        return head;
    }

    public static void display(Node head){
        Node temp = head;
        while (temp != null){
            System.out.print(temp.val + " ");
            temp = temp.next;
        }
    }

    public static void main(String[] args) {
        Node a = new Node(13);
        Node b = new Node(64);
        Node c = new Node(12);
        Node d = new Node(5);
        Node e = new Node(32);
        Node f = new Node(1);

        a.next = b;
        b.next = c;
        c.next = d;
        d.next = e;
        e.next = f;

        Node temp = nthNode(a, 2);
        System.out.println(temp.val);

        display(a);
        System.out.println();
//        Node temp2 = nthNodeInOneT(a, 2);
//        System.out.println(temp2.val);
//        display(a);
        // Or
        //System.out.println(nthNodeInOneT(a,3).val);

        System.out.println();
        a = deleteFormLast(a,6);
        display(a);
    }
}
