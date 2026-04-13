// public class linkedlist{    
//     static class Node{
//         int data;
//         Node next;

//         Node(int data){
//             this.data = data;
//             this.next = null;

//         }
//     }

//         public static Node head;
//         public static Node tail;
    

//     public static void main(String args[]){

//         // since main funtion is static we have to write methods which
//         // is of static only
//         // but in case of objects created from class we don't need to
//         // write the specify static or non static 
//         linkedlist ll = new linkedlist();
//         ll.head = new Node(1);
//         ll.tail = new Node(2);

//         ll.head.next = new Node(3);


//     }

// }




// public class linkedlist{    
//     static class Node{
//         int data;
//         Node next;

//         Node(int data){
//             this.data = data;
//             this.next = null;

//         }
//     }

//     public static Node head;
//     public static Node tail;
//     public static int size;

//     public void addfirst(int data){

//         //step1 = create newNode
//         Node newNode = new Node(data);
        
//         size++;

//         // if initially it is null
//         if(head == null){
//             head = tail = newNode;
//             return;
//         }

//         //step2 = points to head
//         newNode.next = head;

//         //step3 = update head as newNode
//         head = newNode;

//     }

//     public void addlast(int data){

//         Node newNode = new Node(data);
//         size++;
//         if(head == null){
//             head = tail = newNode;
//             return;
//         }

//         tail.next = newNode;

//         tail = newNode;
//     }

//     public void print(){
//         if(head == null){
//             System.out.println("linked list is empty");
//             return;
//         }
//         // time complexity = O(n)
//         Node temp = head;
//         while(temp != null){

//             System.out.print(temp.data+" -> ");

//             temp = temp.next;
//         }
//         System.out.println("Null");



//     }

//     public void add(int index,int data){

//         Node newNode = new Node(data);
//         // size++;    because in below base case we again create a new 
//         // node add size becomes exatra with one
//         if(index ==0){
//             addfirst(data);
//             return;
//         }

//         // so we write here
//         size++;

//         Node temp = head;
//         int i = 0;
//         while(i<index-1){
//             temp = temp.next;
//             i++;
//         }

//         newNode.next = temp.next;
//         temp.next = newNode;
//     }

//     public int removefirst(){

//         if(size == 0){
//             System.out.println("ll is empty");
//             return Integer.MAX_VALUE;
//         } else if(size ==1){
//             int val = head.data;
//             head = tail = null;
//             size = 0;
//             return val;
//         }
//         int val = head.data;

//         head = head.next;
//         size--;
//         return val;
//     }

//     public int removelast(){
//         if(size == 0){
//             System.out.println("linked list is empty");
//             return Integer.MAX_VALUE;
//         }else if(size == 1){
//             int val = head.data;
//             head = tail = null;
//             size =0;
//             return val;
//         }
//         Node temp = head;
        
//         for(int i=0;i<size-2;i++){
//             // since pointer is updated extra time
//             temp = temp.next;

//         }
//         int val = temp.next.data;
//         temp.next=null;
//         size--;
//         tail = temp; 
        
//         return val;
//     }

//     public static int itrSearch(int target){

//         Node temp = head;
//         int i=0;              // time complexity = O(n)

//         while(temp != null){

//             if(temp.data == target){
//                 return i;
//             }
//             temp = temp.next;
//             i++;

//         }
//         return -1;

        
//     }
//     public int helper(Node head,int target){

//         if(head == null){
//             return -1;
//         }

//         if(head.data == target){
//             return 0;
//         }
//         int idx = helper(head.next,target);

//         if(idx == -1){
//             return -1;
//         }
//         return idx+1;
//     } 
//     public int recSearch(int target){//,int i,Node head){

//         // if(head == null){
//         //     return -1;
//         // }
//         // if(head.data == target){
//         //     return i;
//         // }
//         // recSearch(target,i+1,head.next);

//         // return i;

//         return helper(head,target);
//     }

//     public void reverse(){

//         Node prev = null;
//         Node curr = tail = head;
//         Node next;

//         while(curr != null){

//             next = curr.next;
//             curr.next = prev;
//             prev = curr;
//             curr = next;
//         }
//         head = prev;
//     }

//     public void nthNodefromend(int n){

//         // calculation of size
//         Node temp = head;
//         int sz = 0 ;
//         while(temp != null){
//             temp = temp.next;
//             sz++;
//         }

//         //for removal first element
//         if(sz == n){
//             head = head.next;
//             return;
//         }

