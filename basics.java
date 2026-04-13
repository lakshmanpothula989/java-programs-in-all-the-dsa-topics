// import java.util.*;
// public class sum {
//     public static void main(String args[]){
//         Scanner sc  = new Scanner(System.in);
//         System.out.println("please enter the value of n : ");
//         int n = sc.nextInt();
//         int sum =0;
//         int i =1;
//         while(i<=n){
//             sum=sum+i;
//             i++;
//         }
//         System.out.println(sum);
//     }
// }


// import java.util.*;
// public class sum {
//     public static void main(String args[]){
//         Scanner sc  = new Scanner(System.in);
//         System.out.print("please enter the value of n : ");
//         int n = sc.nextInt();
        
//         for(int i=0;i<n;i++){
//             System.out.println("****");
//         }
//         System.out.println();

//     }
// }


// import java.util.*;
// public class sum {
//     public static void main(String args[]){
        
//         int n= 10899;

//         while(n!=0){
//             int lastdigit = n%10;
//             System.out.print(lastdigit + " ");
//             n =n/10;
//         }
//         System.out.println();

//     }
// }



// import java.util.*;
// public class sum {
//     public static void main(String args[]){
        
//         int n= 10899;
//         int rev = 0;

//         while(n>0){
//             int lastdigit = n%10;
//             rev = (rev * 10)+lastdigit;
//             n =n/10;
//         }
//         System.out.println(rev);

//     }
// }


// import java.util.*;
// public class sum {
//     public static void main(String args[]){
//         Scanner sc  = new Scanner(System.in);
        
//         do{
//             System.out.print("enter the number : ");
//             int n = sc.nextInt();

//             if(n%10 ==0){
//                 break;
//             }
//             System.out.println(n);

//         }while(true);

//     }
// }


// import java.util.*;
// public class sum {
//     public static void main(String args[]){
//         for(int i=0;i<5;i++){

//             if(i ==3){
//                 continue;
//             }
//             System.out.println(i);

//         }
//     }
// }



// import java.util.*;
// public class sum {
//     public static void main(String args[]){
//         Scanner sc  = new Scanner(System.in);
        
//         do{
//             System.out.print("enter the number : ");
//             int n = sc.nextInt();

//             if(n%10 ==0){
//                 continue;
//             }
//             System.out.println("the entered number is : "+n);

//         }while(true);

//     }
// }

// import java.util.*;
// public class sum {
//     public static void main(String args[]){
//         Scanner sc  = new Scanner(System.in);
//         int n =sc.nextInt();
//         boolean isPrime = true;
//         for(int i=2;i<=n-1;i++){
//             if(n%i ==0){
//                 isPrime = false;
//             }
            
//         }

//         if(isPrime == true){
//             System.out.println("the given number is an prime number");
//         }else{
//             System.out.println("the given number is not an prime number");
//         }

//     }
// }

// import java.util.*;
// public class sum {
//     public static void main(String args[]){
//         Scanner sc  = new Scanner(System.in);
//         int n =sc.nextInt();
//         boolean isPrime = true;
//         for(int i=2;i<=Math.sqrt(n);i++){
//             if(n%i ==0){
//                 isPrime = false;
//             }
            
//         }

//         if(isPrime == true){
//             System.out.println("the given number is an prime number");
//         }else{
//             System.out.println("the given number is not an prime number");
//         }

//     }
// }


// import java.util.*;
// public class sum {  // Better class name
//     public static void main(String[] args) {
//         Scanner sc = new Scanner(System.in);
//         int n = sc.nextInt();
        
//         if (n < 2) {  // Handle edge cases
//             System.out.println("The given number is not a prime number.");
//             return;
//         }
        
//         boolean isPrime = true;
//         for (int i = 2; i * i <= n; i++) {  // Efficient condition
//             if (n % i == 0) {
//                 isPrime = false;
//                 break;  // Exit early
//             }
//         }
        
//         if (isPrime) {
//             System.out.println("The given number is a prime number.");
//         } else {
//             System.out.println("The given number is not a prime number.");
//         }
//         sc.close();  // Good practice
//     }
// }


// import java.util.*;
// public class sum {
//     public static void main(String args[]){
        
//         for(int i =1;i<=4;i++){
//             for(int star =1;star<=i;star++){
//                 System.out.print("*"+" ");
//             }
//             System.out.println();
//         }

