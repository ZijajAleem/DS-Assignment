class Node {
  int data;
  Node node;
  Node prev;

  Node (int data) {
    this.data = data;
    this.node = null;
    this.prev = null;
  }
}
public class Structure {
  public static void main(String[] args) {
    Node head = new Node(1);
    Node second = new Node(2);
    Node third = new Node(3);
  
    head.node = second;
    second.prev = head;
    second.node = third;
    third.prev = second;

    Node current = head;
    System.out.println("Forward Traversal:");
    while (current != null) {
      System.out.print(current.data + " ");
      current = current.node;
    }
    System.out.println("NULL");
    System.out.println("\nBackward Traversal:");
    current = third;
    while (current != null) {
      System.out.print(current.data + " ");
      current = current.prev;
    }
    System.out.println("NULL");
    System.out.println("\nMy name is Ziaj Aleem");
    System.out.println("Seat Number: EB25210006110");
  }

}
