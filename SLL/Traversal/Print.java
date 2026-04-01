class Node {
  int data;
  Node next;
  
  Node(int data){
    this.data = data;
    this.next = null;
  }
}
public class Print {
  public static void main(String[] args) {
    Node head = new Node(7);
    head.next = new Node(8);
    head.next.next = new Node(24);
    
    printLinkedList(head);
  }
  
  public static void printLinkedList(Node head) {
    Node current = head;
    while (current != null) {
      System.out.print(current.data + " ");
      current = current.next;
    }
  }
}
