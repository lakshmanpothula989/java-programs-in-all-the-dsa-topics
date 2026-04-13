// import java.util.*;
// public class sum2 {
//     public static void bubblesort(int arr[]){
//          int swap = 0;   
//         for(int i=0;i<arr.length-1;i++){
             
//             for(int j=0;j<arr.length-1-i;j++){
//                 if(arr[j] > arr[j+1]){
//                     //swap
//                     int temp = arr[j];
//                     arr[j] = arr[j+1];
//                     arr[j+1] = temp;
//                     swap++;
//                 }
//             }

//         }
//         if(swap == 0){
//             System.out.println("array is sorted");
//         }
        

        
//     }
//     public static void printArray(int arr[]){
//         for(int i=0;i<arr.length;i++){
//             System.out.print(arr[i] + " ");
//         }
//     }
    
//     public static void main(String args[]){
//         int arr[] = {1,2,3,4,5,6};
//         bubblesort(arr);
        
        

//         printArray(arr);
//     }
// }


// import java.util.*;
// public class sum2 {
    
//     public static void selectionSort(int arr[]){

//         for(int i=0;i<arr.length-1;i++){
//             int minpos = i;
//             for(int j=i+1;j<arr.length;j++){
//                 if(arr[minpos]>arr[j]){
//                     minpos = j;
//                 }
//             }
//             //swap
//             int temp = arr[minpos];
//             arr[minpos] = arr[i];
//             arr[i] = temp;
//         }
//     }
    
    
//     public static void main(String args[]){
//         int arr[] = {5,3,4,2,1};
//         selectionSort(arr);
//         System.out.print(Arrays.toString(arr));

//     }
// }


// import java.util.*;
// public class sum2 {
//     // playing cards
//     public static void insersionSort(int arr[]){

//         for(int i=1;i<arr.length;i++){
//             int curr = arr[i];
//             int prev = i-1;

//             while(prev >=0 && arr[prev] > curr){
//                 arr[prev+1] = arr[prev];
//                 prev--;
//             }
//             //insertion
//             arr[prev+1] = curr;
//         }
//     }
//     public static void main(String args[]){
//         int arr[] = {5,3,4,2,1};
//         insersionSort(arr);
//         System.out.print(Arrays.toString(arr));


//     }
// }




// built in sorting funtions

// import java.util.Arrays;
// public class sum2{

//     public static void main(String args[]){
//         int arr[] = {5,3,4,2,1};
//         // for all
//         Arrays.sort(arr);
//         System.out.println(Arrays.toString(arr));

        

//         //output
//         //[1, 2, 3, 4, 5]
//     }
// }


// import java.util.Arrays;
// public class sum2{

//     public static void main(String args[]){
//         int arr[] = {5,3,4,2,1};
//         // for index based
//         //here 3 means before that index only are sorted
//         Arrays.sort(arr,0,3);
//         System.out.println(Arrays.toString(arr));

        

//         //output
//         //[3, 4, 5, 2, 1]
//     }
// }



// import java.util.Arrays;
// import java.util.Collections;
// public class sum2{

//     public static void main(String args[]){
//         Integer arr[] = {5,3,4,2,1};       // we use if it is imported
//         // for all
//         //in desending order
//         Arrays.sort(arr,Collections.reverseOrder());
//         System.out.print(Arrays.toString(arr));
        
//         //output
//         //[5, 4, 3, 2, 1]
        
//     }
// }


// import java.util.Arrays;
// import java.util.Collections;
// public class sum2{

//     public static void main(String args[]){
//         Integer arr[] = {3,4,5,2,1};       // we use if it is imported
//         // for index based
//         //in desending order
//         Arrays.sort(arr,0,3,Collections.reverseOrder());
//         System.out.print(Arrays.toString(arr));
        
//         //output
//         //[5, 4, 3, 2, 1]
        
//     }
// }

// import java.util.Arrays;
// import java.util.Collections;
// public class sum2{
//     public static int compare(int a,int b){
//         // a < b -> -ve
//         // a == b -> 0
//         // a > b -> +ve
//         return a-b; 
//     }
//     public static void main(String args[]){
//       System.out.println(compare(3, 4));
        
//     }
// }


// //  this sorting technique is used only when small range and duplicate value
// import java.util.Arrays;
// public class sum2{
//     public static void countingSort(int arr[]){
//         int largest = Integer.MIN_VALUE;
//         for(int i=0;i<arr.length;i++){
//             largest = Math.max(largest, arr[i]);
//         }

//         int count[]  = new int[largest+1];
//         for(int i=0;i<arr.length; i++){
//             count[arr[i]]++;
//         }

//         // sorting
//         int j=0;
//         for(int i=0;i<count.length;i++){
//             while(count[i] > 0) {
//                 arr[j] = i;
//                 j++;
//                 count[i]--;
//             }
//         }
//     }

//     public static void main(String args[]){

//         int arr[] = {1,4,1,3,2,4,3,7};
//         countingSort(arr);
//         System.out.print(Arrays.toString(arr));
        
//     }
// }



