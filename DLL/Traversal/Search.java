public class Search {
  static class Node {
    int data;
    Node next;
    Node prev;

    Node(int data) {
      this.data = data;
      next = null;
      prev = null;
    }
  }
  public static void main(String[] args) {
    
    System.out.println("Finding 45 in the linked list:");
    Node head = new Node (34);
    Node second = new Node (45);
    Node third = new Node (56);

    head.next = second;
    second.prev = head;
    second.next = third;
    third.prev = second;

    int search = 45;
    Node current = head;
    boolean found = false;

    while (current != null) {
      if (current.data == search) {
        found = true;
        break;
      }
      current = current.next;
    }
    if (found) {
      System.out.println("Element found in the linked list.");
    } else {
      System.out.println("Element not found in the linked list.");
    }
      System.out.println("\nMy name is Zijaj Aleem");
      System.out.println("Seat Number:EB25210006110");
  }
}
