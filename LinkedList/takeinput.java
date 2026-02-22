package LinkedList;

import java.util.Scanner;

public class takeinput {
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
            System.out.println(temp.data);
            temp = temp.next;
        }
    }
    public static void main(String[] args) {
        Node <Integer> head= takeinput();
        print(head);
    }
}
