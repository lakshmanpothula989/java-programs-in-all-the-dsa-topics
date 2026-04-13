// two types of stacks
// 1. implicit -> formed during recursion  
// 2.explicit -> user defines based on his purpose

// we can create stacks by using different data structures
// array,arraylist,linkedlist etc..
// push,pop,peek            
// at linkedlist case head = peek not the last node because
// time complexity = O(1)




// implementing stack using arraylist

// import java.util.ArrayList;

// public class stacks {
//     static class stack{

//         static ArrayList<Integer> list = new ArrayList<>();

//         // is arraylist empty
//         public static boolean isEmpty(){
//             return list.size() == 0;
//         }

//         // push
//         public static void push(int data){

//             list.add(data);
//         }
//         // pop
//         public static int pop(){
//             if(isEmpty()){
//                 return -1;
//             }
//             int top = list.get(list.size()-1);
//             list.remove(list.size()-1);
//             return top;

//         }

//         // peek
//         public static int peek(){
//             if(isEmpty()){
//                 return -1;
//             }
//             return list.get(list.size()-1);
//         }



//     }
//     public static void main(String args[]){
//         stack s = new stack();
//         s.push(1);
//         s.push(2);
//         s.push(3);

//         // print all elements
//         while(!s.isEmpty()){
//             System.out.println(s.peek());
//             s.pop();
//         }
//     }
// }






// implementation using linkedlist

// import java.util.ArrayList;

// public class stacks {
//     static class Node{
//         int data;
//         Node next;

//         Node(int data){
//             this.data = data;
//             this.next = null;
//         }
//     }
//     public static Node head;
//     static class stack{

        

//         // empty checking funtion
//         public static boolean isEmpty(){
//             return head==null;
//         }

//         // push
//         public static void push(int data){
//             Node newNode = new Node(data);
//             if(isEmpty()){
//                 head = newNode;
//                 return;
//             }

//             newNode.next = head;
//             head = newNode;
//         }

//         // pop
//         public static int pop(){
//             if(isEmpty()){
//                 return -1;
//             }
//             int top = head.data;
//             head=head.next;
//             return top;
//         }

//         //peek
//         public static int peek(){
//             if(isEmpty()){
//                 return -1;
//             }
//             return head.data;
//         }


//     }
//     public static void main(String args[]){
//         stack s = new stack();
//         s.push(1);
//         s.push(2);
//         s.push(3);

//         // print all elements
//         while(!s.isEmpty()){
//             System.out.println(s.peek());
//             s.pop();
//         }
//     }
// }


// using java collection framework we can implement
// import java.util.*;
// public class stacks{

//     public static void main(String args[]){
//         Stack<Integer> s = new Stack<>();

//         s.push(4);
//         s.push(3);
//         s.push(2);
//         s.push(1);

//         while(!s.isEmpty()){
//             System.out.println(s.peek());
//             s.pop();
//         }
//     }
// }


// question ->1 push at the bottom of the stack 
// time complexity = O(n)  space complexity = O(1)

// import java.util.*;
// public class stacks{
//     public static void pushAtBottom(Stack<Integer> s,int data){
//         if(s.isEmpty()){
//             s.push(data);
//             return;
//         }
//         int top = s.pop();
//         pushAtBottom(s, data);
//         s.push(top);
        
//     }
    
//     public static void main(String args[]){

//         Stack <Integer> s = new Stack<>();

//         s.push(1);
//         s.push(2);
//         s.push(3);

//         pushAtBottom(s,4);

//         while(!s.isEmpty()){
//             System.out.println(s.pop());
//         }
//     }
// }


// question ->2 reverse a string using the stack
// we all know that during the removing of elements in stack 
// the elements coming in reverse order

// import java.util.*;
// public class stacks{

//     public static String reverseString(Stack<Character> s,String str){

//         int idx = 0;
//         while(idx < str.length()){
//             s.push(str.charAt(idx));
//             idx++;

//         }

//         StringBuilder sb = new StringBuilder("");
//         while(!s.isEmpty()){
//             char ch = s.pop();
//             sb.append(ch);
//         }

//         return sb.toString();
//     }

//     public static void main(String args[]){
//         Stack<Character> s= new Stack<>();

//         System.out.println(reverseString(s, "helloworld"));
        

//     }
// }


// reverse the stack without using extra stack or space
// time complexity = O(n) , space complexity = O(1)
// it can be possible through by recursion and while returning
// push the element at bottom instead of top 



// import java.util.*;
// public class stacks{

    
//     public static void pushAtBottom(Stack<Integer> s,int data){
//         if(s.isEmpty()){
//             s.push(data);
//             return;
//         }
//         int val = s.pop();
//         pushAtBottom(s, data);
//         s.push(val);

//     }
//     public static void reverseStack(Stack<Integer> s){

//         if(s.isEmpty()){
//             return;
//         }
//         int val = s.pop();
//         reverseStack(s);
//         pushAtBottom(s, val);

//     }
//     public static void main(String args[]){
//         Stack<Integer> s= new Stack<>();
//         s.push(1);
//         s.push(2);
//         s.push(3);

//         reverseStack(s);
//         while(!s.isEmpty()){
//             int val = s.pop();
//             System.out.println(val);
//         }
       
        

//     }
// }


// stockspan compulsory watch the video for better understanding


// import java.util.*;

