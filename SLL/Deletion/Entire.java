class Node {
  int data;
  Node next;
  
  public Node(int data) {
    this.data = data;
    this.next = null;
  }
}
public class Entire {
  public static void main(String[] args) {
    Node head = new Node (64);
    head.next = new Node(72);
    head.next.next = new Node(73);

    head=null;
    if(head==null){
      System.out.println("Linked List is empty");
    }
    System.out.println("\nMy name is Zijaj Aleem");
    System.out.println("Seat Number: EB25210006110");
  }
}
