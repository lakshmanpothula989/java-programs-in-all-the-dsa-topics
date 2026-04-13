// import java.util.*;
// public class recursion {
//     public static void printdecreasing(int n){

//         if(n==1){                        // in memory --> call stack
//             System.out.print(n);
//             return;
//         }
//         System.out.print(n+" ");
//         print(n-1);
//     }
//     public static void main(String args[]){

//         printdecreasing(7);
//     }
// }


// import java.util.*;
// public class recursion {
//     public static void printincreasing(int n,int i){

//         if(i == n){
//             System.out.print(i);
//             return;
//         }
//         System.out.print(i+" ");
//         printincreasing(n, i+1);
        
//     }
//     public static void main(String args[]){

//         printincreasing(10, 1);
//     }
// }



// import java.util.*;
// public class recursion {
//     public static void printincreasing(int n){

//         if(n == 1){
//             System.out.print(n + " ");
//             return;
//         }
        
//         printincreasing(n-1);
//         System.out.print(n + " ");
        
//     }
//     public static void main(String args[]){

//         printincreasing(10);
//     }
// }



// import java.util.*;
// public class recursion {
//     public static int printfactorial(int n){

//         if(n==0){
//             return 1;
//         }
//         return n*printfactorial(n-1);
//     }
//     public static void main(String args[]){
//         System.out.println(printfactorial(5));
       
//     }
// }



// import java.util.*;
// public class recursion {
//     public static int printfactorial(int n){

//         if(n==0){
//             return 1;       // time complexity = O(n) and even though during
//                             // the program execution the recursion uses call stack
//                             // so 
//                             // space  complexity = O(n)
//         }
//         return n*printfactorial(n-1);
//     }
//     public static void main(String args[]){
//         System.out.println(printfactorial(5));
       
//     }
// }



// import java.util.*;
// public class recursion {
//     public static int sumofnum(int n){

//         if(n==0){
//             return 0;
//         }
//         int result = n+sumofnum(n-1);
//         return result;
//     }
//     public static void main(String args[]){
       
//        System.out.println(sumofnum(10));
//     }
// }



// import java.util.*;
// public class recursion {
//     public static int fibbnaci(int n){

//         if(n==1 || n==0){
//             return n;
//         }
//         int fnm1 = fibbnaci(n-1);     //time complexity = O(2^n)
                                         //space complexity = O(n)
//         int fnm2 = fibbnaci(n-2);
//         return fnm1 + fnm2;
        
//     }
//     public static void main(String args[]){
//         System.out.println(fibbnaci(5));
   
//     }
// }




// import java.util.*;
// public class recursion {
//     public static boolean isSorted(int arr[],int i){
        
//         if(i == arr.length-1){
//             return true;
//         }
//                                                     // time complexity = O(n)
//                                                     // space complexity = O(n)
//         if(arr[i]>arr[i+1]){
//             return false;
//         }
//         return isSorted(arr, i+1);

//     }
//     public static void main(String args[]){
        
//         int arr[] = {1,2,3,4,5};
//         System.out.println(isSorted(arr, 0));
   
//     }
// }


// import java.util.*;
// public class recursion {
//     public static int firstOccr(int arr[],int i,int key){

//         if(i == arr.length){
//             return -1;
//         }
//         if(arr[i] == key){
//             return i;
//         }
//         return firstOccr(arr, i+1, key);
//     }
//     public static void main(String args[]){
        
//         int arr[] = {3,1,6,3,7,9,8,12,5,3,6,9,0};
//         System.out.print(firstOccr(arr, 0, 9));
   
//     }
// }


// watch video

// import java.util.*;
// public class recursion {
//     public static int lastOccr(int arr[],int i,int key){
        
//         if(i==arr.length){
//             return -1;
//         }
//         int isfound = lastOccr(arr, i+1, key);
//         if(isfound  != -1){// type this code in chatgpt and say "give call stack"
//             return isfound;
//         }
//         if(arr[i] == key){
//             return i;
//         }

//         return -1;
//     }
//     public static void main(String args[]){
        
//         int arr[] = {9,8,12,9};
//         System.out.print(lastOccr(arr, 0, 9));
   
//     }
// }

          // also can be written as

// import java.util.*;
// public class recursion {
//     public static int lastOccr(int arr[],int i,int key){
        