// import java.util.*;
// public class sum2 {
//     public static void bubblesort(int arr[]){
//          int swap = 0;   
//         for(int i=0;i<arr.length-1;i++){
             
//             for(int j=0;j<arr.length-1-i;j++){
//                 if(arr[j] > arr[j+1]){
//                     //swap
//                     int temp = arr[j];
//                     arr[j] = arr[j+1];
//                     arr[j+1] = temp;
//                     swap++;
//                 }
//             }

//         }
//         if(swap == 0){
//             System.out.println("array is sorted");
//         }
        

        
//     }
//     public static void printArray(int arr[]){
//         for(int i=0;i<arr.length;i++){
//             System.out.print(arr[i] + " ");
//         }
//     }
    
//     public static void main(String args[]){
//         int arr[] = {3,6,2,1,8,7,4,5,3,1};
//         bubblesort(arr);
//         printArray(arr);
//     }
// }


// import java.util.*;
// public class sum2 {
    
//     public static void selectionSort(int arr[]){

//         for(int i=0;i<arr.length-1;i++){
//             int minpos = i;
//             for(int j=i+1;j<arr.length;j++){
//                 if(arr[minpos]>arr[j]){
//                     minpos = j;
//                 }
//             }
//             //swap
//             int temp = arr[minpos];
//             arr[minpos] = arr[i];
//             arr[i] = temp;
//         }
//     }
    
    
//     public static void main(String args[]){
//         int arr[] = {3,6,2,1,8,7,4,5,3,1};
//         selectionSort(arr);
//         System.out.print(Arrays.toString(arr));

//     }
// }



// import java.util.*;
// public class sum2 {
//     // playing cards
//     public static void insersionSort(int arr[]){

//         for(int i=1;i<arr.length;i++){
//             int curr = arr[i];
//             int prev = i-1;

//             while(prev >=0 && arr[prev] > curr){
//                 arr[prev+1] = arr[prev];
//                 prev--;
//             }
//             //insertion
//             arr[prev+1] = curr;
//         }
//     }
//     public static void main(String args[]){
//         int arr[] = {3,6,2,1,8,7,4,5,3,1};
//         insersionSort(arr);
//         System.out.print(Arrays.toString(arr));
//     }
// }



// import java.util.Arrays;
// public class sum2{
//     public static void countingSort(int arr[]){
//         int largest = Integer.MIN_VALUE;
//         for(int i=0;i<arr.length;i++){
//             largest = Math.max(largest, arr[i]);
//         }

//         int count[]  = new int[largest+1];
//         for(int i=0;i<arr.length; i++){
//             count[arr[i]]++;
//         }

//         // sorting
//         int j=0;
//         for(int i=0;i<count.length;i++){
//             while(count[i] > 0) {
//                 arr[j] = i;
//                 j++;
//                 count[i]--;
//             }
//         }
//     }

//     public static void main(String args[]){

//         int arr[] = {3,6,2,1,8,7,4,5,3,1};
//         countingSort(arr);
//         System.out.print(Arrays.toString(arr));
        
//     }
// }



// import java.util.*;
// public class sum2{
//     public static boolean search(int matrix[][],int key){

//         for(int i=0;i<matrix.length;i++){
//             for(int j=0;j<matrix[0].length;j++){
//                 if(matrix[i][j] == key){
//                     System.out.print("element found at ("+i+","+j+")");
//                     return true;
//                 }
//             }
//         }
//         System.out.println("key not found");
//         return false;
//     }

//     public static void main(String args[]){

//         int matrix[][] = new int[3][3];
//         int n = matrix.length;
//         int m = matrix[0].length;
//         System.out.print("please enter the matrix elements : ");

//         Scanner sc = new Scanner(System.in);
//         //input
//         for(int i=0;i<n;i++){
//             for(int j=0;j<m;j++){
//                 matrix[i][j] = sc.nextInt();
//             }
//         }
//         //output
//         for(int i=0;i<n;i++){
//             for(int j=0;j<m;j++){
//                 System.out.print(matrix[i][j]+" ");
//             }
//             System.out.println();
//         }

//         search(matrix, 5);

//     }
// }



// import java.util.*;
// public class sum2{
//     public static void spiral(int matrix[][]){

//         int startrow = 0;
//         int endrow = matrix.length-1;
//         int startcol = 0;
//         int endcol = matrix[0].length-1;

//         while(startrow <= endrow && startcol <= endcol){

//             //top
//             for(int j = startcol;j<=endcol;j++){
//                 System.out.print(matrix[startrow][j] + " ");
//             }

//             //right 
//             for(int i = startrow+1;i<=endrow;i++){
//                 System.out.print(matrix[i][endcol] + " ");

//             }

//             //bottom
//             for(int j = endcol - 1;j>=startcol;j--){
//                 if(startrow == endrow){
//                     break;
//                 }
//                 System.out.print(matrix[endrow][j] + " ");
//             }

//             //left
//             for(int i = endrow-1;i>= startrow+1;i--){
//                 if(startcol == endcol){
//                     break;
//                 }
//                 System.out.print(matrix[i][startcol] + " ");
//             }

