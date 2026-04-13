//                          // Strings

// import java.util.*;
// public class sum3 {
//     public static void printletters(String str){
//         for(int i=0;i<str.length();i++){
//             System.out.print(str.charAt(i) +" ");
//         }
//         System.out.println();
//     }
    
//     // declaring the string in two ways
//     public static void main(String args[]){
//         String str = "abcd";
//         char ch[] = {'a','b','c','d'};
//         String str2 = new String("xyz");

//         // Strings are immutable

//         // Scanner sc = new Scanner(System.in);
//         // String name ;
//         // name = sc.next();
//         // System.out.println(name);

//         //lakshman pothula --> input
//         //lakshman  --> output
//         // System.out.println("please enter the message : ");
//         // String name2;
//         // name2 = sc.nextLine();
//         // System.out.println(name2);

//         //lakshmanpothula hi my name is lakshman
//         // lakshmanpothula
//         // please enter the message :
//         //  hi my name is lakshman

//         //String length
//         // String fullname = "lakshman pothula";
//         // System.out.println(fullname.length());

//         //cancatenation

//         String firstname = "lakshman";
//         String lastname = "pothula";
//         String fullname = firstname + " " +lastname;
//         System.out.println(fullname +  "is time");

//         printletters(fullname);

//     }
// }




// string is palindrome or not
// for this compare first and last element and then
// second and second last element and then so on.


// import java.util.*;

// public class sum3{
//     public static boolean isPalindrome(String str){

//         for(int i=0;i<str.length()/2;i++){  //O(n)
//             if(str.charAt(i) != str.charAt(str.length()-1-i)){
//                 return false;
//             }
//         }

//         return true;
//     }

//     public static void main(String args[]){

//         String str = "racecar"; // "noon","madam"
//         System.out.println(isPalindrome(str));


//     }
// }


// shortest path  --> for better understandin draw the graph
// import java.util.*;

// public class sum3{
//     public static float printShortestPart(String str){

//         int x=0;int y =0 ;
//         for(int i=0;i<str.length();i++){  //O(n)

//             //south
//             if(str.charAt(i) == 'S'){
//                 y--;
//             }else if(str.charAt(i) == 'N'){
//                 y++;
//             }else if(str.charAt(i) == 'E'){
//                 x++;
//             }else{
//                 x--;
//             }
//         }
//         int x_2 = x*x;
//         int y_2 = y*y;
//         return (float)Math.sqrt(x_2 + y_2);     // converting into float because integer type 
//                                                 // is only for perfect square
//     }

//     public static void main(String args[]){

//         String str = "WNEENESENNN";
//         System.out.println(printShortestPart(str));
//     }
// }



// import java.util.*;

// public class string{
        
//     public static void main(String args[]){

//         String str = "tony";
//         String str1 = "tony";
//         String str2 = new String("tony");

//         if(str == str1){
//             System.out.println("both str and str1 are equal");
//         }else{
//             System.out.println("both str and str1 are not equal");
//         }

//         if(str1 == str2){
//             System.out.println("both str2 and str1 are equal");
//         }else{
//             System.out.println("both str2 and str1 are not equal");
//         }
        
//             //output
//         // both str and str1 are equal
//         // both str2 and str1 are not equal
//         // because str,str1 and str2 points to same value but when we use "=="
//         // then it compares based on object not on value inside it so

//         if(str1.equals(str2)){
//             System.out.println("both str and str1 are equal");
//         }else{
//             System.out.println("both str and str1 are not equal");
//         }

        
        
//     }
// }


//  // subString 
// import java.util.*;

// public class string{
//     public static String substring(String str,int si,int ei){
//         String substring = "";
//         for(int i=si;i<ei;i++){
//             substring += str.charAt(i);
            

//         }
//         return substring;
//     }
        
//     public static void main(String args[]){

//         String str = "helloworld";

//         //System.out.println(substring(str, 0, 5)); 

//         // or we can use directly as 
//         System.out.println(str.substring(0,6));
        
//     }
// }

//        largest substring --> lexicographically
//        eg : ab > ba  and abcd > abce
//        here we use ".compareto" if (A != a)
//        here we use ".comparetoignorecase" if (A == a)


// import java.util.*;

// public class sum3{
    
        
//     public static void main(String args[]){  // time complexitity = x*n
//                                                 // x = length of largest 
                                                   // string in group
//                                                 // n = no of strings

//         String str[] = {"Mpple","Mzango","banana"};

