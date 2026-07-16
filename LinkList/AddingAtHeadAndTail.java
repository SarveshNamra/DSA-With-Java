package LinkList;

class Node {
    int val;
    Node next;
    Node(int val) {
        this.val = val;
    }
}

class Linkedlist {
    Node head;
    Node tail;
    int size;
    void addAtHead(int val) {
        Node temp = new Node(val);
        if (head == null) head = tail = temp;
        else {
            temp.next = head;
            head = temp;
        }
        size++;
    }

    void addAtTail(int val) {
        Node temp = new Node(val);
        if (tail == null) head = tail = temp;
        else {
            tail.next = temp;
            tail = temp;
        }
        size++;
    }

    void deleteAtHead() {
        if (head == null)  {
            System.out.println("List is Empty");
            return;
        }
        head = head.next;

        if (head == null) tail = null;
        size--;
    }

    int get(int idx) {
        Node temp = head;
        for (int i = 1; i <= idx; i++) {
            temp = temp.next;
        }

        return temp.val;
    }

    int search(int val) {
        Node temp = head;
        if (head == null) return -1;
        int idx = 0;
        while (temp != null) {
            if (temp.val == val) return idx;
            temp = temp.next;
            idx++;
        }
        return -1;
    }

    void diaplay() {
        if (head == null) return;
        Node temp = head;
        while(temp != null) {
            System.out.print(temp.val + " ");
            temp = temp.next;
        }
        System.out.println();
    }
}

public class AddingAtHeadAndTail {
    public static void main(String[] args) {
        Linkedlist ll = new Linkedlist();
        ll.addAtTail(10);
        ll.addAtTail(20);
        ll.addAtTail(30);
        ll.addAtTail(40);

        ll.addAtHead(0);
        ll.diaplay();

        ll.deleteAtHead();
        ll.diaplay();
        System.out.println(ll.size);

        System.out.println(ll.get(2));
        System.out.println(ll.search(20));
    }
}
