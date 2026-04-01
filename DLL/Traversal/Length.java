public class Length {

    static class Node {
        int data;
        Node next;
        Node prev;

        Node(int data) {
            this.data = data;
            next = null;
            prev = null;
        }
    }

    public static void main(String[] args) {

        Node head = new Node(47);
        Node second = new Node(58);
        Node third = new Node(69);

        head.next = second;
        second.prev = head;
        second.next = third;
        third.prev = second;

        int count = 0;
        Node current = head;

        while (current != null) {
            count++;
            current = current.next;
        }

        System.out.println("Length of the linked list: " + count);
        System.out.println("\nMy name is Zijaj Aleem");
        System.out.println("Seat Number: EB25210006110");
    }
}