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
public class InsertAfter {
  public static void main(String[] args) {
    
    System.out.println("Inserting 88 after 84");
    Node head = new Node(76);
    Node second = new Node(84);
    Node third = new Node(92);
    head.next = second;
    second.prev = head;
    second.next = third;
    third.prev = second;

    Node newNode = new Node(88);
    Node temp = head;
    while (temp != null && temp.data != 84) {
      temp = temp.next;
    }
    if (temp != null) {
      newNode.next = temp.next;
      newNode.prev = temp;
      if (temp.next != null) 
        temp.next.prev = newNode;
        temp.next = newNode;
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
