package LinkedList;

public class findnode {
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
    public static void findnode(Node<Integer> head, int n){
        Node<Integer> temp = head;
        int count = 0;
        while(temp != null){
            if(temp.data == n){
                System.out.println(count);
                return;
            }
            count++;
            temp = temp.next;
        }
        System.out.println(-1);
    }

    public static void main(String[] args) {
        Node<Integer> head = CreateLinkedList();
       int n=80;
       findnode(head,n);
    }
}
