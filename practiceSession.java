// import java.util.*;
// public class practiceSession {
//     public static boolean isPalindrome(int x){
//         String str = Integer.toString(x);
//         int n = str.length();
//         for(int i=0;i<n/2;i++){
//             if(str.charAt(i) != str.charAt(n-1-i)){
//                 return  false;
//             }
//         }
//         return true;
//     }
//     public static void main(String args[]){
        
//         System.out.println(isPalindrome(12321));
//     }
// }


// import java.util.*;
// public class practiceSession {
//     public static boolean isPalindrome(int x){

//         if(x<0){
//             return false;
//         }
        
//         int rem=0;
//         int rev = 0;
//         int original = x;
//         while(x>0){
//             rem = x%10;
//             rev= rev*10 + rem;
//             x = x/10;

//         }
//         if(rev == original){
//             return true;
//         }else{
//             return false;
//         }
        
//     }
//     public static void main(String args[]){
        
//         System.out.print(isPalindrome(101));
//     }
// }



// import java.util.*;
// public class practiceSession {
//     public static void pattern(int x){
        
//         for(int i=0;i<x;i++){
//             int count = 1;
//             for(int j=0;j<=i;j++){
//                 // System.out.print(count + " "); 
//                  System.out.print(j+1 + " ");
//                 // count++;
//             }
//             System.out.println();
//         }
//     }


//     public static void main(String args[]){
//         pattern(5);
//     }
// }



