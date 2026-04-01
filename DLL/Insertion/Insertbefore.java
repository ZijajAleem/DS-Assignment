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
public class Insertbefore {
  public static void main(String[] args) {
    System.out.println("Inserting 60 before 65");
    Node head = new Node(55);
    Node second = new Node(65);
    Node third = new Node(75);
    head.next = second;
    second.prev = head;
    second.next = third;
    third.prev = second;

    Node temp = head;
    while (temp != null && temp.data != 65) {
      temp = temp.next;
    }
    if(temp != null) {
      Node newNode = new Node(60);
      newNode.next = temp;
      newNode.prev = temp.prev;
      if (temp.prev != null) 
        temp.prev.next = newNode;
        temp.prev = newNode;
    }
    temp = head;
    while (temp != null) {
      System.out.print(temp.data + " ");
      temp = temp.next;
    }
    System.out.println("\nMy name is Zijaj Aleem");
    System.out.println("Seat number: EB25210006110");
  }
}
