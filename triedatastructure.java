// import java.util.*;
// public class triedatastructure{
//     static class Node{
//         Node children[];
//         boolean eow;
        
//         Node(){
//             children =  new Node[26];
//             for(int i=0;i<26;i++){
//                 children[i] = null;
//             }
//             eow = false;
//         }
//     }
//     static Node root = new Node();

//     public static void insert(String word){
//         Node curr = root;

//         for(int i=0;i<word.length();i++){
//             int idx = word.charAt(i) - 'a';
//             if(curr.children[idx] == null){
//                 curr.children[idx] = new Node();
//             }
//             if(i==word.length()-1){
//                 curr.children[idx].eow = true;
//             }
//             curr = curr.children[idx];
//         }
        
//     }
//     public static boolean search(String key){
//         Node curr = root;
//         for(int i=0;i<key.length();i++){

//             int idx = key.charAt(i) - 'a';
            
//             if(curr.children[idx] == null){
//                 return false;
//             }
//             if(i==key.length()-1 && curr.children[idx].eow == false){
//                 return false;
//             }
//             curr = curr.children[idx];

//         }
//         return true;
//     }
    
//     public static void main(String args[]){
//         String words[] = {"a","any","their","there","the"};

//         for(int i=0;i<words.length;i++){
//             insert(words[i]);
//         }
//         for(int i=0;i<words.length;i++){
//             System.out.println(words[i]);
//         }
//         System.out.println(search("any"));
//         System.out.println(search("a"));
//         System.out.println(search("there"));
//         System.out.println(search("host"));
        
//     }

    
// }


//public class triedatastructure1 {
//     static class Node{
//         Node children[];
//         boolean eow;

        
//         Node(){
//             children = new Node[26];
//             for(int i=0;i<26;i++){
//                 children[i] = null;
                
//             }
//             eow = false;
//         }
//     }
//     static Node root = new Node ();

//     public static void insert(String word){
//         Node curr = root;
//         for(int i=0;i<word.length();i++){
//             int idx = word.charAt(i) - 'a';

//             if(curr.children[idx] == null){
//                 curr.children[idx] = new Node();
//             }
//             if(i== word.length()-1){
//                 curr.children[idx].eow = true;
//             }
//             curr = curr.children[idx];
//         }

//     }
//     public static boolean search(String key){
//             Node curr = root;
//             for(int i=0;i<key.length();i++){
//                 int idx = key.charAt(i)-'a';

//                 if(curr.children[idx] == null){
//                     return false;
//                 }
//                 if(i== key.length()-1 && curr.children[idx].eow == false){
//                     return false;
//                 }
//                 curr = curr.children[idx];
                
//             }
//             return true;
            

//     }
//     public static boolean wordBreak(String key){
//         if(key.length() == 0){
//             return true;
//         }
//         for(int i=1;i<=key.length();i++){
            
//             String firstpart = key.substring(0,i);
//             String secondpart = key.substring(i);

//             if(search(firstpart) && wordBreak(secondpart)){
//                 return true;
//             }
            
//         }
//         return false;

//     }
//     public static void main(String args[]){

//         String words[] = {"i","like","samsung","sam","mobile"};
//         for(int i=0;i<words.length;i++){
//             insert(words[i]);
//         }
//         System.out.println(search("like"));
//         System.out.println(wordBreak("ilikemobil"));

//     }
// }


//public class triedatastructure2 {
//     static class Node{
//         Node children[];
//         boolean eow; 

        
//         Node(){
//             children = new Node[26];
//             for(int i=0;i<26;i++){
//                 children[i] = null;
                
//             }
//             eow = false;
//         }
//     }
//     static Node root = new Node ();

//     public static void insert(String word){
//         Node curr = root;
//         for(int i=0;i<word.length();i++){
//             int idx = word.charAt(i) - 'a';

//             if(curr.children[idx] == null){
//                 curr.children[idx] = new Node();
//             }
//             if(i== word.length()-1){
//                 curr.children[idx].eow = true;
//             }
//             curr = curr.children[idx];
//         }

//     }
//     public static boolean search(String key){
//             Node curr = root;
//             for(int i=0;i<key.length();i++){
//                 int idx = key.charAt(i)-'a';

