class Node {
  int data;
  Node next;
  
  public Node(int data) {
    this.data = data;
    this.next = null;
  }
}
public class AfterNode {
  public static void main(String[] args) {
    
    System.out.println("insering 50 after 23");
    Node head = new Node(77);
    head.next = new Node(23);
    head.next.next = new Node(55);

    Node newNode = new Node(50);
    Node current = head;
    while (current != null && current.data != 23) {
      current = current.next;
    }
    if (current != null) {
      newNode.next = current.next;
      current.next = newNode;
    }
    Node temp = head;
    while (temp != null) {
      System.out.print(temp.data + " ");
      temp = temp.next;
    }
    System.out.println("\nMy name is Ziaj Aleem");
    System.out.println("Seat Number: EB25210006110");
  }
}
