class Node{
  int data;
  Node next;
  Node prev;
  Node(int data){
    this.data = data;
    this.next = null;
    this.prev = null;
  }
}

public class DeleteEnding {
  public static void main(String[] args) {
    
    Node head = new Node(10);
    Node second = new Node(20);
    Node third = new Node(30);
    head.next = second;
    second.prev = head;
    second.next = third;
    third.prev = second;
    System.out.println("Before deletion:");

    Node current = head;
    while(current != null){
      System.out.print(current.data + " ");
      current = current.next;
    }
    System.out.println("\nAfter deletion:");
    if (head == null){
      return;
    }
    if(head.next == null){
      head = null;
      return;
    }else{
      Node temp = head;
      while(temp.next != null){
        temp = temp.next;
      }
      temp.prev.next = null;
    }
    current = head;
    while(current != null){
      System.out.print(current.data + " ");
      current = current.next;
    }
    System.out.println("\nMy name is Zijaj Aleem");
    System.out.println("Seat Number: EB25210006110");
  }
}