//     }
// }



// import java.util.*;
// public class sum {
//     public static void main(String args[]){
        
//         for(int line =0;line<4;line++){
//             for(int star=0;star<4-line;star++){
//                 System.out.print("*"+" ");
//             }
//             System.out.println();
//         }

//     }
// }

// import java.util.*;
// public class sum {
//     public static void main(String args[]){
//         int n=4;
//         for(int line =1;line<=n;line++){
//             for(int star=1;star<=n-line+1;star++){
//                 System.out.print("*"+" ");
//             }
//             System.out.println();
//         }

//     }
// }



// import java.util.*;
// public class sum {
//     public static void main(String args[]){
        
//         int n =4;
//         char ch = 'A';
//         for(int line=1;line<=4;line++){
//             for(int chars=1;chars<=line;chars++){
//                 System.out.print(ch+ " ");
//                 ch++;
//             }
//             System.out.println();
//         }

//     }
// }


// import java.util.*;
// public class sum {
//     public static void main(String args[]){
        
//         for(int i=1;i<=4;i++){
//             for(int j=1;j<=5;j++){
//                 if(i==1 || i==4 ||j==1 || j==5){
//                     System.out.print("*");
//                 }else{
//                     System.out.print(" ");
//                 }
//             }
//             System.out.println();
//         }

//     }
// }

// import java.util.*;
// public class sum {
//     public static void printHelloWorld(){
//         System.out.println("hello world");
//         System.out.println("hello world");
//         System.out.println("hello world");
//     }
//     public static void main(String args[]){
        
//         printHelloWorld();
        
//     }
// }


// import java.util.*;
// public class sum {
//     public static void printHelloWorld(){
//         System.out.println("hello world");
//         System.out.println("hello world");
//         System.out.println("hello world");
//     }
//     public static int calculateSum(int num1 ,int num2){ // formal parameters
//         int sum = num1+num2;
//         return sum;
//     }
//     public static void main(String args[]){
        
//       Scanner sc = new Scanner(System.in);
//       int a = sc.nextInt();
//       int b = sc.nextInt();

//       int addition = calculateSum(a, b);        // argumets or actual parameters
//       System.out.println("addition is : "+addition);
        
//     }
// }

// import java.util.*;
// public class sum {
    
//     public static int calculateProduct(int a,int b){

//         int product = a*b;
//         return product;
//     }
//     public static void main(String args[]){
//         int a = 35;
//         int b = 50;
//         int multiplication = calculateProduct(a, b);
//         System.out.println( " a * b : "+multiplication);
        
//     }
// }




// import java.util.*;
// public class sum {
    
//     public static int calFactorial(int n){

//        int f =1;
//        for(int i=1;i<=n;i++){
//         f= f*i;
//        }

//        return f;
       
//     }
//     public static void main(String args[]){
//          int total = calFactorial(4);
//          System.out.println(total);
        
//     }
// }


// import java.util.*;
// public class sum {
        //user defined method
//     public static int calFactorial(int n){

//        int f =1;

//        for(int i=1;i<=n;i++){
//         f= f*i;
//        }

//        return f;
       
//     }
        //user defined method
//     public static int binomialCoefficient(int n,int r){

//         int n_fac = calFactorial(n);
//         int r_fac = calFactorial(r);
//         int n_minus_r_fac = calFactorial(n-r);

//         int coeff = n_fac / (r_fac * n_minus_r_fac);

//         return coeff;
//     }
//     public static void main(String args[]){
//          int result =binomialCoefficient(5,5);
//          System.out.println(result);
        
//     }
// }




//funtion overloading

// import java.util.*;
// public class sum {
//     public static int sum(int a,int b){
//         return a+b;
//     }

//     public static float sum(float a,float b){
//         return a+b;
//     }   
    
//     public static void main(String args[]){
         
//         System.out.println(sum(3,2));
//         System.out.println(sum(3.2f,6.5f));
//     }
// }



// import java.util.*;
// public class sum {
    
//     public static void isPrime(int n){
//         int count = 0;
//         for(int i=2;i<=n-1;i++){
//             if(n%i == 0){
//                 count++;
//             }
           
//         }
//         if(count > 2){
//             System.out.println("the given number is not prime");
//         }else{
//             System.out.println("the given number is prime");
//         }
//     }
//     public static void main(String args[]){
         
//         isPrime(2);
//     }
// }

           //optimised way
