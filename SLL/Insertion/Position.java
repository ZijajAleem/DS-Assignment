class Node {
  int data;
  Node next;
  
  public Node(int data) {
    this.data = data;
    this.next = null;
  }
}
public class Position {
  public static void main(String[] args) {
    System.out.println("Inserting 21 at position 2 in the linked list:");
    

    Node head = new Node (96);
    head.next = new Node(23);
    head.next.next = new Node(55);
    head.next.next.next = new Node(12);

    int position = 3;
    int value = 21;
    Node newNode = new Node(value);
    
    Node current = head;
    for (int i = 1; i < position; i++) {
      current = current.next;
    }
    newNode.next = current.next;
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
