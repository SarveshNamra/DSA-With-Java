// IMP que. Merge two Sorted List

package LinkList;

public class Merge2SortedList {
    public static class Node{
        int data;
        Node next;
        Node(int data){
            this.data = data;
        }
    }

    public static Node mergeTwoList(Node list1, Node list2){
        Node temp1 = list1;
        Node temp2 = list2;
        Node head = new Node(0);
        Node tempAddress = head;
        // t - 0 > null
        // 2 > 3 > 5 > 7 > 9
        // t1
        // 1 > 4 > 6 > 8
        //    t2

        while(temp1 != null && temp2 != null){
            if (temp2.data < temp1.data){

                tempAddress.next = temp2;
                temp2 = temp2.next;
            }
            else {        // t2 > t1
                tempAddress.next = temp1;
                temp1 = temp1.next;
            }
            tempAddress = tempAddress.next;
        }

        if (temp1 != null){
            tempAddress.next = temp1;
        }
        else {
            tempAddress.next = temp2;
        }

        return head.next;
    }

    public static Node mergeList(Node list1, Node list2){      // Without extra space.
        Node temp1 = list1;
        Node temp2 = list2;
        Node head = new Node(0);
        Node temp = head;

        while(temp1 != null && temp2 != null){
            if(temp1.data > temp2.data){
                temp.next = temp2;
                temp = temp2;
                temp2 = temp2.next;
            }
            else {   // t2 > t1
                temp.next = temp1;
                temp = temp1;
                temp1 = temp1.next;
            }
        }

        if(temp1 == null){
            temp.next = temp2;
        }
        else {
            temp.next = temp1;
        }

        return head.next;
    }

    public static void display(Node head){
        Node temp = head;
        while (temp != null){
            System.out.println(temp.data + " ");
            temp = temp.next;
        }
    }

    public static void main(String[] args) {
        Node a = new Node(2);
        Node b = new Node(3);
        Node c = new Node(5);
        Node d = new Node(7);
        Node e = new Node(9);

        Node f = new Node(1);
        Node g = new Node(4);
        Node h = new Node(6);
        Node i = new Node(8);

        a.next = b;
        b.next = c;
        c.next = d;
        d.next = e;

        f.next = g;
        g.next = h;
        h.next = i;

        Node t = mergeTwoList(a,f);
        display(t);
        System.out.println();

        Node p = mergeList(a,f);
        display(p);
    }
}
