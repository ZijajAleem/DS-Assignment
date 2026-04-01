class Node{
  int data;
  Node next;
  Node prev;

  Node(int data) {
    this.data = data;
    next = null;
    prev = null;
  }
} 
public class InsertEnding {
  public static void main(String[] args) {
    
    Node head = new Node(90);
    Node second = new Node(80);

    head.next = second;
    second.prev = head;

    Node newNode = new Node(70);

    Node temp = head;
    while (temp.next != null) {
      temp = temp.next;
    }
    temp.next = newNode;
    newNode.prev = temp;

    temp = head;
    while (temp != null) {
      System.out.print(temp.data + " ");
      temp = temp.next;
    }
    System.out.println("\nMy name is Zijaj Aleem");
    System.out.println("Seat number: EB25210006110");
  }
}
