package datastructures.linkedlist;

public class Main {

    public static void main(String[] args) {
        /*processSinglyLL();*/
        /*processDoublyLL();*/
        processCircularLL();
    }

    public static void processSinglyLL() {
        SinglyLL list = new SinglyLL();

        list.insertFirst(3);
        list.insertFirst(2);
        list.insertFirst(8);
        list.insertFirst(17);
        list.insertLast(99);
        System.out.println("Original Linked List");
        list.display();
        System.out.println("\nAfter insert in middle");
        list.insert(100,3);
        list.display();
        //list.insert(22,15); // Exception in thread "main" java.lang.NullPointerException at insert(SinglyLL.java:56)
        /*System.out.println("\nDeleted first Node value: " + list.deleteFirst());
        list.display();
        System.out.println("\nDeleted last Node value: " + list.deleteLast());
        list.display();*/
        System.out.println("Deleted specific index node: " + list.delete(1));
        list.display();
        System.out.println("\nFind the node with value=2 :: " + list.find(2));

    }

    public static void processDoublyLL() {
        DoublyLL list = new DoublyLL();

        list.insertFirst(3);
        list.insertFirst(2);
        list.insertFirst(8);
        list.insertFirst(17);

        System.out.println("------------- Original Doubly Linked List -------------");
        list.display();

        System.out.println("------------- Inserting at the last of DLL -------------");
        list.insertLast(99);
        list.display();

        System.out.println("------------- Inserting in-between of the DLL -------------");
        list.insert(8, 65);
        list.display();
        list.insert(99, 43);
        list.display();

    }

    public static void processCircularLL() {
        CircularLL list = new CircularLL();
        list.insert(8);
        list.insert(19);
        list.insert(25);
        list.insert(7);
        list.insert(34);
        list.display();

        System.out.println("------------- Deleting element from the CLL -------------");
        list.delete(72);
        list.display();
    }
}