//         String largest = str[0];
//         for(int i=1;i<str.length;i++){
//             if(largest.compareToIgnoreCase(str[i]) < 0){
//                 largest = str[i];
//             }
//         }

//         System.out.println(largest);
        
//     }
// }



// import java.util.*;

// public class sum3{
    
        
//     public static void main(String args[]){

//         String str[] = {"apple","mango","banana"};

//         String largest = str[0];
//         for(int i=1;i<str.length;i++){
//             if(largest.compareTo(str[i]) < 0){
//                 largest = str[i];
//             }
//         }

//         System.out.println(largest);
        
//     }
// }


//  for better understanding wathch what is string in string concepts
//  string builder
// it converts only objects to strings 
// eg : int a=10;     not possible                       Integer a = 10;   possible
//      a.tostring()                                    a.tostring(); 


// import java.util.*;

// public class sum3{
    
//     public static void main(String args[]){

//         StringBuilder sb = new StringBuilder(""); // O(26)
//         for(char ch ='a';ch<='z';ch++){
//             sb.append(ch);                             // but for string O(26*n^2)
//         }
//         System.out.println(sb);
//         System.out.println(sb.length());
        
//     }
// }


//quesetion - 4       converting to uppercase
// import java.util.*;

// public class sum3{
//     public static String toUpperCase(String str){

//         StringBuilder sb = new StringBuilder("");

//         char ch = Character.toUpperCase(str.charAt(0));
//         sb.append(ch);

//         for(int i=1;i<str.length();i++){                          //O(n)
//             if(str.charAt(i) == ' ' && i<str.length()-1){
//                 sb.append(str.charAt(i));
//                 i++;
//                 sb.append(Character.toUpperCase(str.charAt(i)));
//             }else{
//                 sb.append(str.charAt(i));
//             }
//         }

//         return sb.toString();

//     }
    
//     public static void main(String args[]){
//         String str = "hi, i am lakshman";
//         System.out.println(toUpperCase(str));

       
        
//     }
// }


//home work use string builder instead of string for better time complesity
// time complexity is O(n) but not O(n^2) because i++ in both sides so it still reaches only 
// the length of string only but not another loop

// import java.util.*;

// public class sum3{
//     public static String compressed(String str){
//         String newstr = "";

//         for(int i=0;i<str.length();i++){

//             Integer count =1;
//             while(i<str.length()-1 && str.charAt(i) == str.charAt(i+1)){
//                 count++;
//                 i++;
//             }

//             newstr += str.charAt(i);
//             if(count >1){
//                 newstr += count.toString();
//             }
//         }
//         return newstr;
//     }
  
//     public static void main(String args[]){
//         String str = "aaabbcccdd";

//        System.out.println(compressed(str));
        
//     }
// }


//        home work --> using string builder
// import java.util.*;

// public class sum3{
//     public static StringBuilder compressed(StringBuilder str){

//         StringBuilder sb =new StringBuilder();
//         for(int i=0;i<str.length();i++){
//             Integer count =1;
//             while(i<str.length()-1 && str.charAt(i) == str.charAt(i+1)){
//                 count++;
//                 i++;
//             }
//             sb.append(str.charAt(i));

//             if(count>1){
//                 sb.append(count);
//             }
//         }
//         return sb;
//     }

    
//     public static void main(String args[]){
//         StringBuilder str = new StringBuilder("aaabbcccddd");
//         System.out.println(compressed(str));

//     }
// }



// or we can also write 
// "+="   uses high time complexity so we use string builder 


// import java.util.*;

// public class sum3{
//     public static String compressed(String str){

//         StringBuilder sb =new StringBuilder();
//         for(int i=0;i<str.length();i++){
//             Integer count =1;
//             while(i<str.length()-1 && str.charAt(i) == str.charAt(i+1)){
//                 count++;
//                 i++;
//             }
//             sb.append(str.charAt(i));

//             if(count>1){
//                 sb.append(count);
//             }
//         }
//         return sb.toString();
//     }

    
//     public static void main(String args[]){
//         String str = "aabbbccddd";
//         System.out.println(compressed(str));

//     }
// }

                            // pdf answers


// 2.


// import java.util.*;

// public class string{

//     public static void main(String args[]){
//         String str="ShradhaDidi";
//         String str1="ApnaCollege";
//         String str2="ShradhaDidi";
//         System.out.println(str.equals(str1) +" "+str.equals(str2));
//     }
// }

//3.


// import java.util.*;

// public class string{

//     public static void main(String args[]){
//         String str="ApnaCollege".replace("l","");
//         System.out.println(str);
//     }
// }

//1.

