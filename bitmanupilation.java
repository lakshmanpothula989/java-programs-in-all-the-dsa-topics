// import java.util.*;
// public class bitmanupilation {
    
//     public static void main(String args[]){
//         System.out.println(5&6);
//         System.out.println(5|6); 
//         System.out.println(5^6);

//         System.out.println(~5);       // must have to watch the 1's complementary video in bit manipulation

//         // left shift  = 5<<2 -->  (000101) --> (010100)  simple formula a<<b = a*(b^2)
//         System.out.println(5<<2);

//         // left shift  = 6>>1 -->  (000110) --> (000011)  simple formula a<<b = a*(b/2)
//         System.out.println(6>>1);
//     }

// }


// import java.util.*;
// public class bitmanupilation {
    
//     public static void evenOrOdd(int n){
//         int bitmask = 1;
//         if((n&1) == 0){
//             System.out.println("even number");
//         }else{
//             System.out.println("odd number");
//         }
//     }
//     public static void main(String args[]){
//         evenOrOdd(1);
//         evenOrOdd(9);
//         evenOrOdd(26);
//     }

// }



// import java.util.*;
// public class bitmanupilation {
    
//     public static void getbit(int n){
//         int position = 2;      // second position means third bit
//         int bitmask = 1<<position;

//         if((n&bitmask) == 0){
//             System.out.println("the element at position "+position+" is 0.");
//         }else{
//             System.out.println("the element at position "+position+" is 1.");
//         }
//     }
//     public static void main(String args[]){
//        getbit(7);
//        getbit(1);
//     }

// }


// import java.util.*;
// public class bitmanupilation {
    
//     public static int setbit(int n){
//         int position = 2;      // second position means third bit
//         int bitmask = 1<<position;

//         return (n|bitmask);
//     }
//     public static void main(String args[]){
//        System.out.println(setbit(1));
//     }

// }



// import java.util.*;
// public class bitmanupilation {
//     public static int clear_i_th_bit(int n){
//         int pos = 2;
//         int bitmask = 1 << pos;

//         int notbitmask = ~(bitmask);

//         return n&notbitmask;
//     }
//     public static void main(String args[]){

//         System.out.println(clear_i_th_bit(7));
//     }

// }



// import java.util.*;
// public class bitmanupilation {
    
//     public static int setbit(int n){
//         int position = 0;      // second position means third bit
//         int bitmask = 1<<position;

//         return (n|bitmask);
//     }
//     public static int clear_i_th_bit(int n){

//         int pos = 0;
//         int bitmask = 1 << pos;

//         int notbitmask = ~(bitmask);

//         return n&notbitmask;
//     }

//     public static int update_bit(int n,int newbit){

//         if(newbit == 0){
//             return clear_i_th_bit(n);
//         }else{
//             return setbit(n);
//         }
//     }
//     public static void main(String args[]){

//         System.out.println(update_bit(7, 0));
//         System.out.println(update_bit(7, 1));

//     }

// }

                   // we can also write it as below also and time complexity is same


// import java.util.*;
// public class bitmanupilation{
    
//     public static int setbit(int n){
//         int position = 0;      // second position means third bit
//         int bitmask = 1<<position;

//         return (n|bitmask);
//     }
//     public static int clear_i_th_bit(int n){

//         int pos = 0;
//         int bitmask = 1 << pos;

//         int notbitmask = ~(bitmask);

//         return n&notbitmask;
//     }

//     public static int update_bit(int n,int newbitmask){
//         n = clear_i_th_bit(n);
//         int bitmask = newbitmask << 0 ;
//         return n|bitmask;
//     }

//     public static void main(String args[]){
//         System.out.println(update_bit(7, 0));
//         System.out.println(update_bit(7, 1));

//     }
// }


         // here (-1) can be represented in as (11111) also (~0)
         // here we have to clear the last i bits 
         // after shifting it becomes (11100) and get and operation with n
// import java.util.*;
// public class bitmanupilation{

//     public static int clearIbits(int n ,int i){

//         int bitmask = (~0) << i;
//         return n&bitmask;
//     }

//     public static void main(String args[]){

//         System.out.println(clearIbits(10, 2));
//     }
// }


// for better understanding watch the video  --> clear range of bits
// import java.util.*;
// public class bitmanupilation{
//     public static int clearbitinrange(int n,int i,int j){

//         int a = ((~0) << j+1);
//         int b = (1<<i)-1;       // as we know 2^b = 1<<b
//                                 //  2^1 -1 = 01
//                                 //  2^2 -1 = 011
//                                 //  2^3 -1 = 0111
//         int bitmask = a|b;
//         return n&bitmask;

//     }

   

//     public static void main(String args[]){

