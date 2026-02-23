package LinkedList;

public class appendnodetofirst {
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
    public static void print(Node<Integer> head){
        Node<Integer> temp = head;
        while(temp != null){
            System.out.print(temp.data + " ");
            temp = temp.next;
        }
        System.out.println();
    }

    public static void appendnodetofirst(Node<Integer> head, int n){
        Node<Integer> prev = head;
        Node<Integer> temp = head;
        int count=1;
        while(temp!=null){
            if(count == n-1){
                head = temp.next;
                temp.next = null;
            }
            temp = temp.next;
            count++;
            if(temp.next == null){
                temp.next = prev;
                return;
            }
        }
    }
    public static void main(String[] args) {
        Node<Integer> head = CreateLinkedList();
        print(head);
        int n =2;
        appendnodetofirst(head, n);
        print(head);
    }
}