// import java.util.*;

// public class string{
    

//     public static void main(String args[]){

//         Scanner sc = new Scanner(System.in);
//         String str = sc.nextLine();
//         int count  =0;

//         for(int i=0;i<str.length();i++){
            
//             char ch = str.charAt(i);
//             if(ch == 'a' || ch == 'e' || ch == 'i' || ch == 'o' || ch == 'u' ){
//                 count++;
//             }

//         }
//         System.out.println(count);


//     }
// }


//4.

// import java.util.*;

// public class string{
//     public static void main(String args[]){

//         String str1 = "heart"; // race
//         String str2 = "earth"; // care

//         str1 = str1.toLowerCase();
//         str2 = str2.toLowerCase();

//         if(str1.length() == str2.length()){
            
//             char[] str1tochar = str1.toCharArray();
//             char[] str2tochar = str2.toCharArray();

//             Arrays.sort(str1tochar);
//             Arrays.sort(str2tochar);

//             boolean result = Arrays.equals(str1tochar,str2tochar);

//             if(result){
//                 System.out.println(str1 + " and " + str2 + " are anagrams of each other ");
//             }else{
//                 System.out.println(str1 + " and " + str2 + " are not anagrams of each other ");
//             }

//         }else{
//             System.out.println(str1 + " and " + str2 + " are not anagrams of each other ");

//         }
//     }
// }


// intern() method in string

//String.intern() moves a string from heap memory to the 
// shared String pool for memory efficiency. 
// Think of it like a public library system for books (strings).

// Library Analogy
// Imagine you love reading "Java Programming":

// Without intern(): Each person buys their own copy (heap memory). 
// 100 people = 100 identical books wasting space.

// With intern(): Library keeps 1 copy. 
// Everyone borrows the same book (String pool). Saves massive space!

// == compares memory address (library vs personal copies differ)

// .equals() compares content (always same for identical text)


// import java.util.*;
// public class string{

//     public static void main(String args[]){

//         String book1 = new String("Java Programming");
//         // Your personal copy (heap)
//         String book2 = new String("Java Programming"); 
//         // Another personal copy (heap)
//         String libraryBook = book1.intern(); 
//         // Library copy (pool)

//         System.out.println(book1 == book2);     
//         // false - different physical books
//         System.out.println(book1 == libraryBook);
//         // false - personal vs library
//         System.out.println(libraryBook == "Java Programming");
//         // true - same library copy 

//          System.out.println(book1.equals(book2));     
//         // true - different physical books
//         System.out.println(book1.equals(libraryBook));
//         // true - personal vs library
//         System.out.println(libraryBook == "Java Programming");
//         // true - same library copy 





//     }
// }

// string buffer
// StringBuffer is a mutable string class in Java that 
// you can modify efficiently without creating new objects. 
// Think of it like a reusable whiteboard in a classroom.

// Whiteboard Analogy
// String: Permanent marker on paper.
// To change "Hello World" → "Hello Java", you rewrite everything (new object each time).

// StringBuffer: Erasable whiteboard.
// Write "Hello", erase "World", write "Java" in same space. Same physical board!

// import java.util.*;
// public class string{

//     public static void main(String args[]){

//         StringBuffer board = new StringBuffer("Hello World");

//         // Erase "World" (delete), write "Java" (append/replace)

//         board.delete(5, 11).append(" Java");  

//         System.out.println(board);  // "Hello Java" - same object!

//         StringBuffer sb = new StringBuffer("Hello");
//         sb.append(" World");        // "Hello World"
//         sb.insert(5, "Big ");       // "Hello Big World" 
//         sb.delete(5, 9);           // "Hello World"
//         sb.reverse();              // "dlroW olleH"


//     }
// }

// String (bad for loops):
// String s = "";
// for(int i=0; i<1000; i++) s += "a";  // Creates 1000 objects! 😱

// StringBuffer (good):
// StringBuffer sb = new StringBuffer();
// for(int i=0; i<1000; i++) sb.append("a");  // 1 object only! ✅





// StringBuffer and StringBuilder are like shared whiteboard vs personal whiteboard in a classroom.

// Classroom Analogy
// StringBuilder (Personal Whiteboard):

// You write notes alone in your room

// Fast - no one interferes

// Perfect for solo studying (single-threaded apps)

// Your compression code example!

// StringBuffer (Shared Classroom Whiteboard):

// Multiple students write simultaneously

// Teacher locks it during writing (synchronized)

// Slower but safe - no messy overlaps

// Use when classmates share it (multi-threaded)
