//                 if(curr.children[idx] == null){
//                     return false;
//                 }
//                 if(i== key.length()-1 && curr.children[idx].eow == false){
//                     return false;
//                 }
//                 curr = curr.children[idx];
                
//             }
//             return true;
            

//     }
//     public static boolean prefix(String key){
//         Node curr = root;
//         for(int i=0;i<key.length();i++){
//             int idx =  key.charAt(i) - 'a';

//             if(curr.children[idx] == null){
//                 return false;
//             }
//             curr  = curr.children[idx];
//         }
//         return true;

//     }
    
    
//     public static void main(String args[]){

//         String words[] = {"i","like","samsung","sam","mobile"};
//         for(int i=0;i<words.length;i++){
//             insert(words[i]);
//         }
//         System.out.println(prefix("like"));
        

//     }
// }


//public class triedatastructure3 {
//     static class Node{
//         Node children[];
//         boolean eow; 

        
//         Node(){
//             children = new Node[26];
//             for(int i=0;i<26;i++){
//                 children[i] = null;
                
//             }
//             eow = false;
//         }
//     }
//     static Node root = new Node ();

//     public static void insert(String word){
//         Node curr = root;
//         for(int i=0;i<word.length();i++){
//             int idx = word.charAt(i) - 'a';

//             if(curr.children[idx] == null){
//                 curr.children[idx] = new Node();
//             }
//             if(i== word.length()-1){
//                 curr.children[idx].eow = true;
//             }
//             curr = curr.children[idx];
//         }

//     }
//     public static boolean search(String key){
//             Node curr = root;
//             for(int i=0;i<key.length();i++){
//                 int idx = key.charAt(i)-'a';

//                 if(curr.children[idx] == null){
//                     return false;
//                 }
//                 if(i== key.length()-1 && curr.children[idx].eow == false){
//                     return false;
//                 }
//                 curr = curr.children[idx];
                
//             }
//             return true;
            

//     }
//     public static int countNodes(Node root){

//         int count = 0;

//         for(int i=0;i<26;i++){
//             if(root.children[i] != null){
//                 count += countNodes(root.children[i]);
//             }
//         }
//         return count+1;
//     }
    
    
    
//     public static void main(String args[]){

//         String str = "apple";

//         for(int i=0;i<str.length();i++){
//             String suffix = str.substring(i);
//             insert(suffix);
//         }
//         System.out.println(countNodes(root));
        

//     }
// }


// public class triedatastructure4 {
//     static class Node{
//         Node children[];
//         boolean eow; 

        
//         Node(){
//             children = new Node[26];
//             for(int i=0;i<26;i++){
//                 children[i] = null;
                
//             }
//             eow = false;
//         }
//     }
//     static Node root = new Node ();

//     public static void insert(String word){
//         Node curr = root;
//         for(int i=0;i<word.length();i++){
//             int idx = word.charAt(i) - 'a';

//             if(curr.children[idx] == null){
//                 curr.children[idx] = new Node();
//             }
//             if(i== word.length()-1){
//                 curr.children[idx].eow = true;
//             }
//             curr = curr.children[idx];
//         }

//     }
//     public static boolean search(String key){
//             Node curr = root;
//             for(int i=0;i<key.length();i++){
//                 int idx = key.charAt(i)-'a';

//                 if(curr.children[idx] == null){
//                     return false;
//                 }
//                 if(i== key.length()-1 && curr.children[idx].eow == false){
//                     return false;
//                 }
//                 curr = curr.children[idx];
                
//             }
//             return true;
            

//     }
//     static String ans = "";
//     public static void longestWord(Node root,StringBuilder temp){
//         if(root == null){
//             return;
//         }
        

//         for(int i=0;i<26;i++){

//             if(root.children[i] != null && root.children[i].eow == true){

//                 temp.append((char)(i+'a'));
//                 if(temp.length()>ans.length()){
//                     ans=temp.toString();
//                 }
//                 longestWord(root.children[i], temp);

//                 temp.deleteCharAt(temp.length()-1);

//             }
            
//         }

//     }
    
    
//     public static void main(String args[]){

//        String words[] = {"a","ap","app","appl","apple","apply","banana"};

//        for(int i=0;i<words.length;i++){
//             insert(words[i]);
//        }

//        longestWord(root, new StringBuilder(""));

//        System.out.println(ans);


//     }   
// }
