// import java.util.*;
// public class sum {
//     public static boolean isPrime(int n){

//         for(int i=2;i<=Math.sqrt(n);i++){
//             if(n%i == 0){
//                 return false;
//             }
//         }
//         return true;
//     }
    
//     public static void main(String args[]){
//          System.out.println(isPrime(7));
        
//     }
// }

// import java.util.*;
// public class sum {
//     public static boolean isPrime(int n){

//         for(int i=2;i<=Math.sqrt(n);i++){
//             if(n%i == 0){
//                 return false;
//             }
//         }
//         return true;
//     }
//     public static void primeRange(int n){
//         // 1 is neither an prime nor an composeite number
//         for(int i=2;i<=n;i++){
//             if(isPrime(i)){
//                 System.out.print(i + " ");
//             }

//         }
//         System.out.println();

//     }
    
//     public static void main(String args[]){
//        primeRange(100);
        
//     }
// }

// converting binary to decimal

// import java.util.*;
// public class sum {
//     public static void decimalToBinary(int biNum){
//         int mynum = biNum;
//         int pow =0;
//         int dec = 0;
//         while(biNum >0){

//             int lastDigit = biNum%10;
//             dec = dec + (lastDigit* (int)Math.pow(2, pow));
//             pow++;
//             biNum = biNum/10;
//         }  
//         System.out.println("decimal of "+mynum+" = "+dec); 
//     }
    
//     public static void main(String args[]){
//         decimalToBinary(101);
//     }
// }


// converting decimal to binary
// import java.util.*;
// public class sum {
    
//     public static void decimalToBinary(int n){
//         int rem;
//         int decimalValue = n;
//         int bi =0;
//         int pow =0;
//         while(n>0){
//             rem = n%2;
//             bi = bi + (rem*(int)Math.pow(10,pow));
//             pow++;
//             n = n/2;

//         }
//         System.out.println("the binary form of "+decimalValue+" is "+bi);


//     }
    
//     public static void main(String args[]){
//        decimalToBinary(5);
//     }
// }

//method scope and block scope




// import java.util.*;
// public class sum {

//     public static void hallowRectangle(int totalRows,int totalCols){

//         int n=totalRows;
//         int m=totalCols;
//         for(int i=0;i<n;i++){
//             for(int j=0;j<m;j++){
//                 if(i==0 || i==3 || j==0 || j==4){
//                     System.out.print("*");
//                 }else{
//                     System.out.print(" ");
//                 }
//             }
//             System.out.println();
//         }
//     }
    
//     public static void main(String args[]){
       
//         hallowRectangle(4,5 );

//     }
// }


// import java.util.*;
// public class sum {

//     public static void invertedTriangle(int totalRows,int totalCols){

//         int n=totalRows;
//         int m = totalCols;
//         for(int i=1;i<=n;i++){
//             //spaces
//             for(int j=1;j<=n-i;j++){
//                 System.out.print(" ");
//             }
//             //stars
//             for(int j=1;j<=i;j++){
//                 System.out.print("*");
//             }
//             System.out.println();
//         }
//     }
    
//     public static void main(String args[]){
       
//       invertedTriangle(4, 4);

//     }
// }


// import java.util.*;
// public class sum {

//     public static void invertedTriangle(int totalRows,int totalCols){

//         int n =totalRows;
//         int m = totalCols;

//         for(int i=1;i<=n;i++){
//             for(int j=1;j<=n-i+1;j++){
//                 System.out.print(j);
//             }
//             System.out.println();
//         }
//     }
    
//     public static void main(String args[]){
       
//       invertedTriangle(5, 5);

//     }
// }

// import java.util.*;
// public class sum {

//     public static void floydsTriangle(int totalRows,int totalCols){

//         int n =totalRows;
//         int m = totalCols;

//         int count =1;

//         for(int i=1;i<=n;i++){
//             for(int j=1;j<=i;j++){
//                 System.out.print(count+" ");
//                 count++;
//             }
//             System.out.println();
//         }
//     }
    
//     public static void main(String args[]){
//        floydsTriangle(5, 5);
      

//     }
// }

// 0 - 1 triangle
// import java.util.*;

// public class sum{
//     public static void triangle(int n){

    

