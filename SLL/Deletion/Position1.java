class Node {
  int data;
  Node next;
  
  public Node(int data) {
    this.data = data;
    this.next = null;
  }
}
public class Position1 {
  public static void main(String[] args) {

    System.out.println("Deleting from position 3");
    Node head = new Node(10);
    head.next = new Node(2530);
    head.next.next = new Node(399);
    head.next.next.next = new Node(80);
    
    int position = 2; 
    
      Node temp = head;
      for (int i = 0; i<position-1; i++){
        temp = temp.next;
      }
      temp.next = temp.next.next;
    
    Node current = head;
    while (current != null) {
      System.out.println(current.data);
      current = current.next;
    }
    System.out.println("\nMy name is Zijaj Aleem");
    System.out.println("Seat Number: EB25210006110");
  }
}
