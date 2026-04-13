// doubly linkedlist points through both sides of its nodes
// 1 <-> 2 <-> 3 <-> 4 <-> 5 <-> null 

public class DoublyLL {
    
    public class Node{
        int data;
        Node next;
        Node prev;

        Node(int data){
            this.data = data;
            this.next = null;
            this.prev = null;
        }
    }
    public static Node head;
    public static Node tail;
    public static int size;

    // add first
    public  void addFirst(int data){

        Node newNode = new Node(data);
        size++;

        if(head == null){
            head = tail = newNode;
            return;
        }

        

        head.prev = newNode;
        newNode.next = head;
        head = newNode;
        
    }

    public void addlast(int data){
        Node newNode = new Node(data);
        size++;

        if(head == null){
            head = tail = newNode;
            return;
        }
        if(size == 1){
            head.next = newNode;
            newNode.prev = head;
            tail = newNode;
            return;
        }

        tail.next = newNode;
        newNode.prev = tail;
        tail = newNode;
    }

    public void print(){
        Node temp = head;
        if(head == null){
            head = tail = null;
            System.out.println("the doubly linkedlist is empty");
        }
        while(temp != null){
            int val = temp.data;
            System.out.print(val +" <-> ");
            temp = temp.next;
        }
        System.out.println("null");
    }

    public int removeFirst(){
        if(head == null){
            System.out.println("the linkedlist is empty");
            return Integer.MIN_VALUE;
        }
        if(size ==1){
            int val = head.data;
            head = tail = null;
            size--;
            return val;
        }
        int data = head.data;
        head = head.next;  //even though we cut off head still prev is points
        head.prev = null;  // to back we make present head prev as null
        size--;
        
        return data;
    }

    public int removeLast(){

        if(tail == null){
            System.out.println("the list is empty");
            return Integer.MIN_VALUE;
        }
        if(size == 1){
            int val = tail.data;
            head = tail = null;
            size--;
            return val;
        }
        int val = tail.data;
        tail = tail.prev;
        tail.next = null;
        size--;
        return val;
    }
    // to reverse the doubly linked list we use 3 variable and 
    // 4 statements approach but with one extra line

    public void reverse(){

        Node curr = head;
        Node prev = null;
        Node next;

        while(curr != null){
            next = curr.next;
            curr.next = prev;
            curr.prev = next;

            prev = curr;
            curr = next;
        }

        head = prev;       // definitely wants to remenber
    }

    public static void main(String args[]){
        DoublyLL dll = new DoublyLL();

        dll.addFirst(3);
        dll.addFirst(2);
        dll.addFirst(1);    
        dll.print();

        dll.addlast(4);
        dll.print();

        dll.removeFirst();
        dll.print();

        dll.removeLast();
        dll.print();  

        dll.reverse();
        dll.print(); 

    }
}
// circular linked list are different from cycled linked list because
// in circular linked list tail.next is always connected to head
// but in cycled linked list it connects to other nodes except first Node

// see study material of circular linked list
