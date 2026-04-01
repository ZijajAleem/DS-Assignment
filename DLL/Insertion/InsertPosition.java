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
public class InsertPosition {
  public static void main(String[] args) {

    System.out.println("Inserting at position 3");
    Node head = new Node(64);
    Node second = new Node(72);
    Node third = new Node(80);

    head.next = second;
    second.prev = head;
    second.next = third;
    third.prev = second;

    Node newNode = new Node(68);
    Node temp = head;
    int position = 2; 
    int count = 1;

    while(count < position && temp != null) {
      temp = temp.next;
      count++;
    }

    newNode.next = temp.next;
    if(temp.next != null) 
      temp.next = newNode;
      newNode.prev = temp;

      temp = head;
      while(temp != null) {
        System.out.print(temp.data + " ");
        temp = temp.next;
      }
    System.out.println("\nMy name is Zijaj Aleem");
    System.out.println("Seat number: EB25210006110");
  }
}
