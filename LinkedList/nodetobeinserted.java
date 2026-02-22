package LinkedList;

import java.util.Scanner;

public class nodetobeinserted {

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
    public static Node<Integer> insert(Node<Integer> head,int data,int pos){
        Node<Integer> newnode = new Node<>(data);
        if(pos == 0){
            newnode.next = head;
            return newnode;
        }
        int count = 0;
        Node<Integer> temp = head;
        while(temp != null && count < pos-1){
            temp = temp.next;
            count++;
        }
        if(temp != null){
            newnode.next = temp.next;
            temp.next = newnode;
        }
        return head;
    }
    public static void main(String[] args) {
        Node<Integer> head = takeinput();
        Node<Integer> insert = insert(head,15,1);
        print(insert);
    }
}