//         Node prev = head;
//         for(int i=1;i<sz-n;i++){
//             prev = prev.next;
//         }

//         prev.next = prev.next.next;
//         return;

//     }
    

//     public static void main(String args[]){

//         linkedlist ll = new linkedlist();
//         ll.addfirst(2);
//         ll.addfirst(1);

//         ll.addlast(4);
//         ll.addlast(5);

//         ll.print();

//         ll.add(2,3);
//         ll.print();

//         System.out.println(ll.size);

//         System.out.println("removed data : "+ll.removefirst());
//         ll.print();

//         System.out.println("removed data : "+ll.removelast());
//         ll.print();

//         System.out.println(ll.size);

//         System.out.println(ll.itrSearch(3));

//         System.out.println(ll.recSearch(2));

//         ll.reverse();
//         ll.print();

//         ll.nthNodefromend(3);
//         ll.print(); 

        
//     }

// }





// public class linkedlist{    
//     static class Node{
//         int data;
//         Node next;

//         Node(int data){
//             this.data = data;
//             this.next = null;

//         }
//     }

//     public static Node head;
//     public static Node tail;
//     public static int size;

//     public void addfirst(int data){

//         //step1 = create newNode
//         Node newNode = new Node(data);
        
//         size++;

//         // if initially it is null
//         if(head == null){
//             head = tail = newNode;
//             return;
//         }

//         //step2 = points to head
//         newNode.next = head;

//         //step3 = update head as newNode
//         head = newNode;

//     }

//     public void addlast(int data){

//         Node newNode = new Node(data);
//         size++;
//         if(head == null){
//             head = tail = newNode;
//             return;
//         }

//         tail.next = newNode;

//         tail = newNode;
//     }

//     public void print(){
//         if(head == null){
//             System.out.println("linked list is empty");
//             return;
//         }
//         // time complexity = O(n)
//         Node temp = head;
//         while(temp != null){

//             System.out.print(temp.data+" -> ");

//             temp = temp.next;
//         }
//         System.out.println("Null");



//     }

//     public void add(int index,int data){

//         Node newNode = new Node(data);
//         // size++;    because in below base case we again create a new 
//         // node add size becomes exatra with one
//         if(index ==0){
//             addfirst(data);
//             return;
//         }

//         // so we write here
//         size++;

//         Node temp = head;
//         int i = 0;
//         while(i<index-1){
//             temp = temp.next;
//             i++;
//         }

//         newNode.next = temp.next;
//         temp.next = newNode;
//     }

//     public void reverse(){

//         Node prev = null;
//         Node curr = tail = head;
//         Node next;

//         while(curr != null){

//             next = curr.next;
//             curr.next = prev;
//             prev = curr;
//             curr = next;
//         }
//         head = prev;
//     }

//     public static Node findmid(Node head){

//         Node slow = head;
//         Node fast = head;

//         while(fast!= null && fast.next != null){
//             slow = slow.next;
//             fast = fast.next.next;
//         }
//         return slow;
//     }

//     public boolean isPalindrome(){
//         // normally through string data structure but contains O(n) time 
//         // and O(n) space so we can change into O(1) space


//         // step1: find mid
//         Node midnNode = findmid(head);

//         //step2 : reverse 2nd half

//         Node prev = null;
//         Node curr = midnNode;
//         Node next;

//         while(curr != null){
//             next = curr.next;
//             curr.next = prev;
//             prev= curr;
//             curr = next;

//         }

//         Node right = prev;
//         Node left = head;

//         //step3: check if right half = left half

//         while(right != null){
//             if(left.data != right.data){
//                 return false;
//             }
//             right = right.next;
//             left = left.next;
//         }

//         return true;


//     }


//     public static void main(String args[]){

//         linkedlist ll = new linkedlist();
//         // ll.addfirst(2);
//         // ll.addfirst(1);

//         // ll.addlast(4);
//         // ll.addlast(5);

//         // ll.print();

//         // ll.add(2,3);
//         // ll.print();

//         // System.out.println(ll.size);

        

//         // ll.reverse();
//         // ll.print();

//         ll.addlast(1);
//         ll.addlast(2);
//         ll.addlast(2);
//         ll.addlast(1);
        

//         System.out.println(ll.isPalindrome());

        
//     }

// }


//detect the linkedlist contains loop or not
//floyd's  cycle finding algorithm mainly contains slow and fast pointer
// watch video

