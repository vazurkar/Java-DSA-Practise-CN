package LinkedList;

public class incrementnode {
     public static Node<Integer> CreateLinkedList(){
        Node<Integer> n1 = new Node <>(10);   //adding data to the node
        Node<Integer> n2 = new Node <>(20);
        Node<Integer> n3 = new Node <>(30);
        Node<Integer> n4 = new Node <>(40);
        n1.next = n2;               //linking the nodes
        n2.next = n3;
        n3.next = n4;
        return n1;
    }
    public static void increment(Node<Integer> head){
        Node<Integer> temp = head;
        while(temp != null){
            temp.data = temp.data + 1;   //incrementing the data of each node by 1
            temp = temp.next;
        }
    }
    public static void print(Node<Integer> head){
        // System.out.println(head.data);   //10
        // System.out.println(head.next);   //address of n2
        // System.out.println(head.next.data);   //20
        Node<Integer> temp = head;
        while(temp != null){
            System.out.print(temp.data + " ");
            temp = temp.next;
        }
        System.out.println();
    }
    public static void main(String[] args) {
        Node<Integer> head = CreateLinkedList();
        print(head);
        increment(head);
        print(head);
    //     Node<Integer> n1 = new Node<>(10);
    //    // System.out.println(n1.data);
    //     System.out.println(n1.next);
       
    }
}
