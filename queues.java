// queue contains front and rear
// time complexity 1.add(enqueue) = O(1) 
// 2.remove(dequeue) = O(1) 
// 3.peek(front) = O(1)

// dequeue and deque(double ended queue) are different 
// implementation using array,linked list,stack

// using array add = O(1),remove = O(n),peek = O(1)
// public class queues {
    
//     static class Queue{
//         static int arr[];
//         static int size;
//         static int rear;

//         Queue(int n){
//             arr = new int[n];
//             size = n;
//             rear = -1;
//         }

//         public static boolean isEmpty(){
//             return rear == -1;
//         }
//         // add 
//         public static void add(int n){
//             if(rear == size-1){
//                 System.out.println("the queue is full");
//                 return;
//             }
//             rear = rear+1;
//             arr[rear] = n;
//         }

//         //remove and return
//         public static int remove(){

//             if(isEmpty()){
//                 System.out.println("the queue is empty");
//                 return -1;
//             }

//             int front = arr[0];
//             for(int i=0;i<size-1;i++){
//                 arr[i] = arr[i+1];
//             }
//             rear = rear-1;
//             return front;
//         }

//         // peek
//         public static int peek(){
//             if(isEmpty()){
//                 System.out.println("the queue is empty");
//                 return -1;
//             }
//             return arr[0];
//         }


//     }
//     public static void main(String args[]){
//         Queue q = new Queue(5);   // make queue as static

//         q.add(1);
//         q.add(2);
//         q.add(3);


//         while(!q.isEmpty()){
//             System.out.println(q.peek());
//             q.remove();
//         }

//     }
// }

// to make time complexity from O(n) to O(1) we use circular array
// rear = (rear+1)%size and front = (front+1)%size 
// watch video


// public class queues {
    
//     static class Queue{
//         static int arr[];
//         static int size;
//         static int rear;
//         static int front;

//         Queue(int n){
//             arr = new int[n];
//             size = n;
//             rear = -1;
//             front =-1;
//         }

//         public static boolean isEmpty(){
//             return rear == -1;
//         }
//         public static boolean isFull(){
//             return (rear+1)%size == front;
//         }
//         // add 
//         public static void add(int n){
            
//             if(isFull()){
//                 System.out.println("the queue is full");
//                 return;
//             }
//             // first element
//             if(front == -1){
//                 front =0;
//             }
//             rear = (rear+1)%size;
//             arr[rear] = n;
//         }

//         //remove and return
//         public static int remove(){

//             if(isEmpty()){
//                 System.out.println("the queue is empty");
//                 return -1;
//             }
//             int result = arr[front];
            
//             // last element deletion
//             if(rear == front){
//                 rear = front = -1;
//             }else{
//                 front = (front+1)%size;
//             }
//             return result;
//         }

//         // peek
//         public static int peek(){
//             if(isEmpty()){
//                 System.out.println("the queue is empty");
//                 return -1;
//             }
//             return arr[front];        // not arr[0]
//         }


//     }
//     public static void main(String args[]){
//         Queue q = new Queue(3);   // make queue as static

//         q.add(1);
//         q.add(2);
//         q.add(3);
//         System.out.println( q.remove());
//         q.add(4);

        


//         while(!q.isEmpty()){
//             System.out.println(q.peek());
//             q.remove();
//         }

//     }
// }


// implementation using linked list 


// public class queues {

//     static class Node{
//         int data;
//         Node next;

//         Node(int data){
//             this.data = data;
//             this.next = null;
//         }
//     }
    
//     static class Queue{
        
//         static Node head = null;
//         static Node tail = null;

//         public static boolean isEmpty(){
//             return head == null && tail == null;
//         }
        
//         // add 
//         public static void add(int n){
//             Node newNode = new Node(n);
//             if(head == null){
//                 head = tail = newNode;
//                 return;
//             }
//             tail.next = newNode;
//             tail = newNode;
//         }

//         //remove and return
//         public static int remove(){

//             if(isEmpty()){
//                 System.out.println("the queue is empty");
//                 return -1;
//             }
            
//             if(head == tail){
//                 int val = head.data;
//                 head = tail = null;
//                 return val;
//             }
//             int val = head.data;
//             head = head.next;
//             return val;
//         }

//         // peek
//         public static int peek(){
//             if(isEmpty()){
//                 System.out.println("the queue is empty");
//                 return -1;
//             }
//             return head.data;        // not arr[0]
//         }


//     }
//     public static void main(String args[]){
//         Queue q = new Queue();   // make queue as static

//         q.add(1);
//         q.add(2);
//         q.add(3);
//         q.remove();
//         q.add(4);

        


//         while(!q.isEmpty()){
//             System.out.println(q.peek());
//             q.remove();
//         }

//     }
// }


// using java collection frameworks
// import java.util.*;
// public class queues{

//     public static void main(String args[]){
//         // here queue is an interface not a class 
//         // so we create class of either linkedlist or arraydeque
//         // for creating queue data structure

//         //Queue<Integer> q = new LinkedList<>();
//         Queue<Integer> q = new ArrayDeque<>();


//         q.add(1);
//         q.add(2);
//         q.add(3);
//         q.remove();
//         q.add(4);

//         while(!q.isEmpty()){
//             System.out.println(q.peek());
//             q.remove();
//         }
        
//     }
// }

// home work = analyse difference between linkedlist and arraydeque


// using two stacks - even though it is not an optimised approach

// import java.util.*;
// public class queues{
//     static class Queue{

//         static Stack<Integer> s1 = new Stack<>();
//         static Stack<Integer> s2 = new Stack<>();

//         public static boolean isEmpty(){
//             return s1.isEmpty();
//         }

