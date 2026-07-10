package LinkList;

public class CycleInLL {
    public static class Node{
        int data;
        Node next;
        Node(int data){
            this.data = data;
        }
    }

    public static boolean cyclicLL(Node head){
        Node slow = head;
        Node fast = head;

        if (head == null || head.next == null) return false;

        while(fast != null){
            if (slow == null || fast.next == null) return false;
            slow = slow.next;
            fast = fast.next.next;
            if (fast == slow) return true;
        }

        return false;
    }

    // 32 > 72 > 2 > 15. > 72 > 2....
// 32 > 72 > 2 > 15 > 43. > 72 > 2....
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
        d.next = b;

        //display(a);
        System.out.println();

        System.out.println(cyclicLL(a));
        //display(a);
    }
}
