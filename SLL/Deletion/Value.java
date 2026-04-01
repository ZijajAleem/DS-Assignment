class Node {
  int data;
  Node next;
  
  public Node(int data) {
    this.data = data;
    this.next = null;
  }
}
public class Value {
  public static void main(String[] args) {
    
    Node head = new Node(186);
    head.next = new Node(49); 
    head.next.next = new Node(827);

    int value = 49;

    Node temp = head;
    Node prev = null;
    while (temp != null && temp.data != value) {
      prev = temp;
      temp = temp.next;
    }
    if (temp!=null){
      prev.next = temp.next;
    }
    Node current = head;
    while (current != null) {
      System.out.println(current.data);
      current = current.next;
    }
    System.out.println("\nMy name is Zijaj Aleem");
    System.out.println("Seat Number: EB25210006110");
  }
}
