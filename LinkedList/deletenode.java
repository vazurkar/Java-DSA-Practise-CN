package LinkedList;

import java.util.Scanner;

public class deletenode {
     public static Node<Integer> takeinput(){
        Scanner sc = new Scanner(System.in);
        int data = sc.nextInt();
        Node<Integer> head = null,tail = null;
        while(data != -1){
            Node<Integer> currentnode = new Node<>(data);
            if( head == null){
                head = currentnode;
                tail = currentnode;
            }
            else{
                tail.next = currentnode;
                tail = currentnode;
            }
            data = sc.nextInt();
        }
        return head;        
    }
        public static void print(Node<Integer> head){
            Node<Integer> temp = head;
            while(temp != null){
                System.out.print(temp.data+" ");
                temp = temp.next;
            }
            System.out.println();
        }

        public static Node<Integer> delete(Node<Integer> head, int pos){
            if(pos == 0){
                return head.next;
            }
            int count = 0;
            Node<Integer> temp = head;
            while(temp != null && count < pos-1){
                temp = temp.next;
                count++;
            }
            if(temp != null && temp.next != null){
                temp.next = temp.next.next;
            }
            return head;
        }

        public static void main(String[] args) {
            Node<Integer> head = takeinput();
            print(head);
            head = delete(head, 2);
            print(head);
        }
}
