class Node {
    int data;
    Node next;

    Node(int data) {
        this.data = data;
        this.next = null;
    }
}
 public class Print{
  public static void main(String[] args) {
    Node head = new Node(34);
    Node second = new Node(45);
    Node third = new Node(56);

    head.next = second;
    second.next = third;

    Node current = head;
    while (current != null) {
        System.out.println(current.data);
        current = current.next;
    }
    System.out.println("\nMy name is Zijaj Aleem");
    System.out.println("Seat Number:EB25210006110");
  }
 }