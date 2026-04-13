// import java.util.*;
// public class sum1 {

//     public static void update(int marks[]){

//         for(int i=0;i<3;i++){
//             marks[i] = marks[i]+1;
//         }
//     }

// Array act as (call by reference) means it changes its value in main
// funtion after changing its number on another funtion
    
//     public static void main(String args[]){
         
//         int marks[] = {97,98,95};
//         update(marks);
        
//         for(int i=0;i<3;i++){
//             System.out.println(marks[i]);
//         }

//     }
// }







// import java.util.*;
// public class sum1 {

//     public static void update(int marks[],int unchangable){
//         unchangable =10;
//         for(int i=0;i<3;i++){
//             marks[i] = marks[i]+1;
//         }
//     }
// // Array act as (call by value) means it doesn't changes its value in main
// // funtion after changing its number on another funtion
    
//     public static void main(String args[]){
        
//         int unchangable = 5;
//         int marks[] = {97,98,95};
//         update(marks,unchangable);
        
//         for(int i=0;i<3;i++){
//             System.out.println(marks[i]);
//         }
//         System.out.println(unchangable);

//     }
// }









// import java.util.*;
// public class sum1 {
//     public static int linearSearch (int num[],int key){
//         for(int i=0;i<num.length;i++){
//             if(num[i] == key){
//                 return i;
//             }
//         }
//         return -1;

//     }

//     public static void main(String args[]){
//         int num[] = {1,3,2,5,12,24,56,43,21};
        
//         int index = linearSearch(num, 56);
//         if(index == -1){
//             System.out.println("element not found");
//         }else{
//             System.out.println("element found at index : "+index);
//         }
        
//     }
// }




// import java.util.*;
// public class sum1 {
//     public static int getlargest(int arr[]){
//         int largest = -1;  // or we can write 
//         // (int largest = Integer.MIN_VALUE;) this is for negative infinity

//         int smallest = Integer.MAX_VALUE;

//         for(int i=0;i<arr.length;i++){
//             if(arr[i]>largest){
//                 largest = arr[i];
                
//             }
//             if(smallest >arr[i]){
//                 smallest = arr[i];
//             }
            
//         }
//         System.out.println("largest value is : "+largest);
//         return smallest;
//     }

//     public static void main(String args[]){
//         int arr[] = {1,2,6,3,5};
        
//         int result = getlargest(arr);
//         System.out.println("smallest value is :"+result);


//     }
// }


// import java.util.*;
// public class sum1 {
    
//     public static int linearSearch(int arr[],int key){

//         int start =0 ;
//         int end = arr.length-1;

//         while(start <= end){
//             int mid = (start + end) / 2;

//             if(key == arr[mid]){
//                 return mid;
//             }
//             if(key > arr[mid]){
//                 start = mid+1;
//             }else{
//                 end = mid-1;
//             }

//         }
//         return -1;
        

//     }
        

//     public static void main(String args[]){
//         int arr[] = {2,4,6,7,11,12,16,19};
//         int key = 11;
   
//         System.out.println("the element found at index : "+linearSearch(arr, key));
//     }
// }



// import java.util.*;
// public class sum1 {
//     public static void revese(int arr[]){
//         int start = 0,end = arr.length-1;

//         while(start < end){
//             int temp = arr[start];
//             arr[start] = arr[end];
//             arr[end] = temp;

//             start++;end--;
//         }
//     }

        

//     public static void main(String args[]){
//         int arr[] = {2,3,5,6,11,12,15,17};
//         revese(arr);
//         System.out.println(Arrays.toString(arr));

//     }
// }



// import java.util.*;
// public class sum1 {
   
//     public static void printpairs(int arr[]){
//         int totalpairs =0;
//         for(int i=0;i<arr.length;i++){
//             int curr = arr[i];
//             for(int j =i+1;j<arr.length;j++){
//                 System.out.print("("+curr+","+arr[j]+") ");
//                 totalpairs++;
//             }
//             System.out.println();
//         }
//         System.out.println(totalpairs);

//     }
//     public static void main(String args[]){
//         int arr[] = {2,4,6};
//         printpairs(arr);

//     }
// }

// import java.util.*;
// public class sum1 {
   
