class Node {
  Node next;
  int data;
  
  public Node(int data) {
    this.data = data;
    this.next = null;
  }
}
public class End {
  public static void main(String[] args) {
    Node head = new Node(98);
    head.next = new Node(23);
    head.next.next = new Node(55);

    Node newNode = new Node(59);
    Node current = head;

    while (current.next != null) {
      current = current.next;
    }
    current.next = newNode;

    Node temp = head;
    while (temp != null) {
      System.out.print(temp.data + " ");
      temp = temp.next;
    }
    System.out.println("\nMy name is Ziaj Aleem");
    System.out.println("Seat Number: EB25210006110");
  }
  
}
