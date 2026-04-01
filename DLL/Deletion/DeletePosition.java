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
public class DeletePosition {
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
    System.out.println("\nAfter deletion:");
    int position = 1;
    if(position == 0){
      head = head.next;
      if(head != null){
        head.prev = null;
      }
      }else{
        Node temp = head;
        for (int i = 0; temp != null && i < position; i++) {
          temp = temp.next;
        }
        if (temp != null) {
          if(temp.next != null){
            temp.next.prev = temp.prev;
          }
          if(temp.prev != null){
            temp.prev.next = temp.next;
        }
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
