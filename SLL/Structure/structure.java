class Node {
    int data;
    Node next;

    Node(int data) {
        this.data = data;
        this.next = null;
    }
}
public class structure {
    public static void main(String[] args) {
    Node head;
    head = new Node(98);
    head.next = new Node(23);   
    head.next.next = new Node(55);  

    Node current = head;
    System.out.println("SLL:");
    while (current != null) {
        System.out.print(current.data + " ");
        current = current.next;
    }
    System.out.println("NULL");
    System.out.println("\nMy name is Ziaj Aleem");
    System.out.println("Seat Number: EB25210006110");
  }
}