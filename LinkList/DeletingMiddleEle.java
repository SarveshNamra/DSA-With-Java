// Q. Deleting the middle node of Linked List

package LinkList;

public class DeletingMiddleEle {

    public static class Node{
        int data;
        Node next;
        Node(int data){
            this.data = data;
        }
    }

    public static Node deleteMiddle(Node head){
        Node slow = head;
        Node fast = head;

        if (fast.next == null) return null;

        while (fast.next.next != null && fast.next.next.next != null){
            slow = slow.next;
            fast = fast.next.next;
        }
        slow.next = slow.next.next;

        return slow;
    }

    public static void display(Node head){
        Node temp = head;
        while(temp != null){
            System.out.print(temp.data + " ");
            temp = temp.next;
        }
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

        display(a);
        deleteMiddle(a);
        System.out.println();
        display(a);
    }
}
