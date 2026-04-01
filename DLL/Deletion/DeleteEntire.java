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
public class DeleteEntire {
  public static void main(String[] args) {
    Node head = new Node(43);
    Node second = new Node(54);
    Node third = new Node(65);

    head.next = second;
    second.prev = head;
    second.next = third;
    third.prev = second;
    System.out.println("Before deletion:");
    Node current = head;
    while (current != null) {
      System.out.print(current.data + " ");
      current = current.next;
    }
    System.out.println("\nAfter deletion:");
    current = head;
    while (current != null) {
      Node nextNode = current.next;
      current.prev = null;
      current.next = null;
      current = nextNode;
    }
    head = null;
    System.out.println("List has been deleted.");
    System.out.println("\nMy name is Zijaj Aleem");
    System.out.println("Seat Number: EB25210006110");
  }
}