//             startrow++;
//             startcol++;
//             endrow--;
//             endcol--;

//         }
//         System.out.println();

//     }


//     public static void main(String args[]){
//         int matrix[][] = {{1,2,3,4}, 
//                           {5,6,7,8},
//                           {9,10,11,12},
//                           {13,14,15,16}};

//         spiral(matrix);

//     }
// }



// diagonal matrix       -->     brute force method  O(n^2)

// import java.util.*;

// public class sum2{
//     public static int diagonal(int matrix[][]){

//         int sum=0;
//         for(int i=0;i<matrix.length;i++){
//             for(int j=0;j<matrix[0].length;j++){

//                 if(i==j){
//                     sum += matrix[i][i];
//                 }
//                 else if(i+j == matrix.length-1){
//                     sum += matrix[i][j];
//                 }
//             }
//         }
//         return sum;
//     }

//     public static void main(String args[]){

//         int matrix[][] = {{1,2,3,4}, 
//                           {5,6,7,8},
//                           {9,10,11,12},
//                           {13,14,15,16}};

//         System.out.print(diagonal(matrix));
//     }
// }





// diagonal matrix       -->     optimised method O(n)

// import java.util.*;

// public class sum2{
//     public static int diagonal(int matrix[][]){

//         int sum=0;
//         for(int i=0;i<matrix.length;i++){

//             sum += matrix[i][i];

//             if(i != matrix.length-1-i){
//                 sum += matrix[i][matrix.length-1-i];
//             }
//         }
//         return sum;
//     }

//     public static void main(String args[]){

//         int matrix[][] = {{1,2,3,4}, 
//                           {5,6,7,8},
//                           {9,10,11,12},
//                           {13,14,15,16}};

//         System.out.print(diagonal(matrix));
//     }
// }



// sorted matrix search  -->stare case search
// home work --> take (n-1,0) as its starting point  
// if n>>m  --> O(n)  or   m>>n  --> O(m)   or   in worst case --> O(n+m)

// import java.util.*;
// public class sum2{
//     public static boolean stareCaseSearch(int matrix[][],int key){

//         int row = 0;
//         int col = matrix[0].length-1;

//         while(row < matrix.length && col >= 0){

//             if(matrix[row][col] == key){
//                 System.out.println("found key at ("+row+","+col+")");
//                 return true;
//             }
//             else if(key < matrix[row][col]){
//                 col--;
//             }
//             else{
//                 row++;
//             }
//         }
//         System.out.println("key not found!");
//         return false;
//     }

//     public static void main(String args[]){

//         int matrix[][] = {{1,2,3,4}, 
//                           {5,6,7,8},
//                           {9,10,11,12},
//                           {13,14,15,16}};
//         int key = 7;
//         stareCaseSearch(matrix, key);
//     }
// }


// import java.util.*;
// public class sum2{
//     public static int printnum(int arr[][],int target){
//         int count = 0;
//         for(int i=0;i<arr.length;i++){
//             for(int j=0;j<arr[0].length;j++){
//                 if(arr[i][j] == target){
//                     count++;
//                 }
//             }
//         }
//         return count;
//     }

//     public static void main(String args[]){

//         int arr[][] = {{4,7,8},{8,8,7}};
//         int target = 7;
//         System.out.println(printnum(arr, target));
//     }
// }




// public class sum2{
//     public static int returnsum(int arr[][]){
//         int sum=0;
//         int row = 2;
//         for(int i=0;i<arr[0].length;i++){
//             sum += arr[row-1][i];
//         }
//         return sum;
//     }

//     public static void main(String args[]){
//         int arr[][] = {{1,5,6},
//                        {4,6,3},
//                        {2,7,9}};
//         System.out.println(returnsum(arr));

//     }
// }

// import java.util.*;
// public class sum2{
//     public static void printmatrix(int arr[][]){

//         for(int i=0;i<arr.length;i++){
//             for(int j=0;j<arr[0].length;j++){
//                 System.out.print(arr[i][j] + " ");
//             }
//             System.out.println();
//         }
//     }

//     public static void main(String args[]){
//         int arr[][] = {{2,3,7},{5,6,7}};
//         int rows = 2;int cols = 3;
//         printmatrix(arr);

//         //new matrix 
//         int transpose[][] = new int[cols][rows];

//         for(int i=0;i<arr.length;i++){
//             for(int j=0;j<arr[0].length;j++){
//                 transpose[j][i] = arr[i][j];
//             }
//         }
//         System.out.println("the transposed matrix is : ");
//         // printing new matrix
//         printmatrix(transpose);



//     }
// }


// LEETCODE (26) =>duplicates members in array
// class Solution {
//     public int removeDuplicates(int[] nums) {
        
//         if(nums.length == 0){
//             return 0;
//         }

//         int k =1;
//         for(int i=1;i<nums.length;i++){

//             if(nums[i] != nums[k-1]){
//                 nums[k] = nums[i];
//                 k++;
//             }
//         }
//         return k;
        
//     }
// }










