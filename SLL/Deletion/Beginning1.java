class Node {
  int data;
  Node next;
  
  Node(int data) {
    this.data = data;
    this.next = null;
  }
}
public class Beginning1 {
  public static void main(String[] args) {
    System.out.println("Deleting the first node from the linked list:");
    Node head = new Node(10);
    head.next = new Node(20);
    head.next.next = new Node(30);
    
   head = head.next; 
    Node current = head;
    while (current != null) {
      System.out.println(current.data);
      current = current.next;
    }
    System.out.println("\nMy name is Zijaj Aleem");
    System.out.println("Seat Number: EB25210006110");
  }
}