//         if(i==arr.length){
//             return -1;
//         }
//         int isfound = lastOccr(arr, i+1, key);
//         if(isfound  == -1 && arr[i] == key){// type this code in chatgpt and say "give call stack"
//             return i;
//         }
       
//         return isfound;
//     }
//     public static void main(String args[]){
        
//         int arr[] = {9,8,12,9};
//         System.out.print(lastOccr(arr, 0, 9));
   
//     }
// }



// import java.util.*;
// public class recursion {
//     public static int xpowern(int x,int n){
//         if(n==0){
//             return 1;
//         }
//         if(x==0){
//             return 0;           // time compl = O(n)
//         }

//         int x_nm1 = xpowern(x,n-1);
//         int x_n = x*x_nm1;
//         return x_n;
//         // or directly
//         // return x*xpowern(x,n-1);
       
//     }
//     public static void main(String args[]){
        
//        System.out.println(xpowern(2, 5));
   
//     }
// }
              // but also O(n) time comp 

// import java.util.*;
// public class recursion {
    
//     public static int xpowern(int x,int n){

//         if(n==0){
//             return 1;
//         }         
//         int result = xpowern(x, n/2) * xpowern(x, n/2);

//         if(n %2 != 0){
//             result = x*result;
//         }
//         return result;

//     }
//     public static void main(String args[]){
        
//         System.out.println(xpowern(2, 5));
   
//     }
// }

    // here is the optimised code --> O(logn)



// import java.util.*;
// public class recursion {
    
//     public static int xpowern(int x,int n){

//         if(n==0){
//             return 1;
//         }         
//         int result = xpowern(x, n/2);
//         int finalresult = result*result;

//         if(n %2 != 0){
//             finalresult = x*finalresult;
//         }
//         return finalresult;

//     }
//     public static void main(String args[]){
        
//         System.out.println(xpowern(2, 5));
   
//     }
// }

// tailing problem

// import java.util.*;
// public class recursion {
//     public static int tailing(int n){
//         //base case
//         if(n==0||n==1){
//             return 1;
//         }
//         //kaam
//         //vertical choice
//         int fnm1 = tailing(n-1);

//         //horzontal choice
//         int fnm2 = tailing(n-2);

//         int totalWays = fnm1+fnm2;

//         return totalWays;   
//     }
//     public static void main(String args[]){
//         System.out.println(tailing(3));
   
//     }
// }




// import java.util.*;
// public class recursion {
//     public static int friendsPairs(int n){

//         //base case
//         if(n==1 || n==2){
//             return n;
//         }
//         //choice
//         //single
//         int singleways = friendsPairs(n-1);
        
//         //pairs
//         int pairways = (n-1) * friendsPairs(n-2);

//         //totalways
//         int totalways = singleways+pairways;

//         return totalways;
//     }
    
//     public static void main(String args[]){
//         System.out.println(friendsPairs(3));
   
//     }
// }



// import java.util.*;
// public class recursion {
    
//     public static void printbinaryString(int n,int lastPlace,String str){

//         if(n==0){
//             System.out.println(str);
//             return;
        
//         }

//         if(lastPlace == 0){
//             printbinaryString(n-1, 0, str+"0");
//             printbinaryString(n-1, 1, str+"1");
//         }else{
//             printbinaryString(n-1, 0, str+"0");
//         }
//     }
//     public static void main(String args[]){
        
//         printbinaryString(3, 0, "");
//     }
// }
        
          // or 


// import java.util.*;
// public class recursion {
    
//     public static void printbinaryString(int n,int lastPlace,String str){

//         if(n==0){
//             System.out.println(str);
//             return;
//         }


//         //kaam
//         printbinaryString(n-1, 0, str+"0");

//         if(lastPlace == 0){
//             printbinaryString(n-1, 1, str+"1");
//         }
//     }
//     public static void main(String args[]){
        
//         printbinaryString(3, 0, "");
//     }
// }

// public class recursion{

//     public static void findIndex(int arr[],int target,int low){

//         if(low == arr.length){
//             return;
//         }
//         if(arr[low] == target){
//             System.out.println(low);
//         }
        
        
//         findIndex(arr, target, ++low);
//     }
//     public static void main(String args[]){
//         int arr[] = {2,11,3,4,7,2,3,2,1};
//         int target = 2;

//         findIndex(arr, target, 0);

//     }
// }


