//     public static void printSubArrays(int arr[]){
//         int sum = 0;
//         for(int i=0;i<arr.length;i++){
//             for(int j=i;j<arr.length;j++){
//                 for(int k=i;k<=j;k++){
//                     System.out.print(arr[k]+" ");
//                     sum = sum+arr[k];
//                 }
//                 System.out.println();
               
//             }
//             System.out.println();
            
//         }
//         System.out.println(sum);
//     }

    
//     public static void main(String args[]){
//         int arr[] = {2,4,6,7};
//         printSubArrays(arr);
   

//     }
// }



// import java.util.*;
// public class sum1 {
   
//     public static void printSubArraysSum(int arr[]){
        
//         int currNum = 0;
//         for(int i=0;i<arr.length;i++){
//             for(int j=i;j<arr.length;j++){
//                 int sum = 0;
//                 for(int k=i;k<=j;k++){
//                     sum = sum +arr[k];
                    
//                 }
//                 System.out.println(sum);
//                 if(currNum < sum){
//                     currNum = sum;
//                 }  
//             }    
            
//         }
//         System.out.println("max sum : "+currNum);
        
//     }

    
//     public static void main(String args[]){
//         int arr[] = {2,10};
//         printSubArraysSum(arr);
   

//     }
// }

// import java.util.*;
// public class sum1{

//     public static void maxSumOfSubArray(int arr[]){
        
//         int currsum = 0;
//         int maxsum = Integer.MIN_VALUE;

//         int prefix[] = new int[arr.length];
//         prefix[0] = arr[0];
//         for(int i=1;i<arr.length;i++){
//             prefix[i] = prefix[i-1] + arr[i];
//         }

//         for(int i=0;i<arr.length;i++){
//             int start = i;
//             for(int j=i;j<arr.length;j++){
//                 int end = j;
                
//                 currsum = start == 0? prefix[end]:prefix[end] - prefix[start-1];

//                 if(currsum > maxsum){
//                     maxsum = currsum;
//                 }
//             }
//         }
//         System.out.println(maxsum);
//     }
//     public static void main(String args[]){
//         int arr[] = {2,3,5,7,10};
//         maxSumOfSubArray(arr);
//     }

// }


// kadens algorithm

// import java.util.*;
// public class sum1{
//     public static int kadens(int arr[]){

//         int cs = 0;
//         int ms = Integer.MIN_VALUE;

//         for(int i=0;i<arr.length;i++){
//             cs = cs + arr[i];
//             if(cs < 0){
//                 cs = 0;
//             }
//             ms = Math.max(ms, cs);
//         }
//         return ms;
//     }

//     public static void main(String args[]){

//         int arr[] = {-2,-1,3,4,-1,6,7,-3};
//          int result = kadens(arr);
//         System.out.println("our max subArray sum is : "+result);
//     }
// }



// import java.util.*;
// public class sum1{
//     public static int trappingWater(int height[]){
//         int n = height.length;
//         //calculate left boundary - array
//         int left_bound[] = new int[height.length];
//         left_bound[0] = height[0];
//         for(int i=1;i<n;i++){
//             left_bound[i] = Math.max(left_bound[i-1], height[i]);
//         }

//         //calculate right boundary - array
//         int right_bound[] = new int[n];
//         right_bound[n-1] = height[n-1];
//         for(int i=n-2;i>=0;i--){
//             right_bound[i] = Math.max(right_bound[i+1],height[i]);
//         }

//         //loop
//         int trappingwater = 0;
//         for(int i=0;i<n;i++){
//             //calculate minimum of left and right boundary
//             int waterlevel = Math.min(left_bound[i],right_bound[i]);

//             //trappingwater = waterlevel - height
//             trappingwater += waterlevel-height[i];
//         }
        
//         return trappingwater;

//     }

//     public static void main(String args[]){
//         int height[] = {4,2,0,6,3,2,5};
//         System.out.println(trappingWater(height));

//     }
// }




// import java.util.*;
// public class sum1{
//     public static int buyAndSellStocks(int prices[]){
//        int buyprice  = Integer.MAX_VALUE;
//        int maxprofit = 0;