//     for(int i=0;i<n;i++){
//         for(int j=0;j<=i;j++){
//             if((i+j)%2 == 0){
//                 System.out.print("1"+" ");
//             }else{
//                 System.out.print("0"+" ");
//             }
//         }
//         System.out.println();
//     }
// }

// public static void main(String args[]){

//     triangle(5);

// }


// }

// import java.util.*;
// public class sum {

//     public static void first_half_butterfly(int totalRows){
//         int n =totalRows;
        

//         for(int i=1;i<=n;i++){
//             for(int j=1;j<=i;j++){
//                 System.out.print("*"+" ");
//             }
//             for(int j=0;j<2*(n-i);j++){
//                 System.out.print(" "+" ");
//             }
//             for(int j=1;j<=i;j++){
//                 System.out.print("*"+" ");
//             }
//             System.out.println();
//         }
        
        
//     }
//     public static void second_half_butterfly(int totalRows){
//         int n =totalRows;
        

//         for(int i=0;i<n;i++){
//             for(int j=0;j<n-i;j++){
//                 System.out.print("*"+" ");
//             }
//             for(int j=0;j<2*i;j++){
//                 System.out.print(" "+" ");
//             }
//             for(int j=0;j<n-i;j++){
//                 System.out.print("*"+" ");
//             }
//             System.out.println();
//         }
        
        
//     }
    
//     public static void main(String args[]){
//         first_half_butterfly(4);
//         second_half_butterfly(4);
      

//     }
// }

// both are same above and below are

// import java.util.*;
// public class sum {

//     public static void first_half_butterfly(int totalRows){
//         int n =totalRows;
        

//         for(int i=1;i<=n;i++){
//             for(int j=1;j<=i;j++){
//                 System.out.print("*"+" ");
//             }
//             for(int j=0;j<2*(n-i);j++){
//                 System.out.print(" "+" ");
//             }
//             for(int j=1;j<=i;j++){
//                 System.out.print("*"+" ");
//             }
//             System.out.println();
//         }
        
        
//     }
//     public static void second_half_butterfly(int totalRows){
//         int n =totalRows;
        

//         for(int i=n;i>=1;i--){
//             for(int j=1;j<=i;j++){
//                 System.out.print("*"+" ");
//             }
//             for(int j=0;j<2*(n-i);j++){
//                 System.out.print(" "+" ");
//             }
//             for(int j=1;j<=i;j++){
//                 System.out.print("*"+" ");
//             }
//             System.out.println();
//         }
        
        
//     }
    
//     public static void main(String args[]){
//         first_half_butterfly(4);
//         second_half_butterfly(4);
      

//     }
// }

// import java.util.*;
// public class sum{

//     public static void Rombus(int n){
//         for(int i=1;i<=n;i++){
//             for(int j=1;j<=n-i;j++){
//                 System.out.print(" "+" ");
//             }
//             for(int k=1;k<=n;k++){
//                 System.out.print("*"+" ");
//             }
//             System.out.println();


//         }
//     }
//     public static void main(String args[]){
//         Rombus(5);
//     }
// }


// import java.util.*;
// public class sum{

//     public static void HollowRombus(int n){
//         for(int i=1;i<=n;i++){
//             for(int j=1;j<=n-i;j++){
//                 System.out.print(" "+" ");
//             }
//             for(int k=1;k<=n;k++){
//                 if(i==1 || k==1 || i==n || k==n){
//                     System.out.print("*"+" ");
//                 }else{
//                     System.out.print(" "+" ");
//                 }
//             }
//             System.out.println();


//         }
//     }
//     public static void main(String args[]){
//         HollowRombus(5);
//     }
// }


// import java.util.*;
// public class sum{

//     public static void first_half_diamond(int n){
//         for(int i=1;i<=n;i++){
//             for(int j=1;j<=n-i;j++){
//                 System.out.print(" "+" ");
//             }
//             for(int k=1;k<=(2*i)-1;k++){
//                 System.out.print("*"+" ");
//             }
//             System.out.println();
//         }
//     }

//     public static void second_half_diamond(int n){
//         for(int i=n;i>=1;i--){
//             for(int j=1;j<=n-i;j++){
//                 System.out.print(" "+" ");
//             }
//             for(int k=1;k<=(2*i)-1;k++){
//                 System.out.print("*"+" ");
//             }
//             System.out.println();
//         }
//     }
//     public static void main(String args[]){
//         first_half_diamond(4);
//         second_half_diamond(4);
//     }
// }



























