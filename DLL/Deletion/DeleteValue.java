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
public class DeleteValue {
  public static void main(String[] args) {
    Node head = new Node(43);
    Node second = new Node(54);
    Node third = new Node(65);

    head.next = second;
    second.prev = head;
    second.next = third;
    third.prev = second;
    System.out.println("Before deletion:");
    Node current = head;
    while (current != null) {
      System.out.print(current.data + " ");
      current = current.next;
    }
    System.out.println("\nAfter deleting value 54:");
    int valueToDelete = 54;
    Node temp = head;
    while (temp != null && temp.data != valueToDelete) {
      temp = temp.next;
    }
    if (temp != null) {
      if(temp.next != null){
        temp.next.prev = temp.prev;
      }
      if(temp.prev != null){
        temp.prev.next = temp.next;
      } else {
        head = temp.next; // If the node to delete is the head
      }if(temp.next !=  null){
        temp.next.prev = temp.prev;
      }
    }
    current = head;
    while (current != null) {
      System.out.print(current.data + " ");
      current = current.next;
    }
    System.out.println("\nMy name is Zijaj Aleem");
    System.out.println("Seat Number: EB25210006110");
  }
}
