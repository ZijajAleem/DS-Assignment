class Node {
    int data;
    Node next;
    Node prev;

    Node(int data) {
        this.data = data;
        next = null;
        prev = null;
    }
}

public class DeleteBeginning1 {
    public static void main(String[] args) {

        Node head = new Node(64);
        Node second = new Node(21);
        Node third = new Node(73);

        head.next = second;
        second.prev = head;
        second.next = third;
        third.prev = second;

        System.out.println("Original list:");

        Node current = head;
        while (current != null) {
            System.out.print(current.data + " ");
            current = current.next;
        }

        if (head != null) {
            head = head.next;
            if (head != null) {
                head.prev = null;
            }
        }

        System.out.println("\nList after deletion:");

        current = head;
        while (current != null) {
            System.out.print(current.data + " ");
            current = current.next;
        }

        System.out.println("\nMy name is Zija Aleem");
        System.out.println("Seat Number: EB25210006110");
    }
}