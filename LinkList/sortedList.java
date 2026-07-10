//Error as i tryed to solve this code by my self 😒.

// Create a new node for new list.
// Add each element 1 by 1 to new list.
// Sort the list.
// return.


package LinkList;

public class sortedList {
    public static class Node{
        int data;
        Node next;
        Node(int data){
            this.data = data;
        }
    }

    public static Node sortedNewList(Node head){
        if(head == null || head.next == null) return head;

        Node newNode = new Node(0);
        Node addNew = newNode;

        while (head != null){
            Node nextHead = head.next;
            Node tempContext = nextHead;

            if(nextHead != null && head.data > nextHead.data){
                head.next = nextHead.next;
//                tempContext.next = head;
                nextHead.next = head;
            }

            addNew.next = head;
            addNew = head;
            head = head.next;
        }
        return newNode.next;
    }

//    public static Node sorted(Node head){
//        if (head == null) return null;
//        if (head.next == null) return head;
//
//        Node tempSorted = new Node(0);
//        Node headTempSorted = tempSorted;
//        Node sortedtail = tempSorted;
//
//        while (head != null){
//            Node tempHead = head;
//
//
//            if(head.data > sortedtail.data){
//                sortedtail.next = tempHead;
//                sortedtail = sortedtail.next;
//                //tempSorted = tempHead.next;
//            }
//
//            if(tempHead.data < sortedtail.data){
////                Node tempSortedTail = sortedtail;
//
//                tempSorted.next = tempHead;
//                tempHead.next = sortedtail;
//                //headTempSorted = tempHead;
//
//
////                headTempSorted.next = head;
////                headTempSorted = headTempSorted.next;
////                headTempSorted.next = tempSortedTail;
////                headTempSorted = tempSortedTail;
//            }
//
//            head = head.next;
//        }
//
//        return tempSorted.next;
//    }

    public static void display(Node head){
        Node temp = head;
        while(temp != null){
            System.out.println(temp.data + " ");
            temp = temp.next;
        }
    }

    public static void main(String[] args) {
        Node a = new Node(4);
        Node b = new Node(2);
        Node c = new Node(1);
        Node d = new Node(3);

        a.next = b;
        b.next = c;
        c.next = d;

        display(a);
        System.out.println();
//
//        Node x = sorted(a);
//        display(x);

        Node y = sortedNewList(a);
        display(y);
    }
}
