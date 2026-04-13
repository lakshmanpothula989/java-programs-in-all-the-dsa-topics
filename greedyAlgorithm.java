// greedy approach = it is the problem solving technique where we can make the 
// locally optimum choice at each stage and hope to acheive the global
// optimum 

// greedy  = someone who wants more money or things (selfish desire)
// example : Hiring process of every company

// mainly used for : 
// 1.min or max 
// 2. sorting 
// 3. no fixed rule 

// pros = simple and easy  ,  good enough TC
// cons = a lot of time , global optimum is not acheived


// maximum no of activities to be select if start time and end time are given
// import java.util.*;
// O(n)
// public class greedyAlgortihms {
    
//     public static void main(String args[]){
//         int start[] = {1,3,0,5,8,5};
//         int end[] = {2,4,6,7,9,9};
//         // at a time only one activity is performed
//         int maxAct = 0;
//         ArrayList<Integer> ans = new ArrayList<>();

//         // given ending array is sorted 
//         maxAct = 1;
//         ans.add(0);
//         int lastend = end[0];

//         for(int i=0;i<start.length;i++){
//             if(start[i]>=lastend){
//                 maxAct++;
//                 ans.add(i);
//                 lastend = end[i];
//             }
//         }

//         System.out.println("the maximum activities is : "+maxAct);
//         for(int i=0;i<ans.size();i++){
//             System.out.println("A"+ans.get(i)+" ");
//         }
//         System.out.println();
//     }
// }



// maximum no of activities to be select if start time and end time are given

// import java.util.*;
// // O(nlogn)   due to extra sorting funtion
// public class greedyAlgortihms {
    
//     public static void main(String args[]){
//         int start[] = {1,3,0,5,8,5};
//         int end[] = {2,4,6,7,9,9};

//         // given ending array is not sorted
//         // sorting
//         int activities[][] = new int[start.length][3];
//         for(int i=0;i<start.length;i++){
//             activities[i][0] =i;
//             activities[i][1] = start[i];
//             activities[i][2] = end[i];
//         }
//         // lambda funtion using to sort the column elements
//         // comparator is an interface for sorting java objects
//         Arrays.sort(activities,Comparator.comparingDouble(o -> o[2]));


//         // at a time only one activity is performed
//         int maxAct = 0;
//         ArrayList<Integer> ans = new ArrayList<>();

         
//         maxAct = 1;
//         ans.add(activities[0][0]);
//         int lastend = activities[0][2];

//         for(int i=0;i<start.length;i++){
//             if(activities[i][1]>=lastend){
//                 maxAct++;
//                 ans.add(activities[i][0]);
//                 lastend = activities[i][2];
//             }
//         }

//         System.out.println("the maximum activities is : "+maxAct);
//         for(int i=0;i<ans.size();i++){
//             System.out.println("A"+ans.get(i)+" ");
//         }
//         System.out.println();
//     }
// }


// fractional napsack is a problem where we have to assume that 
// we went to a market as a shopkeeper not a customar and we have fixed 
// amount weight of bag so that we have to fill 
// that bag such that add items cost must be maximum 
// for maximum pofit

// import java.util.*;

// public class greedyAlgorithms{

//     public static void main(String args[]){

//         int val[] = {60,100,120};
//         int weight[] = {10,20,30};
//         int W = 50;

//         double ratio[][] = new double[val.length][2];
//         for(int i=0;i<ratio.length;i++){
//             ratio[i][0] = i;
//             ratio[i][1] = val[i]/(double)weight[i]; 
//         }
//         int capacity = W;
//         // ascending order 
//         Arrays.sort(ratio,Comparator.comparingDouble(o -> o[1]));
//         // but we want it in decending order for max profit
//         int finalval = 0;
//         for(int i=ratio.length-1;i>=0;i--){

//             int idx  = (int)ratio[i][0];
//             if(capacity >= weight[idx]){
//                 finalval = finalval + val[idx];
//                 capacity = capacity - weight[idx];
//             }else{
//                 finalval += (ratio[i][1]*capacity);
//                 capacity = 0;
//                 break;
//             }
//         }

//         System.out.println("the finalvalue is = "+ finalval);


//     }
// }


// minimun absolute difference = 
// given a and b of equal length n.pair each element of a 
// with b such that sum of their absolute difference of all the pairs is minimum

// the best approach is greedy approach 

// import java.util.*;

// public class greedyAlgorithm{

//     public static void main(String args[]){

//         int A[] = {1,2,3};
//         int B[] = {2,3,1};
//         // greedy approach
//         Arrays.sort(A);
//         Arrays.sort(B);

//         int minDiff = 0;
//         for(int i=0;i<A.length;i++){
//             minDiff += Math.abs(A[i] - B[i]);
//         }

//         System.out.println("the minimum difference is : "+minDiff);


//     }

// }


// Max length of pairs = you are given n pairs of numbers. 
// In every pair,the first number is always smaller than second number. 
// A pair (c,d) can came after (a,b) only if b<c. 
// find longest chain which can be formed from given set of pairs