//         System.out.println(clearbitinrange(10, 1, 2));
//     }
// }


// import java.util.*;
// public class bitmanupilation{
    
//     public static int powerof2(int n){
//         // the and operation of 4 and 3 is 0 (100 & 011) = (000)
//         return n&(n-1);
//     }
   

//     public static void main(String args[]){
//         int result = powerof2(16);

//         if(result == 0){
//             System.out.println("given number is a power of 2");

//         }else {
//             System.out.println("given number is not a power of 2");
//         }
//     }
// }



// import java.util.*;
// public class bitmanupilation{
    
    
//     public static int countsetbits(int n){

//         int count = 0;

//         while(n!=0){
//             if((n & (1<<0))==1){
//                 count++;                   // time complexity is O(log(n)) or O(log(n)+1)
//                                            // because we are representing bits here
//             }                              // if we take n =16 then log(16)+1 = 4+1 =5 
//              n = n>>1;                     // 5 bits (16) --> 10000
//         }
//         return count;
//     }

//     public static void main(String args[]){
//         System.out.println(coutnsetbits(16));
//     }
// }


                     // for better understanding check chatgpt and fast exponential code
                     // it's time complexity is O(log(n)+1)  instead of O(n)
// import java.util.*;
// public class bitmanupilation{

//     public static int fastexponential(int a,int binary){
//         int ans =1;
//         while(binary>0){
//             if((binary & 1) != 0){
//                 ans =ans *a;
//                 a = a*a;
//                 binary= binary>>1;
//             }else{
//                 ans = ans*1;
//                 a =a*a;
//                 binary = binary >>1;
//             }

//         }
//         return ans;
//     }
//     public static void main(String args[]){
//         System.out.println(fastexponential(6, 5));
//     }
// }
                                // or  same as above
                                

// import java.util.*;
// public class bitmanupilation{

//     public static int fastexponential(int a,int binary){
//         int ans =1;
//         while(binary>0){
//             if((binary & 1) != 0){
//                 ans =ans *a;
//             }
//                 a = a*a;
//                 binary= binary>>1;

//         }
//         return ans;
//     }
//     public static void main(String args[]){
//         System.out.println(fastexponential(10, 5));
//     }
// }

            // search and solve some questions based on modular exponential


//here the symbol "^" represents xor operation not for power 
// and for that we use math.pow(a,b)
// The code int a = 12; int b = 25; System.out.println(a ^ b); 
// outputs 21 because XOR compares binary bits position-by-position.
//   01100   ← 12 (1100)
// ^ 11001   ← 25 (11001) 
//  -------
//   10101   ← Result = 21 (16+4+1)
// for similar elements present in base and exponential answer is "0"



// import java.util.*;
// public class bitmanupilation{

//     public static int fastexponential(int a){
//         a= a^a;
//         return a;

//     }
//     public static void main(String args[]){
//         Scanner sc  = new Scanner(System.in);
//         System.out.print("please! enter the number : ");
//         int x = sc.nextInt();
//         System.out.println(fastexponential(x));
//     }
// }


// swaping without using third element
// The XOR swap works because XOR has the property a ^ a = 0 and a ^ 0 = a
// import java.util.*;
// public class bitmanupilation{

    
//     public static void main(String args[]){
      
//         int x=3,y=4;
//         System.out.println("Before swap: x = "+x+" and y = "+y);
//         //swap using xor
//         x=x^y;
//         y=x^y;
//         x=x^y;
//         System.out.println("After swap: x = "+x+" and y = "+y);
//     }
// }

//with out using +,-,*,/ or any arthematic operation add 1 to integer
// since we know                  -x = ~x + 1;  negative of number is complement +1
// so (by replacing x by ~x)      -~x = x + 1 
// only see the x + 1 not -~x because we want to add an 1 to integer

// import java.util.*;
// public class bitmanupilation{

    
//     public static void main(String args[]){

//         Scanner sc = new Scanner(System.in);
//         System.out.print("enter the element x to add 1 : ");
//         int x = sc.nextInt();

//         System.out.println(-~x);

//         System.out.print("enter the element y to add 1 : ");    
//         int y = sc.nextInt();
//         System.out.println(-~y);

//         System.out.print("enter the element z to add 1 : ");    
//         int z = sc.nextInt();
//         System.out.println(-~z);
//     }
// }


// converting upper characters to lower characters

// import java.util.*;
// public class bitmanupilation{
//     public static void main(String args[]){
//         // Convert uppercase character to lowercase
//         for(char ch='A';ch<='Z';ch++) {
//             System.out.print((char)(ch|' '));
//         }
//         // prints abcdefghijklmnopqrstuvwxyz
//     }
// }