// public class stacks{
//     public static void stockSpan(int[] stocks,int[] span){

//         Stack<Integer> s = new Stack<>();
//         span[0] = 1;
//         s.push(0);

//         for(int i=1;i<stocks.length;i++){
//             int currPrice = stocks[i];
//             while(!s.isEmpty() && currPrice>stocks[s.peek()]){
//                 s.pop();
//             }

//             if(s.isEmpty()){
//                 span[i] = i+1;
//             }else{
//                 int prevHigh = s.peek();
//                 span[i] = i - prevHigh;
//             }
//             s.push(i);
//         }
//     }

//     public static void main(String args[]){
//         int[] stocks = {100,80,60,70,60,85,100};
//         int[] span = new int[stocks.length];

//         stockSpan(stocks, span);
//         for(int i=0;i<span.length;i++){
//             System.out.println(span[i]);
//         }


//     }
// }


// very very important question 
// time compleity  = O(n) because O(n+2n) = O(3n) = O(n)
// import java.util.*;
// public class stacks{
//     public static void main(String args[]){

//         int arr[] = {3,2,5,9,6};
//         Stack<Integer> s = new Stack<>();
//         int nxtgreater[] = new int[arr.length];

//         for(int i=arr.length-1;i>=0;i--){

//             // step - 1
//             while(!s.isEmpty()  && arr[s.peek()]<=arr[i]){
//                 s.pop();
//             }

//             // step -2
//             if(s.isEmpty()){
//                 nxtgreater[i] = -1;
//             }else{
//                 nxtgreater[i] = arr[s.peek()];
//             }

//             // step -3
//             s.push(i);

//         }

//         for(int i=0;i<arr.length;i++){
//             System.out.print(nxtgreater[i] + " ");
//         }
//     }
// }

// next greater right - above answer
// next greater left - reverse the outer loop
// next smaller right - reverse the condion of 1st step
// next smaller left - do both the changes


// isvalid question 

// import java.util.*;

// public class stacks{

//     public static boolean isValid(String str){
//         Stack<Character> s = new Stack<>();
//         for(int i=0;i<str.length();i++){
//             char ch = str.charAt(i);
//             //add openings in stack
//             if(ch == '{' || ch == '(' || ch == '['){
//                 s.push(ch);
//             }else{
//                 //closing is present
//                 if(s.isEmpty()){
//                     return false;   // all are closed "))))))"
//                 }

//                 if((s.peek() == '(' && ch == ')') 
//                     ||(s.peek() == '{' && ch == '}')
//                     ||(s.peek() == '[' && ch == ']')){

//                         s.pop();
//                 }else{
//                     return false;
//                 }
//             }

            
            
//         }
//         if(s.isEmpty()){
//             return true;
//         }else{
//             return false;
//         }
//     }
    

//     public static void main(String args[]){
//         String str = "{([])})";
//         System.out.println(isValid(str));


//     }
// }


// is duplicate and given the valid string


// import java.util.*;

// public class stacks{

//     public static boolean isDuplicate(String str){

//         Stack<Character> s = new Stack<>();

//         for(int i=0;i<str.length();i++){

//             char ch = str.charAt(i);
            
//             // closing condition instead of checking operands ,operations etc
//             if(ch == ')'){
//                 int count = 0;
//                 while(s.peek() != '('){
//                     count++;
//                     s.pop();
//                 }
//                 if(count <1){
//                     return true; // checks the duplicates
//                 }else{
//                     s.pop();     // opening pair

//                 }

//             }else{
//                 // pushing
//                 s.push(ch);
//             }
//         }
//         return false;
//     }
    

//     public static void main(String args[]){
//         String str = "((a+b)+c)";
//         String str2 = "((a+b))";
//         System.out.println( isDuplicate(str2));
        


//     }
// }

// histogram is nothing but bar graph
// must watch the video for understanding


// import java.util.*;
// public class stacks{
//     public static void maxArea(int arr[]){

//         int nsl[] = new int[arr.length];
//         int nsr[] = new int[arr.length]; 
//         int maxArea=0;
//         // next smaller left

//         Stack<Integer> s = new Stack<>();

//         for(int i=0;i<arr.length;i++){

//             while(!s.isEmpty() && arr[s.peek()] >= arr[i]){
//                 s.pop();
//             }

//             if(s.isEmpty()){
//                 nsl[i] = -1;
//             }else{
//                 nsl[i] = s.peek();
//             }
//             s.push(i);
//         }

//         // next smaller right
//         s = new Stack<>();

//         for(int i=arr.length-1;i>0;i--){

//             while(!s.isEmpty() && arr[s.peek()] >= arr[i]){
//                 s.pop();
//             }

//             if(s.isEmpty()){
//                 nsr[i] = arr.length;
//             }else{
//                 nsr[i] = s.peek();
//             }
//             s.push(i);
//         }

//         // maximum Area = wid = j-i-1 = nsr[i] - nsl[i]-1

//         for(int i=0;i<arr.length;i++){
//             int height = arr[i];
//             int width = nsr[i]-nsl[i]-1;
//             int currarea = height * width;
//             maxArea = Math.max(maxArea, currarea);
//         }

//         System.out.println("the max area is : "+maxArea);
        

//     }

//     public static void main(String args[]){
//         int arr[] = {2,1,5,6,2,4};
//         maxArea(arr);

//     }
// }











