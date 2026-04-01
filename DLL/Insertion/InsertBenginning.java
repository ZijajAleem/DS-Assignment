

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
public class InsertBenginning {
  public static void main(String[] args) {
    
    Node head = new Node (28);
    Node second = new Node (30);

    head.next = second;
    second.prev = head;
    Node newNode = new Node (56);
    newNode.next = head;
    head.prev = newNode;
    head = newNode;

    Node temp = head;
    while (temp != null) {
      System.out.print(temp.data + " ");
      temp = temp.next;
    }
    System.out.println("\nMy name is Zijaj Aleem");
    System.out.println("Seat number: EB25210006110");
  }
}
