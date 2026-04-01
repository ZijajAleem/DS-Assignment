class Node{
  int data;
  Node next;
  
  Node(int data){
    this.data = data;
    this.next = null;
  } 
}
public class Length {
  public static void main(String[] args) {
    Node head = new Node(7);
    head.next = new Node(8);
    head.next.next = new Node(24);
    
    int length = 0;
    Node current = head;
    while (current != null) {
      length++;
      current = current.next;
    }
    System.out.println("Length of the linked list:" + length+"\n");
    System.out.println("My name is Zijaj Aleem");
    System.out.println("Seat number:EB25210006110");
  }
}