// we can use the same approach as we used in activity selection

// import java.util.Arrays;
// import java.util.Comparator;

// public class greedyAlgorithm{
//     public static void main(String args[]){

//         int chain[][] = {{5,24},{39,60},{5,28},{27,40},{50,90}};

//         Arrays.sort(chain,Comparator.comparingDouble(o -> o[1]));

//         int chainLen = 1;
//         int lastPairEnd = chain[0][1];

//         for(int i=1;i<chain.length;i++){
//             if(chain[i][0] > lastPairEnd){
//                 chainLen++;
//                 lastPairEnd = chain[i][1];
//             }
//         }

//         System.out.println("the length of chain : "+chainLen );
//     }
// }



// Indian coins problem

// import java.util.*;

// public class greedyAlgorithm{

//     public static void main(String args[]){

//         Integer coins[] = {1,2,5,10,20,50,100,500,2000};  
//         // instead of int for reverse order
//         int amount = 590;
//         Arrays.sort(coins,Comparator.reverseOrder());
//         int countCoins = 0;
//         ArrayList<Integer> ans = new ArrayList<>();

//         // greedy approach
//         for(int i=0;i<coins.length;i++){

//             if(coins[i]<=amount){
//                 // for more than one note
//                 while(coins[i]<=amount){
//                     amount -= coins[i];
//                     ans.add(coins[i]);
//                     countCoins++;
                    
//                 }

                
//             }
//         }
//         System.out.println(countCoins);
//         for(int i=0;i<ans.size();i++){
//             System.out.print(ans.get(i)+" ");
//         }
//         System.out.println();

//     }
// }



// job sequencing problems 
// here we also learn how to sort objects
// take lst colums as deadline date and profit

// import java.util.*;

// public class greedyAlgorithm{
//     static class job{
//         int id;
//         int deadline;
//         int profit;

//         public job(int i,int d,int p){

//             id = i;  //0(A),1(B),2(C)
//             deadline = d;
//             profit = p;
//         }
//     }

//     public static void main(String args[]){

//         int jobsdeadline[][] = {{4,20},{1,10},{1,40},{1,30}};

//         //jobs jobs[] = new jobs[jobsdeadline.length];
//         ArrayList<job> jobs = new ArrayList<>();

//         for(int i=0;i<jobsdeadline.length;i++){
//             jobs.add(new job(i,jobsdeadline[i][0],jobsdeadline[i][1]));
//         }

//         // for acending order sorting for profit
//         // Collections.sort(jobs,(a,b) -> a.profit-b.profit);

//         // instead of a and b we can write obj1 and obj2
//         // for decending order sorting for profit
//         // lambda funtion 
//         Collections.sort(jobs,(a,b) -> b.profit-a.profit);
       

//         ArrayList<Integer> seq = new ArrayList<>();

//         int time = 0;
//         for(int i=0;i<jobs.size();i++){

//             job curr = jobs.get(i);
//             if(curr.deadline > time){
//                 seq.add(curr.id);
//                 time++;
//             }
//         }

//         // print
//         System.out.println("max jobs : " + seq.size());

//         for(int i=0;i<seq.size();i++){
//             System.out.print(seq.get(i) + " "); // index based
//         }

//     }
// }



// chocola problem = very important

// import java.util.*;

// public class greedyAlgorithm{

//     public static void main(String args[]){

//         int n=4,m=6;
//         Integer costVer[]  = {2,1,3,1,4};
//         Integer costHor[] = {4,1,2};

//         Arrays.sort(costHor,Collections.reverseOrder());
//         Arrays.sort(costVer,Collections.reverseOrder());

//         int h = 0;      int v = 0;
//         int hp = 1;     int vp = 1;
//         int cost = 0;

//         while(v < costVer.length && h < costHor.length){

//             if(costVer[v] <= costHor[h]){  // horizontal cut
//                 cost += (costHor[h] * vp);
//                 hp++;
//                 h++;
//             }else{
//                 cost+= (costVer[v] * hp);
//                 vp++;
//                 v++;
//             }
//         }

//         while(h<costHor.length){   
//             cost += (costHor[h] * vp);
//             hp++;
//             h++;
//         }
//         while(v<costVer.length){
//             cost+= (costVer[v] * hp);
//             vp++;
//             v++;
//         }
        

//         System.out.println("minimum cost of cuts : "+cost);
//     }
// }


// LEETCODE PROBLEM = 409
// class Solution {
//     public int longestPalindrome(String s) {
        
//         int freq[] = new int[128];
//         for (char ch : s.toCharArray()) {
//             freq[ch]++;
//         }
        
//         boolean hasOdd = false;
//         int ans  = 0;
//         for(int count : freq){
//             ans += (count / 2)*2;
//             if(count %2 ==1){
//                 hasOdd = true;
//             }
//         }

//         return hasOdd ? ans+1 : ans;
//     }
// }