//        for(int i=0;i<prices.length;i++){
//             if(buyprice < prices[i]){
//                 int profit = prices[i] - buyprice;
//                 maxprofit = Math.max(maxprofit,profit);
//             }else{
//                 buyprice = prices[i];
//             }
//        }
//        return maxprofit;
//     }
//     public static void main(String args[]){
//         int prices[] = {7,1,5,3,6,4};
//         System.out.println(buyAndSellStocks(prices));

//     }
// }



// import java.util.*;
// public class sum1{
    
//     public static boolean repeatedValue(int arr[]){
//         //brute force - O(n^2)

//         for(int i=0;i<arr.length;i++){
//             for(int j=i+1;j<arr.length;j++){
//                 if(arr[i] == arr[j]){
//                     return true;
//                 }
//             }
//         }
//         return false;
//     }

//     public static void main(String args[]){
//         int arr[] = {1,4,5,6,7,8,3};
//         System.out.println(repeatedValue(arr));
//     }
// }




// import java.util.*;
// public class sum1{
    
//     public static boolean repeatedValue(int arr[]){
//         HashSet<Integer> set = new HashSet<>();
//         // best method - O(n)
//         for(int i=0;i<arr.length;i++){
//             if(set.contains(arr[i])){
//                 return true;
//             }else{
//                 set.add(arr[i]);
//             }
//         }
//         return false;
//     }

//     public static void main(String args[]){
//         int arr[] = {1,4,5,6,7,8,3,1};
//         System.out.println(repeatedValue(arr));
//     }
// }




// import java.util.*;
// public class sum1{
//     public static int search(int nums[],int target){

//         int min = minval(nums);
//         if(nums[min] <= target && target <= nums[nums.length-1]){
//             return binarySearch(nums, min, nums.length-1, target);
//         }else{
//             return binarySearch(nums, 0, min-1, target);
//         }
//     }

//     public static int binarySearch(int nums[],int start,int end,int target){

//         int s = start;
//         int e = end;

//         while(s<=e){
//             int mid = s+((e-s)/2);

//             if(nums[mid] == target){
//                 return mid;
//             }else if(nums[mid] > target){
//                 e = mid-1;
//             }else{
//                 s = mid+1;
//             }
//         }
//         return -1;

//     }
    
//     public static int minval(int nums[]){
//         int start = 0;
//         int end = nums.length-1;
//         while(start < end){
//             int mid = start + ((end - start)/2);
//             if(nums[mid]>nums[end]){
//                 start = mid+1;
//             }else{
//                 end = mid;
//             }
//         }
//         return start;
//     }

//     public static void main(String args[]){
//         int arr[] = {4,5,6,7,0,1,2};
//         int target = 4;

//         System.out.println(search(arr, target));
//     }
// }


// import java.util.*;

// public class sum1{

//     public static int profitReturn(int prices[]){

//         int buyPrice = Integer.MAX_VALUE;
//         int maxprofit = 0;
//         for(int i=0;i<prices.length;i++){
//             if(buyPrice < prices[i]){
//                 int profit = prices[i] - buyPrice;
//                 maxprofit = Math.max(maxprofit, profit);
//             }else{
//                 buyPrice = prices[i];
//             }
//         }
//         return maxprofit;
//     }
//     public static void main(String args[]){
//         int prices[] = {7, 6,4,3,1};

//         System.out.println(profitReturn(prices));
//     }
// }




// import java.util.*;

// public class sum1{

//     public static int trappedWater(int heights[]){
//         int n = heights.length;
//         //left boundary array
//         int left_bound[] = new int[n];
//         left_bound[0] = heights[0];
//         for(int i=1;i<n-1;i++){
//             left_bound[i] = Math.max(left_bound[i-1], heights[i]);
//         }
//         //right boundary array
//         int right_bound[] = new int[n];
//         right_bound[n-1] = heights[n-1];
//         for(int j = n-2;j>=0;j--){
//             right_bound[j] = Math.max(right_bound[j+1], heights[j]);
//         }

//         //loop
//         int trappingwater = 0;
//         for(int i = 0;i<n-1;i++){
//             int waterlevel = Math.min(left_bound[i], right_bound[i]);
//             //trapped water = waterlevel - height
//             trappingwater += waterlevel - heights[i];
//         }

//         return trappingwater;

   


//     }

//     public static void main(String args[]){
//        int heights[] = {4,2,0,3,2,5};

//        System.out.println(trappedWater(heights));

//     }
// }

