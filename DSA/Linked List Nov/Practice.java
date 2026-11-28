public class Practice {
    

    public static class Node {
        int data;
        Node next;

        Node(int data) {
            this.data = data;
        }
    }


    public  static class LinkedList {
        Node head = null;
        Node tail = null;
        int size = 0;


        // Display LinkedList
        void display() {
            Node temp = head;
            while (temp != null) {
                System.out.print(temp.data + " ");
                temp = temp.next;
            }
            System.out.println();
        }

        // insert at End
        void insertAtEnd(int val) {
            Node temp = new Node(val);

            if(head == null) {
                head = temp;
                tail = temp;
            } else {
                tail.next = temp;
                tail = temp;
            }
            size++;
        }

        void insertAtHead(int val) {
            Node temp = new Node(val);
            if(head == null) {
                head = tail = temp;
            } else {
                temp.next = head;
                head = temp;
            }
            size++;
        }

        // insert at given index
        void insertAtIndex(int idx, int val) {
            Node newData = new Node(val);
            Node temp = head;

            if(idx == 0) {
                insertAtHead(val);
                return;
            }

            if(idx >= size) {
                insertAtEnd(val);
                return;
            }

            for(int i = 0; i<idx - 1; i++) {
                temp = temp.next;
            }
            newData.next = temp.next;
            temp.next = newData;

            size++;
        }
        
    }


    public static void main(String[] args) {
        LinkedList list = new LinkedList();

        list.insertAtEnd(5);
        list.display();
        list.insertAtEnd(45);
        list.display();
        list.insertAtEnd(12);
        list.display();
        list.insertAtEnd(4);
        list.display();

        list.insertAtHead(3);
        list.display();
        list.insertAtHead(7);
        list.display();

        list.insertAtEnd(67);
        list.display();

        list.insertAtIndex(3, 13);
        list.display();

        // length of LinkedList
        System.out.println("Length of Linked List: " + list.size);
    }
}
