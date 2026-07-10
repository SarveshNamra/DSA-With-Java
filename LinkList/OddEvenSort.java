//

package LinkList;

public class OddEvenSort {
    public static class Node{
        int data;
        Node next;
        Node(int data){
            this.data = data;
        }
    }

    public static Node oddeven(Node head){
        if(head == null || head.next == null) return head;
        Node temp = head;
        Node odd = new Node(-1);
        Node tempO = odd;
        Node even = new Node(0);
        Node tempE = even;

        while(temp != null){
            if(temp.data % 2 != 0){
                //odd.next = temp;
                //odd = temp;
                tempO.next = temp;
                tempO = tempO.next;
                temp = temp.next;
            }
            else {
                //even.next = temp;
                tempE.next = temp;
                tempE = tempE.next;
                temp = temp.next;
            }
        }

        //temp = head;
        if (tempE.next == null ){
            tempO.next = even.next;
        }

        return odd.next;
    }

    public static Node evenodd(Node head){
        if(head == null || head.next == null) return head;

        Node odd = null;
        Node even = null;
        Node temp = head;
        Node tempO = null;
        Node tempE = null;

        while(temp != null){
            if(temp.data % 2 != 0){
                if (odd == null){
                    odd = temp;
                    tempO = temp;
                }
                else {
                    tempO.next = temp;
                    tempO = temp;
                }
            }
            else {
                if (even == null){
                    even = temp;
                    tempE = temp;
                }
                else{
                    tempE.next = temp;
                    tempE = temp;
                }
            }
            temp = temp.next;
        }

        if (tempO != null){
            tempO.next = even;
            return odd;
        }else {
            return even;
        }
//        even.next = null;
//        odd.next = even;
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
        Node c = new Node(4);
        Node d = new Node(7);
        Node e = new Node(5);
        Node f = new Node(1);
        Node g = new Node(6);


        a.next = b;
        b.next = c;
        c.next = d;
        d.next = e;
        e.next = f;
        f.next = g;

        //Node sortedlist = oddeven(a);
        System.out.println();
        //display(sortedlist);

        Node newSortList = evenodd(a);
        display(newSortList);
    }
}
