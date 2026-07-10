// IMP que. Asked in interview.

//  ------------ Not been able to solve by hints + own logic ------------



package LinkList;

public class reverseList {
    public static class Node{
        int data;
        Node next;
        Node(int data){
            this.data = data;
        }
    }

    public static void display(Node head){
//        Node temp = head;
//        while (temp != null){
//            System.out.println(temp.data + " ");
//            temp = temp.next;
//        }
        if (head == null) return;
        System.out.println(head.data + " ");
        display(head.next);
    }

//    public static void reverseDisplay(Node head){
//        if (head == null) return;
//        reverseDisplay(head.next);
//        System.out.println(head.data + " ");
//    }

    public static Node reverseNode(Node head){
//        if (head == null) return null;
//        Node tempR =new Node(0);
//        //Node counter = head;
//        if (head.next == null) return head;
//        //counter = counter.next;  // 1 > 2 > 3 > 4 > 5 > null
//        //                                        c
//        reverseNode(head.next);
//
//        //System.out.println(counter.data + " ");
//        tempR.next = head; // 0  > 5  // 0 > 5 > 4 > 5 > null
//        tempR.next.next = tempR;
//        tempR = head; //        t=c
//
//        return tempR; // 0 > 5 > null

        if (head == null || head.next == null) return head;
        
        Node newHead = reverseNode(head.next);

        head.next.next = head;
        head.next = null;

        return newHead;
    }

    public static void main(String[] args) {
        Node a = new Node(1);
        Node b = new Node(2);
        Node c = new Node(3);
        Node d = new Node(4);
        Node e = new Node(5);

        a.next = b;
        b.next = c;
        c.next = d;
        d.next = e;

        display(a);
        System.out.println();
//        reverseDisplay(a);
//        System.out.println();

        Node x = reverseNode(a);
        display(x);


    }
}
