// Q. Intersection of Two Linked Lists

package LinkList;

public class FindIntersection {
    public static class Node{
        int data;
        Node next;
        Node(int data){
            this.data = data;
        }
    }

    public static Node findingIntersection(Node head1, Node head2){    // My Own logic with the help of some hints
        Node temp1 = head1;
        Node temp2 = head2;
        int size1 = 0;
        int size2 = 0;
        while(temp1 != null){
            size1++;
            temp1 = temp1.next;
        }
        while(temp2 != null){
            size2++;
            temp2 = temp2.next;
        }
        temp1 = head1;
        temp2 = head2;
        while(temp1 != null){
            temp1 = temp1.next;
            while(temp2 != null){
                if (temp1 == temp2){
                    System.out.println(temp1.data);
                    break;
                }
//                if temp1.next == temp2.next ? return temp1.next : temp2 = temp2.next;
                temp2 = temp2.next;
            }
            if (temp1 == temp2) break;
            temp2 = head2;

        }
        return null;
    }

    public static Node finding(Node head1, Node head2){
        Node temp1 = head1;
        Node temp2 = head2;
        int size1 = 0;
        int size2 = 0;

        while(temp1 != null){
            size1++;
            temp1 = temp1.next;
        }

        while(temp2 != null){
            size2++;
            temp2 = temp2.next;
        }

        temp1 = head1;
        temp2 = head2;

        if (size1 > size2){
            int diff = size1 - size2;
            for (int i=1; i<=diff; i++){
                temp1 = temp1.next;
            }
        }
        else {
            int diff = size2 - size1;
            for (int i=1; i<= diff; i++){
                temp2 = temp2.next;
            }
        }

        while (temp1 != null && temp2 != null){
            if (temp1 == temp2){
                return temp1;
            }
            temp1 = temp1.next;
            temp2 = temp2.next;
        }
        return null;
    }

    public static void main(String[] args) {
        Node a = new Node(19);
        Node b = new Node(5);
        Node c = new Node(18);
        Node d = new Node(49);
        Node e = new Node(7);

        Node f = new Node(9);
        Node g = new Node(1);
        Node h = new Node(63);

        a.next = b;
        b.next = c;
        c.next = d;
        d.next = e;

        f.next = g;
        g.next = h;
        h.next = d;

//        Node common = findingIntersection(a,f);
//        System.out.println(common.data);

        Node com = finding(a,f);
        System.out.println(com.data);
    }
}
