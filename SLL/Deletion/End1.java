class Node {
  int data;
  Node next;
  
  Node(int data) {
    this.data = data;
    this.next = null;
  }
}
public class End1 {
  public static void main(String[] args) {
    
    Node head = new Node(98);
    head.next = new Node(45);
    head.next.next = new Node(32);

    Node current = head;
    while (current.next.next != null) {
      current = current.next;
    }
    current.next = null;

    Node temp = head;
    while (temp != null) {
      System.out.println(temp.data+" ");
      temp = temp.next;
    }
    System.out.println("\nMy name is Zijaj Aleem");
    System.out.println("Seat Number: EB25210006110");
  }
}