// public class linkedlist{
//     static class Node{
//         int data;
//         Node next;

//         Node(int data){
//             this.data = data;
//             this.next = null;
//         }
//     }
//     public static  Node head;
//     public static boolean isCycle(){

//         Node slow = head;
//         Node fast = head;

//         while(fast != null || fast.next != null){
//             slow = slow.next; // +1
//             fast = fast.next.next; // +2

//             if(slow == fast){
//                 return true;    // loop exists
//             }

//         }
//         return false;        // loop doesn't exists
//     }

//     public static void main(String args[]){

//         head = new Node(1);
//         head.next = new Node(2);
//         head.next.next = new Node(3);
//         head.next.next.next = head;

//         // 1->2->3->1          loop exists

//         System.out.println(isCycle());

//     }
// }



// removing the cycle 

// public class linkedlist{


//     static class Node{
//         int data;
//         Node next;

//         Node(int data){
//             this.data = data;
//             this.next = null;
//         }
//     }

//     public static boolean isCycle(){

//         Node slow = head;
//         Node fast = head;

//         while(fast != null && fast.next != null){  // use && not ||
//             slow = slow.next; // +1
//             fast = fast.next.next; // +2

//             if(slow == fast){
//                 return true;    // loop exists
//             }

//         }
//         return false;        // loop doesn't exists
//     }
//     public static  Node head;
    


//     public static void removeCycle(){

//         //detect the cycle
//         Node slow = head;
//         Node fast = head;
//         boolean cycle = false;

//         while(fast!=null && fast.next!= null){

//             slow = slow.next;     //+1
//             fast = fast.next.next;    //+2

//             if(slow == fast){
//                 cycle = true;
//                 break;
//             }

//         }
//         if(cycle == false){
//             return;
//         }

//         //check slow = fast

//         slow = head;
//         Node prev = null;

//         while(fast !=slow){

//             prev = fast;
//             fast = fast.next;
//             slow = slow.next;
//         }

//         // prev.next = null
//         prev.next = null;

//     }

//     public static void main(String args[]){

//         head = new Node(1);
//         Node temp= new Node(2);
//         head.next = temp;
//         head.next.next = new Node(3);
//         head.next.next.next = new Node(4);
//         head.next.next.next.next = temp;

//         // 1->2->3->1          loop exists

//         System.out.println(isCycle());
//         removeCycle();
//         System.out.println(isCycle());

//     }
// }



// for better understanding in mathmatical form use video


// JCF (java collection frameworks) includes all data structers 
// regarderless of building it starts from scratch





// import java.util.LinkedList;

// public class linkedlist{

//     public static void main(String args[]){

//         // create
//         LinkedList<Integer> ll = new LinkedList<>();
//         // add
//         ll.addLast(1);
//         ll.addLast(2);
//         ll.addFirst(0);

//         System.out.println(ll);

//         // remove
//         ll.removeLast();
//         ll.removeFirst();
//         System.out.println(ll);
//     }
// }



// merge sort on a  linked list  
// take the middle at end of first half for even number of nodes
// calculating the middle from the palindrome code using slow fast approach
// but here we get the middle as first element of second half to avoid this
// take initially fast = head.next not head






// public class linkedlist{    
//     static class Node{
//         int data;
//         Node next;

//         Node(int data){
//             this.data = data;
//             this.next = null;

//         }
//     }

//     public static Node head;
//     public static Node tail;
//     public static int size;

//     public void addfirst(int data){

//         //step1 = create newNode
//         Node newNode = new Node(data);
        
//         size++;

//         // if initially it is null
//         if(head == null){
//             head = tail = newNode;
//             return;
//         }

//         //step2 = points to head
//         newNode.next = head;

//         //step3 = update head as newNode
//         head = newNode;

//     }

//     public void addlast(int data){

//         Node newNode = new Node(data);
//         size++;
//         if(head == null){
//             head = tail = newNode;
//             return;
//         }

//         tail.next = newNode;

//         tail = newNode;
//     }

//     public void print(){
//         if(head == null){
//             System.out.println("linked list is empty");
//             return;
//         }
//         // time complexity = O(n)
//         Node temp = head;
//         while(temp != null){

//             System.out.print(temp.data+" -> ");

//             temp = temp.next;
//         }
//         System.out.println("Null");



//     }

    
// private Node getMid(Node head){
//         Node slow= head;
//         Node fast = head.next;
//         while(fast!=null && fast.next!= null){
//             slow = slow.next;
//             fast = fast.next.next;