//         //add - for  this three steps to be performed 
//         // 1.remove all elements in s1 and push it into s2  
//         // 2.then add the extra element to s1  
//         // 3.and remove all elements in s2 and add back it to the s1 

//         public static void add(int data){
//             // time complexity = O(n+n) = O(2n)  = O(n)
//             while(!s1.isEmpty()){
//                 s2.push(s1.pop());
//             }

//             s1.push(data);

//             while(!s2.isEmpty()){
//                 s1.push(s2.pop());
//             }
//         }

//         public static int remove(){
//             if(isEmpty()){
//                 System.out.println("the queue is empty");
//                 return -1;
//             }
//             return s1.pop();
//         }

//         public static int peek(){
//             if(isEmpty()){
//                 System.out.println("the queue is empty");
//                 return -1;
//             }

//             return s1.peek();
//         }
        
//     }

//     public static void main(String args[]){
//         Queue q = new Queue();

//         q.add(1);
//         q.add(2);
//         q.add(3);
//         q.remove();
//         q.add(4);

//         while(!q.isEmpty()){
//             System.out.println(q.peek());
//             q.remove();
//         }
//     }
// }

// home work = with pop and peek as O(n) time complexity

// stack using two queues  for better understanding watch video




// import java.util.*;
// public class queues{
//     static class stack{

//         static Queue<Integer> q1 = new LinkedList<>();
//         static Queue<Integer> q2 = new LinkedList<>();

//         public static boolean isEmpty(){
//             return q1.isEmpty() && q2.isEmpty();
//         }
//         // add - we can add on any queue
//         public static void push(int data){

//             if(!q1.isEmpty()){
//                 q1.add(data);
//             }else{
//                 q2.add(data);
//             }
//         }

//         // remove and return 

//         public static int pop(){

//             if(isEmpty()){
//                 System.out.println("the stack is empty");
//                 return -1;
//             }
//             int top = -1;
//             if(!q1.isEmpty()){          //case 1
//                 while(!q1.isEmpty()){
//                     top = q1.remove();
//                     if(q1.isEmpty()){
//                         break;
//                     }
//                     q2.add(top);

//                 }
//             }else{

//                 while(!q2.isEmpty()){
//                     top = q2.remove();
//                     if(q2.isEmpty()){
//                         break;
//                     }
//                     q1.add(top);
//                 }
//             }

//             return top;
//         }

//         public static int peek(){
//             if(isEmpty()){
//                 System.out.println("the stack is empty");
//                 return -1;
//             }
//             int top = -1;
//             if(!q1.isEmpty()){          //case 1
//                 while(!q1.isEmpty()){
//                     top = q1.remove();
                    
//                     q2.add(top);

//                 }
//             }else{

//                 while(!q2.isEmpty()){
//                     top = q2.remove();
                    
//                     q1.add(top);
//                 }
//             }

//             return top;
//         }



//     }

//     public static void main(String args[]){

//         stack s = new stack();

//         s.push(1);
//         s.push(2);
//         s.push(3);

//         while(!s.isEmpty()){
//             System.out.println(s.peek());
//             s.pop();
//         }
//     }
// }





// first non repeating character using stream of characters
// time complexity = O(n)
// import java.util.*;
// public class queues{
//     public static void printNonRepeating(String str){

//         int freq[] = new int[26];
//         Queue<Character> q = new LinkedList();

//         for(int i=0;i<str.length();i++){
//             char ch = str.charAt(i);

//             q.add(ch);
//             freq[ch-'a']++;

//             while(!q.isEmpty() && freq[q.peek()-'a']>1){
//                 q.remove();
//             }

//             if(q.isEmpty()){
//                 System.out.print(-1+" ");
//             }else{
//                 System.out.print(q.peek()+" ");
//             }
//         }
//         System.out.println();
//     }

//     public static void main(String args[]){
//         String str = "xyyxzaz";
//         printNonRepeating(str);
//     }
// }


// interLeaves 2 Halfs of a queue (even length)
// import java.util.*;
// public class queues{
    
//     public static void interLeaves(Queue<Integer> q){
//         // for storing first half of queue
//         Queue<Integer> firstHalf = new LinkedList<>();
//         int size = q.size();
//         for(int i=0;i<size/2;i++){
//             firstHalf.add(q.remove());
//         }

//         //adding elements from last of original queue

//         while(!firstHalf.isEmpty()){
//             q.add(firstHalf.remove());
//             q.add(q.remove());
//         }
//     }

//     public static void main(String args[]){
//         Queue<Integer> q = new LinkedList<>();

//         q.add(1);
//         q.add(2);
//         q.add(3);
//         q.add(4);
//         q.add(5);
//         q.add(6);
//         q.add(7);
//         q.add(8);
//         q.add(9);
//         q.add(10);

//         //print 
//         interLeaves(q);
//         while(!q.isEmpty()){
//             System.out.print(q.remove()+" ");
//         }
//     }
// }



// import java.util.*;
// public class queues{
    
    
//     public static void reverseQueue(Queue<Integer> q){
//         Stack<Integer> s = new Stack<>();

//         while(!q.isEmpty()){
//             s.push(q.remove());  // time complexity = O(n)
//         }

//         while(!s.isEmpty()){
//             q.add(s.pop());
//         }

//     }

//     public static void main(String args[]){
//         Queue<Integer> q = new LinkedList<>();

//         q.add(1);
//         q.add(2);
//         q.add(3);
//         q.add(4);
//         q.add(5);
//         q.add(6);
//         q.add(7);
//         q.add(8);
//         q.add(9);
//         q.add(10);

//         reverseQueue(q);
//         // while(!q.isEmpty()){
//         //     System.out.print(q.remove()+" ");
//         // }

//         System.out.println(q);
//     }
// }









