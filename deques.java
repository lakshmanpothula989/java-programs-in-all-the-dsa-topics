//deque is simiar to normal queue but in queue removal 
// only occurs from from and adding ocuur from last (fifo) 
// but in this we can add or remove or get(peek) the elements 
// from any side either first or last positions

// import java.util.*;

// public class deques {
    
//     public static void main(String args[]){
//         // creating the interface

//         Deque<Integer> deque = new LinkedList<>();
//         // add first
//         deque.addFirst(1);
//         deque.addFirst(2);
//         System.out.println(deque);
//         // add last
//         deque.addLast(3);
//         deque.addLast(4);
//         System.out.println(deque);
//         // remove first
//         deque.removeFirst();
//         System.out.println(deque);
//         // remove last
//         deque.removeLast();
//         System.out.println(deque);


//         System.out.println("the first element is : "+deque.getFirst());
//         System.out.println("the last element is: "+deque.getLast());
//     }
// }








// implementation of stacks and queue using deque
// for stacks push = O(1), pop = O(1) , peek = O(1)
// so we use addlast,removelast,getlast funtions


// import java.util.*;

// public class deques {
//     static class stack{

//         static Deque<Integer> deque = new LinkedList<>();

//         public static boolean isEmpty(){  // no need to write this
//             return deque.isEmpty();
//         }
//         // push
//         public static void push(int data){
            
//             deque.addLast(data);
//         }
//         // pop
//         public static int pop(){
//             if(isEmpty()){
//                 return -1;
//             }
//             return deque.removeLast();
//         }
//         // peek
//         public static int peek(){
//             if(isEmpty()){
//                 return -1;
//             }
//             return deque.getLast();

//         }

//     }
    
//     public static void main(String args[]){
//         stack s = new stack();
//         s.push(1);
//         s.push(2);
//         s.push(3);

//         System.out.println(s.peek());
//         System.out.println(s.pop());
        

//         while(!s.isEmpty()){
//             System.out.print(s.peek()+" ");
//             s.pop();
//         }
//     }
// }



// implementation of Queue using Deque
// add = O(1) , remove = O(1) , peek = O(1)


// import java.util.*;

// public class deques {
//     static class queue{
//         static Deque<Integer> deque = new LinkedList<>();

//         public static boolean isEmpty(){  // no need to write this
//             return deque.isEmpty();
//         }
//         // add
//         public static void add(int data){
//             deque.addLast(data);
//         }
//         // remove
//         public static int remove(){
//             if (isEmpty()) {
//                 return -1;
//             }

//             return deque.removeFirst();
//         }
//         // peek
//         public static int peek(){
//             if (isEmpty()) {
//                 return -1;
//             }

//             return deque.getFirst();
//         }


//     }
    
//     public static void main(String args[]){
//         queue q = new queue();
//         q.add(1);
//         q.add(2);
//         q.add(3);

//         System.out.println(q.remove());
//         System.out.println(q.peek());

//         while(!q.isEmpty()){
//             System.out.print(q.remove()+ " ");
//         }
//     }
// }


