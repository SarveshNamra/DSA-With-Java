package LinkList;

public class BasicLinkList {
    public static void display(Node head){
        Node temp = head;
        while(temp != null){
            System.out.print(temp.data + " ");
            temp = temp.next;
        }
    }

    public static void displayRecursively(Node head){
        if (head == null) return;
        System.out.print(head.data + " ");
        displayRecursively(head.next);
    }

    public static int length(Node head){
        int count = 0;
        while(head != null){
            count++;
            head = head.next;
        }
        return count;
    }

    public static class Node{
        int data;
        Node next;   // the next address of node is stored in current node of type node(like- data is of type int).
        Node(){ }
        Node(int data){
            this.data = data;
        }
    }

    public static void main(String[] args) {
        Node a = new Node();
        System.out.println(a);
        System.out.println(a.data);
        System.out.println(a.next);

        Node b = new Node(3);
        Node c = new Node(5);
        Node d = new Node(7);
        Node e = new Node(1);

        a.next = b;
        b.next = c;
        c.next = d;
        d.next = e;
        System.out.println(b);
        System.out.println(a.next);
        System.out.println(a.next.data);

        display(a);
        System.out.println();

        displayRecursively(a);
        System.out.println();

        System.out.println(length(a));
    }
}
