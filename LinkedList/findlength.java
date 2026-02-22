package LinkedList;

public class findlength {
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
    // public static void print(Node<Integer> head){
    //     // System.out.println(head.data);   //10
    //     // System.out.println(head.next);   //address of n2
    //     // System.out.println(head.next.data);   //20
    //     Node<Integer> temp = head;
    //     while(temp != null){
    //         System.out.println(temp.data);
    //         temp = temp.next;
    //     }
    // }

    public static int length(Node<Integer> head){
        int count = 0;
        Node<Integer> temp = head;
        while(temp != null && temp.data != -1){
            count++;
            temp = temp.next;
        }
        return count;
    }
    public static void main(String[] args) {
        Node<Integer> head = CreateLinkedList();
        System.out.println(length(head));
      
    //     Node<Integer> n1 = new Node<>(10);
    //    // System.out.println(n1.data);
    //     System.out.println(n1.next);
       
    }
}
