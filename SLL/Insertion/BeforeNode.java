class Node {
  int data;
  Node next;
  
  public Node(int data) {
    this.data = data;
    this.next = null;
  }
}
public class BeforeNode {
  public static void main(String[] args) {
    System.out.println("Inserting 50 before 23");
    Node head = new Node(98);
    head.next = new Node(23);
    head.next.next = new Node(55);

    int valuetoInsert = 59;
    int targetValue = 23;
    Node newNode = new Node(valuetoInsert);
    
    if(head.data == targetValue) {
      newNode.next = head;
      head = newNode;
    } else {
      Node current = head;
      while (current.next != null && current.next.data != targetValue) {
        current = current.next;
      }
      if (current.next != null) {
        newNode.next = current.next;
        current.next = newNode;
      }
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
