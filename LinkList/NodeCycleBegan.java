// Q. Find out the node where the cycle begins, i.e. the node at which the tail node points.

package LinkList;

public class NodeCycleBegan {
    public static class Node{
        int data;
        Node next;
        Node(int data){
            this.data = data;
        }
    }

    public static Node startOfCycle(Node head){
        Node fast = head;
        Node slow = head;
        Node temp = head;

        while(fast != null){
            if (slow == null || fast.next == null) break;
            slow = slow.next;
            fast = fast.next.next;
            if (slow == fast) break;
        }
        while(temp != slow){
            temp = temp.next;
            slow = slow.next;
        }
        return slow;
    }

    public static void main(String[] args) {
        Node a = new Node(32);
        Node b = new Node(72);
        Node c = new Node(2);
        Node d = new Node(15);
        Node e = new Node(43);

        a.next = b;
        b.next = c;
        c.next = d;
        d.next = e;
        e.next = c;

        System.out.println(startOfCycle(a).data);
    }
}
