// import java.util.HashMap;
// import java.util.*;

// public class hashmap {
    
//     public static void main(String args[]){

//         HashMap <String,Integer> map = new HashMap<>();

//         //adding elements
        
//         map.put("usa",50);
//         map.put("india",150);
//         map.put("china",130);
//         map.put("pakistan",40);

//         //updating the value of any key
//         map.put("china",140);

//         //searching elements for existing elements

//         if(map.containsKey("usa")){
//             System.out.println("map contains the key usa");
//         }else{
//             System.out.println("map doesn't contains the key usa");
//         }

//         //searching elements for non - existing elements
//         if(map.containsKey("indonesia")){
//             System.out.println("map contains the key indonesia");
//         }else{
//             System.out.println("map doesn't contains the key indonesia");
//         }

//         //for acessing the values of given key word
//         System.out.println(map.get("china"));
//         System.out.println(map.get("indonesia"));


//         //case - 1
//         int arr[] = {23,45,6,78,56};
//         for(int i=0;i<5;i++){
//             System.out.println(arr[i] + " ");
//         }

//         System.out.println();

//         //case - 2

//         for(int val:arr){
//             System.out.println(val + " ");
//         }

//         //for printing the both key and values individually

//         for(Map.Entry <String,Integer> e : map.entrySet()){
//             System.out.print(e.getKey() +  " ");
//             System.out.print(e.getValue() + " ");
//         }
//         System.out.println();

//         //only for printing the keys
//         Set <String > Keys = map.keySet();
//         for(String key : Keys){
//             System.out.print(key + " " + map.get(key));

//         }
//         map.remove("china");

//         System.out.println(map);




//     }
// }



//import java.util.*;

// public class hashmap1 {
//     static class HashMap<K,V>{
//         private class Node{

//             K key;
//             V value;

//             public Node(K key,V value){
//                 this.key = key;
//                 this.value = value;

//             }

//         }

//         private int n;//nodes 
//         private int N;//buckets
//         private LinkedList<Node> buckets[];

//         private HashMap(){
//             this.N =  4;
//             this.buckets = new LinkedList[4];

//             for(int i=0;i<4;i++){
//                 buckets[i] = new LinkedList<>();
//             }
//         }

//         public int hashfuntion(K key){
//             // when we divide any number with some value the remaider
//             //  is in between 0 to N-1
//             int bi = key.hashCode();
//             return Math.abs(bi) % N;
//         }

//         public int searchInll(K key,int bi){

//             LinkedList<Node> ll = buckets[bi];

//             for(int i=0;i<ll.size();i++){
//                 if(ll.get(i).key == key){
//                     return i;
//                 }
//             }
//             return -1;

//         }

//         public void rehash(){
//             LinkedList <Node> oldbuckets[] = buckets;
//             buckets = new LinkedList[N*2];

//             for(int i =0;i<N*2;i++){
//                 buckets[i] = new LinkedList<>();
//             }

//             for(int i=0;i<oldbuckets.length;i++){
//                 LinkedList<Node> ll = oldbuckets[i];
//                 for(int j=0;j<ll.size();j++){
//                     Node node = ll.get(j);
//                     put(node.key,node.value);
//                 }
//             }
            
//         }

//         private void put(K key,V value){

//             int bi = hashfuntion(key);         //bucket index
//             int di = searchInll(key,bi);         //data index

//             if(di == -1){
//                 //add
//                 buckets[bi].add(new Node(key,value));
//                 n++;
//             }else{
//                 Node node = buckets[bi].get(di);
//                 node.value = value;
//             }

//             double lambda = (double)n/N;
//             if(lambda > 2.0){
//                 rehash();
//             }



//         }
//         public boolean containsKey(K key){
//             int bi = hashfuntion(key);         //bucket index
//             int di = searchInll(key,bi);         //data index

//             if(di == -1){
//                 //if key doesn't exist
//                 return false;
//             }else{
//                 return true;
//             }

//         }
//         public V remove(K key){
//             int bi = hashfuntion(key);         //bucket index
//             int di = searchInll(key,bi);         //data index

//             if(di == -1){
//                 return null;
//             }else{
//                 Node node = buckets[bi].get(di);
//                 n--;
//                 return node.value;
//             }
//         }
//         public V get(K key){
//             int bi = hashfuntion(key);         //bucket index
//             int di = searchInll(key,bi);         //data index

//             if(di == -1){
//                 //key doesn't exist
//                 return null;
//             }else{
//                 //key exist 
//                 Node node = buckets[bi].get(di);
//                 return node.value; 
//             }
//         }
//         public ArrayList<K> keySet(){
//             ArrayList<K> keys = new ArrayList<>();

