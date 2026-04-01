class Node{
  int data;
  Node next;
  
  Node(int data){
    this.data = data;
    this.next = null;
  }
}
public class Search {
  public static void main(String[]args){

    Node head = new Node(7);
    head.next = new Node(8);
    head.next.next = new Node(24);
    head.next.next.next = new Node(5);

    int search = 24;
    boolean found = false;
    Node current = head;

    while (current != null) {
      if (current.data == search) {
        found = true;
        break;
      }else{
        found = false;
      }
      current = current.next;
    }
    if (found) {
      System.out.println("Element " + search + " found in the linked list.");
    } else {
      System.out.println("Element " + search + " not found in the linked list.");
    }
    System.out.println("\nMy name is Zijaj Aleem");
    System.out.println("Seat number:EB25210006110");
  }
  
}