//         }
//         Node midNode = slow;
//         return midNode; // mid node
//     }

//     private Node merge(Node head1,Node head2){
//         Node mergedLL = new Node(-1);
//         Node temp = mergedLL;
//         while(head1!=null && head2!=null){
//             if(head1.data<=head2.data){
//                 temp.next = head1;
//                 temp = temp.next;
//                 head1 = head1.next;
                
//             }else{
//                 temp.next = head2;
//                 temp = temp.next;
//                 head2 = head2.next;
//             }
//         }

//         while(head1 != null){
//             temp.next = head1;
//             temp = temp.next;
//             head1 = head1.next;
//         }

//         while(head2 != null){
//             temp.next = head2;
//             temp = temp.next;
//             head2 = head2.next;
//         }

//         return mergedLL.next;

//     }

//     public Node mergeSort(Node head){

//         if(head ==null || head.next == null){
//             return head;
//         }

//         // calculate the middle of given linked list
//             Node mid = getMid(head);
//         //calls the funtion for repeatedly dividing left and right ms

//         Node rightHead = mid.next;
//         mid.next = null;
//         Node newLeft = mergeSort(head);
//         Node newRight = mergeSort(rightHead);
//         // compare and merge the linkedlist
//         return merge(newLeft,newRight);
//     }


    

//     public static void main(String args[]){

//         linkedlist ll = new linkedlist();

//         ll.addfirst(1);
//         ll.addfirst(2);
//         ll.addfirst(3);
//         ll.addfirst(4);
//         ll.addfirst(5);

//         ll.print();

//         ll.head = ll.mergeSort(ll.head);

//         ll.print();






//     }
// }


// zigzag pattern means 1st is attached with last,2nd is attached with second last
// and so on 
// 1->2->3->4->5->6->null
// 1->6->2->5->3->4->null
// mainly consists of three major steps 

// (1.)dividing,calculating mid of last node of first half -> 
// take fast as head.next in slow fast pointer approach
//(2.)reverse the second half -> 3 variables and 4 variable approach
//(3.)alternative merging 





// public class linkedlist{    
//     static class Node{
//         int data;
//         Node next;

//         Node(int data){
//             this.data = data;
//             this.next = null;

//         }
//     }

//     public static Node head;
//     public static Node tail;
//     public static int size;

//     public void addfirst(int data){

//         //step1 = create newNode
//         Node newNode = new Node(data);
        
//         size++;

//         // if initially it is null
//         if(head == null){
//             head = tail = newNode;
//             return;
//         }

//         //step2 = points to head
//         newNode.next = head;

//         //step3 = update head as newNode
//         head = newNode;

//     }

//     public void addlast(int data){

//         Node newNode = new Node(data);
//         size++;
//         if(head == null){
//             head = tail = newNode;
//             return;
//         }

//         tail.next = newNode;

//         tail = newNode;
//     }

//     public void print(){
//         if(head == null){
//             System.out.println("linked list is empty");
//             return;
//         }
//         // time complexity = O(n)
//         Node temp = head;
//         while(temp != null){

//             System.out.print(temp.data+" -> ");

//             temp = temp.next;
//         }
//         System.out.println("Null");



//     }

//     public void zigzag(){
//         // finding the mid

//         Node slow = head;
//         Node fast = head.next;

//         while(fast!=null&&fast.next!=null){
//             slow = slow.next;
//             fast = fast.next.next;
//         }

//         Node mid = slow;

//         // reverse 2nd half
//         Node curr = mid.next;
//         mid.next = null;
//         Node prev  = null;
//         Node next;

//         while(curr != null){
//             next = curr.next;
//             curr.next = prev;
//             prev = curr;
//             curr = next;
//         }

//         // alternative merging

//         Node left = head;
//         Node right = prev;

//         Node nextl ,nextr;
//         while(left!=null && right!=null){
//             nextl = left.next;
//             left.next = right;
//             nextr = right.next;
//             right.next = nextl;

//             left = nextl;
//             right = nextr;
//         }

//     }

    

    

//     public static void main(String args[]){

//         linkedlist ll = new linkedlist();

//         ll.addlast(1);
//         ll.addlast(2);
//         ll.addlast(3);
//         ll.addlast(4);
//         ll.addlast(5);
//         ll.addlast(6);
       

//         ll.print();
//         ll.zigzag();
//         ll.print();
//     }
// }
