//             for(int i=0;i<buckets.length;i++){
//                 LinkedList<Node> ll = buckets[i];

//                 for(int j=0;j<ll.size();j++){
//                     Node node = ll.get(i);
//                     keys.add(node.key);
//                 }
//             }
//             return keys;
//         }
//         public boolean isEmpty(){
//             return n==0;
//         }
        

//     }
//     public static void main(String args[]){

//         HashMap<String ,Integer> map = new HashMap<>();

//         map.put("india",90);
//         map.put("china",80);
//         map.put("pakistan",50);

//         ArrayList<String> keys = map.keySet();

//         for(int i=0;i<keys.size();i++){
//                 System.out.println(keys.get(i) +  " " + map.get(keys.get(i)));

//         }

//     }

// }




//                 //  QUESTION -> 1
// /*import java.util.*;

// public class hashmap2 {
    
//     public static void majorityElement(int arr[]){

//         HashMap <Integer,Integer> map = new HashMap<>();
//         int n = arr.length;
//         for(int i=0;i<n;i++){
//             if(map.containsKey(arr[i])){

//                 map.put(arr[i],map.get(arr[i])+1);
//             }else{

//                map.put(arr[i],1);
//             }
//         }

//         for(int keys:map.keySet()){
//             if(map.get(keys) > n/3){
//                 System.out.println(keys);
//             }
//         }

//     }
//     public static void main(String args[]){
//         int arr[] = {1,2,3,5,1,3,1,5,1};

//         majorityElement(arr);
//     }
// }*/


//                     // QUESTION -> 2
// /*import java.util.*;

// public class hashmap2{

//     public static int union(int arr1[],int arr2[]){
//         HashSet <Integer> set = new HashSet<>();
//         for(int i=0;i<arr1.length;i++){
//             set.add(arr1[i]);
//         }

//         for(int i=0;i<arr2.length;i++){
//             set.add(arr2[i]);
//         }
//         return set.size();
//     }
//     public static void main(String args[]){

//         int arr1[] = {7,9,3};
//         int arr2[] = {6,3,9,2,9,4};

//         int n = union(arr1, arr2);
        
//         System.out.println(n);
//     }
// }*/



//                     //QUESTION --> 3

// /*import java.util.*;

// public class hashmap2{

//     public static  int intersection(int arr1[],int arr2[]){

//         HashSet <Integer> set = new HashSet<>(); 
//         for(int i=0;i<arr1.length;i++){
//             set.add(arr1[i]);
//         }
//         int count = 0;
//         for(int i=0;i<arr2.length;i++){
//             if(set.contains(arr2[i])){
//                 count++;
//                 set.remove(arr2[i]);
//             }

//         }
//         return count;
//     }
//     public static void main(String args[]){
//         int arr1[] = {2,3,9};
//         int arr2[] = {1,2,3,7,4,2};

//         System.out.println(intersection(arr1, arr2));
        
//     }
// }*/

// /*import java.util.*;

// public class hashmap2{


//     public static String starttick(HashMap <String ,String > tickets){

//         HashMap <String ,String > revtickets = new HashMap<>();

//         for(String key:tickets.keySet()){
//             revtickets.put(tickets.get(key),key);

//         }

//         for(String key:tickets.keySet()){
//             if(!revtickets.containsKey(key)){
//                 return key;
//             }
//         }
//         return null;
//     }
//     public static void main(String args[]){

//         HashMap <String ,String > tickets = new HashMap <>();
//         tickets.put("chennai","benguluru");
//         tickets.put("mumbai","delhi");
//         tickets.put("goa","chennai");
//         tickets.put("delhi","goa");

//         String start = starttick(tickets);
         
//         while(tickets.containsKey(start)){
//             System.out.println(start);
//             start = tickets.get(start);
//         }
//         System.out.println(start);
        
//     }
// }*/



// import java.util.*;

// public class hashmap2{

//     public static void main(String args[]){
//         int arr[] = {10,2,-2,-20,10};

//         int k=-10;
//         HashMap <Integer,Integer> map = new HashMap<>();

//         map.put(0,1);
//         int ans=0;
//         int sum=0;

//         for(int j=0;j<arr.length;j++){
//             sum += arr[j];

//             if(map.containsKey(sum - k)){
//                 ans += map.get(sum-k); 
//             }

//             if(map.containsKey(sum)){
//                 map.put(sum,map.get(sum)+1);
//             }else{
//                 map.put(sum,1);
//             }
//         }
//         System.out.println(ans);
//     }
// }






































