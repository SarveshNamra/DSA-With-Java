package LinkList;

public class implementation {
    public static class Node{
        int data;
        Node next;
        Node(int data){
            this.data = data;
        }
    }

    public static class linklist{
        Node head = null;
        Node tail = null;
        int sizeOfList = 0;
//        void add(Node old, int newNodeVal){
//            Node temp = new Node(newNodeVal);
//            temp.next = old.next;
//            old.next = temp;
//        }

        int getIndex(int val){
            int idx = 0;
            Node temp = head;
            while (temp != null){
                if(temp.data == val){
                    return idx;
                }
                idx++;
                temp = temp.next;
            }
            sizeOfList++;
            return -1;
        }

        void addInBetween(int idx, int val){
            Node temp = head;
            Node newTemp = new Node(val);

            if (idx == size()){    // This basically does that if user gives index == tail.index then insert val(new Node(val)) to it.
                insertAtTail(val);
                return;
            }

            else if (idx == 0){  // For adding new node at head position
                insertAtHead(val);
                return;
            }

            else if (idx < 0 || idx > size()){
                System.out.println("Wrong index input");
                return;
            }

            for(int i=1; i<=idx-1; i++){
                temp = temp.next;
            }
            newTemp.next = temp.next;
            temp.next = newTemp;
            sizeOfList++;
        }

        void insertAtTail(int val){
            Node temp = new Node(val);
            if(head == null){    // If empty list.
                head = temp;
            }
            else {
                tail.next = temp;
            }
            tail = temp;
            sizeOfList++;
        }

//        void display(Node head){
//            if (head == null) return;
//            System.out.print(head.data + " ");
//            display(head.next);
//        }

        void display(){
            Node temp = head;
            while (temp != null){
                System.out.print(temp.data + " ");
                temp = temp.next;
            }
        }

        int size(){
            int count = 0;
            Node temp = head;
            while(temp != null){
                count++;
                temp = temp.next;
            }
            return count;
        }

        void insertAtHead(int val){
            Node temp = new Node(val);
            if (head == null){    // If empty list.
                head = temp;
                tail = temp;
            }
            else {
                temp.next = head;
                head = temp;
            }
            sizeOfList++;
        }

        int getValOf(int idx){
            if (idx < 0 || idx > size()){
                System.out.println("Index out of range");
                return -1;
            }
            Node temp = head;
            for(int i=1; i<=idx; i++){
                temp = temp.next;
            }
            return temp.data;
        }

        void deleteAt(int idx){
            Node temp = head;
            if (idx == 0){   // if head node gets deleted
                head = head.next;
                sizeOfList--;
                return; // This is done because we dont want to continue executing the function Or else the for loop,etc ahead will be executed.
            }

            for (int i=1; i<=idx-1; i++){
                temp = temp.next;
            }

            temp.next = temp.next.next;
            tail = temp;  // If deleted tail node then if we display tail node it should be updated.
            sizeOfList--;
        }
    }

    public static void main(String[] args) {
        linklist ll = new linklist();
        ll.insertAtTail(6);
        ll.insertAtTail(8);
        ll.insertAtTail(2);
        ll.insertAtTail(4);
        ll.display();
        System.out.println();

        System.out.println(ll.size());

        ll.insertAtHead(1);
        ll.display();
        System.out.println();

        System.out.println(ll.getIndex(8));
        ll.addInBetween(2,3);
        ll.display();

        System.out.println();
        System.out.println(ll.getValOf(4));

        System.out.println(ll.sizeOfList);  // This will work similar to size() function.

        ll.deleteAt(0);
        ll.display();
        System.out.println();
        System.out.println(ll.tail.data);

//        Node a = new  Node(2);
//        Node b = new Node(4);
//        Node c = new Node(1);
//
//        a.next = b;
//        b.next = c;

//        ll.display(a);
//        System.out.println();
//        ll.insertAtTail(5);
//        ll.display(a);
//        System.out.println();

//        ll.add(a, 3);
//        ll.display(a);
    }
}
