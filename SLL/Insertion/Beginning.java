class Node {
    int data;
    Node next;

    Node(int data) {
        this.data = data;
        this.next = null;
    }
}
      public class Beginning {
        public static void main(String[] args) {
    Node head;
    head = new Node(98);
    head.next = new Node(23);   
    head.next.next = new Node(55);

    int insertedData = 59 ;
    Node newNode = new Node(insertedData);
    newNode.next = head;
    head = newNode;

    Node current = head;
    while (current != null) {
        System.out.print(current.data + " ");
        current = current.next;
    
        
      }
      System.out.println("\nMy name is Ziaj Aleem");
        System.out.println("Seat Number: EB25210006110");
    }
      }        
