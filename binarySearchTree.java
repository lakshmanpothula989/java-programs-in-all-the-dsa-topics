// a BinarySearchTree is also a binaryTree 
// means all the properties of binaryTree is also 
// applicable for BinarySearchTree

// it is used for reducing time complexity from O(n) to O(H) or O(logn)

// additionally leftSubTree nodes < root
// rightSubTree nodes > root 
// leftSubTree and rightSubTree are also BST with no duplicates


// note : on traversing through inorder in BST we get sorted array


// BST makes efficient 
// just like in binary trees we solve most of the problems using recursion
// and finding the base cases for subtrees


// public class binarySearchTree {

//     static class Node {
//         int data;
//         Node left;
//         Node right;

//         Node(int data){
//             this.data = data;
//             this.left  = null;
//             this.right = null;
//         }
//     }
//     public static Node insert(Node root,int val){

//         if(root == null){
//             root = new Node(val);
//             return root;
//         }

//         // if greater than root
//         if(root.data > val){
//             root.left = insert(root.left, val);
//         }else {
//             root.right = insert(root.right, val);
//         }

//         return root;
//     }

//     // for checking the creation of BST
//     public static void inOrder(Node root){
//         if(root == null){
            
//             return;
//         }
//         inOrder(root.left);
//         System.out.print(root.data +" ");
//         inOrder(root.right);
        
//     }
   

//     public static void main(String args[]){
//         int values[] = {5,1,3,4,2,7};
//         Node root = null;

//         for(int i = 0;i<values.length;i++){
//            root =  insert(root, values[i]);  // important
//         }

//         inOrder(root);
//         System.out.println();
//     }
// }



// searching a key element
// time complexity   O(H) = best case (if interviewer asked) H = height of BST 
//                   O(logn) = average case
//                   O(n) = for skewed trees


// public class binarySearchTree {

//     static class Node {
//         int data;
//         Node left;
//         Node right;

//         Node(int data){
//             this.data = data;
//             this.left  = null;
//             this.right = null;
//         }
//     }
//     public static Node insert(Node root,int val){

//         if(root == null){
//             root = new Node(val);
//             return root;
//         }

//         // if greater than root
//         if(root.data > val){
//             root.left = insert(root.left, val);
//         }else {
//             root.right = insert(root.right, val);
//         }

//         return root;
//     }

//     // for checking the creation of BST
//     public static void inOrder(Node root){
//         if(root == null){
            
//             return;
//         }
//         inOrder(root.left);
//         System.out.print(root.data +" ");
//         inOrder(root.right);
        
//     }
//     public static boolean search(Node root,int key){
//         if(root == null){
//             return false;
//         }

//         if(root.data == key){
//             return true;
//         }
//          if(key >root.data){
//             return search(root.right, key);
//         }else {
//             return search(root.left, key);
//         }

        
//     }

   

//     public static void main(String args[]){
//         int values[] = {5,1,3,4,2,7};
//         Node root = null;

//         for(int i = 0;i<values.length;i++){
//            root =  insert(root, values[i]);  // important
//         }

//         inOrder(root);
//         System.out.println();

//         if(search(root, 4)){
//             System.out.print("found");
//         }else{
//             System.out.print("not found");
//         }
//     }
// }


// for deletion and print in range problems
// import java.util.*;
// public class binarySearchTree{
//     static class Node{
//         int data;
//         Node left;
//         Node right;

//         Node(int data){
//             this.data = data;
//             this.left = null;
//             this.right = null;
//         }
//     }

//     public static Node insert(Node root,int val){
//         Node newNode = new Node(val);
//         if(root == null){
//             root = newNode;
//             return root;
//         }

//         if(root.data > val){
//             root.left = insert(root.left, val);
//         }else{
//             root.right = insert(root.right, val);
//         }

//         return root;

//     }
//     public static void inOrder(Node root){
//         if(root == null){
//             return;
//         }
//         inOrder(root.left);
//         System.out.print(root.data + " ");
//         inOrder(root.right);

//     }

//     public static Node delete(Node root,int val){

       

//         if(root.data > val){
//             root.left = delete(root.left, val);
//         }else if(root.data < val){
//             root.right = delete(root.right, val);
//         }else{

//             // case -1 = deletion of leaf Node (no children)
//             if(root.left == null && root.right == null){
//                 return null;
//             }

//             // case - 2 = deletion of one child either left or right
//             if(root.left == null){
//                 return root.right;
//             }else if(root.right == null){
//                 return root.left;
//             }else{

//             // case - 3 = deletion of root containing both children
            
//             Node IS  = findInOrderSuccesor(root.right);
//             root.data = IS.data;
//             root.right = delete(root.right, IS.data);
            
//             }
//         }
//         return root;
//     }
//     public static Node findInOrderSuccesor(Node root){

//         while(root.left != null){
//             root = root.left;
//         }
//         return root;

//     }

//     public static void printInRange(Node root,int k1,int k2){
//         if(root == null){
//             return ;
//         }
//         if(root.data >= k1 && root.data <= k2){
//             printInRange(root.left, k1, k2);
//             System.out.print(root.data + " ");
//             printInRange(root.right, k1, k2);
//         }else if(root.data < k1){
//             // go for right subtree
//             printInRange(root.right, k1, k2);
//         }else{
//             // go for left subtree
//             printInRange(root.left, k1, k2);
//         }
//     }

//     // this funtion is used to print the path of each leaf Node

//     public static void printPath(ArrayList<Integer> path){
//         for(int i=0;i<path.size();i++){
//             System.out.print(path.get(i)+"->");
//         }
//         System.out.println("NULL");
//     }

//     public static void printRoot2Leaf(Node root,ArrayList<Integer> path){
//         if(root == null){
//             return;
//         }
//         path.add(root.data);
//         if(root.left == null && root.right == null){
//             printPath(path);
//         }
//         printRoot2Leaf(root.left, path);
//         printRoot2Leaf(root.right, path);

//         path.remove(path.size()-1);

//     }

//     // to check whether the given BST is valid or not 

//     public static boolean isValidBST(Node root,Node min,Node max){
//         if(root == null){
//             return true;
//         }
//         if(min != null && root.data <= min.data){
//             return false;
//         }else if(max != null && root.data >= max.data){
//             return false;
//         }

//         return isValidBST(root.left, min, root) 
//                 && isValidBST(root.right, root, max);
//     }
     

//     public static void main(String args[]){

//         int values[] = {8,5,3,1,4,6,10,11,14};
        
//         Node root = null;

//         for(int i=0;i<values.length;i++){
//             root = insert(root, values[i]);
//         }

//         inOrder(root);

//         // root = delete(root, 1);
//         // System.out.println();

//         // inOrder(root);
//         // System.out.println();

//         // printInRange(root, 2, 7);

//         // System.out.println();
//         // printRoot2Leaf(root, new ArrayList<>());

//         //int values[] = {1,1,1};
//         System.out.println();
//         System.out.print(isValidBST(root, null, null));

//     }
// }




// mirroring of a BST after this the final result is not a BST
// import java.util.*;

// public class binarySearchTree {
//     static class Node {
//         int data;
//         Node left;
//         Node right;

//         Node(int data){
//             this.data = data;
//             this.left  = null;
//             this.right = null;
//         }
//     }

//     public static Node createMirror(Node root){
//         if(root == null){
//             return null;
//         }

//         Node leftMirror = createMirror(root.left);
//         Node rightMirror = createMirror(root.right);

//         root.left = rightMirror;
//         root.right = leftMirror;

//         return root;

//     }
//     public static void preOrderTraversal(Node root){
//         if(root == null){
           
//             return;
//         }
//         System.out.print(root.data+" ");
        

//         preOrderTraversal(root.left);
//         preOrderTraversal(root.right);
        
//     }


  
//     public static void main(String args[]){

//         //               8               
//         //             /   \
//         //            5     10
//         //           / \     \
//         //          3   6    11
//         // 


//         //               8               
//         //             /   \
//         //            10    5
//         //           /     / \
//         //          11    6   3
//         // 

        
//         Node root = new Node(8);
//         root.left = new Node(5);
//         root.right = new Node(10);
//         root.left.left = new Node(3);
//         root.left.right = new Node(6);
//         root.right.right = new Node(11);

//         createMirror(root);
//         preOrderTraversal(root);
        
       

//     }
// }

// converting the sorted array to balanced BST
// balanced bst means creating with minimum height
// import java.util.*;  // time complexity = O(n)

// public class binarySearchTree {
//     static class Node {
//         int data;
//         Node left;
//         Node right;

//         Node(int data){
//             this.data = data;
//             this.left  = null;
//             this.right = null;
//         }
//     }

//     public static Node balancedBST(int values[],int start ,int end){
//         if(start > end){
//             return null;
//         }
//         int mid = start+(end - start)/2;
//         Node root = new Node(values[mid]);

//         root.left = balancedBST(values, start, mid-1);
//         root.right = balancedBST(values, mid+1, end);

//         return root;
//     }

//     public static void inOrder(Node root){
//         if(root == null){
//             return;
//         }

//         inOrder(root.left);
//         System.out.print(root.data+" ");
//         inOrder(root.right);
//     }

//     public static void main(String args[]){

//         int values[] = {3,5,6,8,10,11,12};

//         Node root = balancedBST(values, 0, values.length-1);
//         inOrder(root);
//     }
// }




// for converting BST to balanced BST
// we use two steps 1. find inorder sequence and add it to arraylist
// then use implementation of converting sorted array to balanced BST
// balanced BST : having height lower than normal BST

 
// import java.util.*;  // time complexity = O(n)

// public class binarySearchTree {
//     static class Node {
//         int data;
//         Node left;
//         Node right;

//         Node(int data){
//             this.data = data;
//             this.left  = null;
//             this.right = null;
//         }
//     }

//     public static void inOrder(Node root,ArrayList<Integer> list){
//         if(root == null){
//             return;
//         }

//         inOrder(root.left,list);
//         list.add(root.data);
//         inOrder(root.right,list);
//     }


//     public static Node createBST(ArrayList<Integer> list,int start ,int end){
//         if(start > end){
//             return null;
//         }
//         int mid = start+(end - start)/2;
//         Node root = new Node(list.get(mid));

//         root.left = createBST(list, start, mid-1);
//         root.right = createBST(list, mid+1, end);

//         return root;
//     }

//     public static Node balancedBST(Node root){
//         // elements are sorted
//         ArrayList<Integer> list = new ArrayList<>();
//         inOrder(root, list);

//         // sorted to BST
//         root = createBST(list, 0, list.size()-1);

//         return root;

//     }

//     public static void preOrder(Node root){
//         if (root == null){
//             return ;
//         }
//         System.out.print(root.data + " ");
//         preOrder(root.left);
//         preOrder(root.right);
//     }

    
//     public static void main(String args[]){


//         Node root = new Node(8);
//         root.left = new Node(6);
//         root.right = new Node(10);
//         root.left.left = new Node(5);
//         root.left.left.left = new Node(3);
//         root.right.right = new Node(11);
//         root.right.right.right = new Node(12);

//         root = balancedBST(root);
//         preOrder(root);

       
        
//     }
// }



// it is about finding and return the size of largest BST in a BST

// import java.util.*;  
// public class binarySearchTree {
//     static class Node {
//         int data;
//         Node left;
//         Node right;

//         Node(int data){
//             this.data = data;
//             this.left  = null;
//             this.right = null;
//         }
//     }
//     public static int maxBST = 0;

//     static class Info{
//         boolean isBST;
//         int size;
//         int min;
//         int max;

//         Info(boolean isBST,int size,int min,int max){
//             this.isBST = isBST;
//             this.size = size;
//             this.min = min;
//             this.max = max;
//         }
//     }

//     public static Info largestBST(Node root){

//         if(root == null){
//             return new Info(true, 0, Integer.MAX_VALUE, Integer.MIN_VALUE);
//         }

//         Info leftBst = largestBST(root.left);
//         Info rightBst = largestBST(root.right);
//         int size = leftBst.size + rightBst.size + 1;
//         int min = Math.min(root.data, Math.min(leftBst.min, rightBst.min));
//         int max = Math.max(root.data, Math.max(leftBst.max, rightBst.max));

//         if(root.data < leftBst.max || root.data > rightBst.min){

//             return new Info(false, size, min, max);
//         }

//         if(leftBst.isBST && rightBst.isBST){
//             maxBST = Math.max(maxBST, size);
//             return new Info(true, size, min, max);
//         }

//         return new Info(false, size, min, max);
      
//     }


    
//     public static void main(String args[]){


//         Node root = new Node(50);
//         root.left = new Node(30);
//         root.left.left = new Node(5);
//         root.left.right = new Node(20);

//         root.right = new Node(60);
//         root.right.left = new Node(45);
//         root.right.right = new Node(70);
//         root.right.right.left = new Node(65);
//         root.right.right.right = new Node(80);

        
//         Info info = largestBST(root);
//         System.out.println(maxBST+ " ");
       
        
//     }
// }




// Merging two BST 
// 1. take the sorted array of two BST's using inorder traversal
// 2. combine them as single sorted array
// 3. then create the corresponding BST 



import java.util.*;  
public class binarySearchTree {
    static class Node {
        int data;
        Node left;
        Node right;

        Node(int data){
            this.data = data;
            this.left  = null;
            this.right = null;
        }
    }
    public static void Inorder(ArrayList<Integer> arr,Node root){
        if(root == null){
            return;
        }
        Inorder(arr, root.left);
        arr.add(root.data);
        Inorder(arr, root.right);

    }

    public static Node createBST(ArrayList<Integer> arr,int start,int end){

        if(start > end){
            return null;
        }
        int mid = (start+end)/2;
        Node root = new Node(arr.get(mid));

        root.left = createBST(arr, start, mid-1);
        root.right = createBST(arr, mid+1, end);
        return root;
    }

    public static Node mergedBST(Node root1,Node root2){
        ArrayList<Integer> arr1 = new ArrayList<>();
        Inorder(arr1,root1);


        ArrayList<Integer> arr2 = new ArrayList<>();
        Inorder(arr2,root2);

        ArrayList<Integer> finalList = new ArrayList<>();
        int i=0;int j = 0;
        while(i<arr1.size() && j < arr2.size()){
            if(arr1.get(i) <= arr2.get(j)){
                finalList.add(arr1.get(i));
                i++;
            }else{
                finalList.add(arr2.get(j));
                j++;
            }

        }
        while(i<arr1.size()){
            finalList.add(arr1.get(i));
            i++;
        }

        while(j<arr2.size()){
            finalList.add(arr2.get(j));
            j++;
        }

        // converting to BST

        return createBST(finalList, 0, finalList.size()-1);


    }

    public static void preorder(Node root){
        if(root == null){
            return;
        }

        System.out.print(root.data + " ");
        preorder(root.left);
        preorder(root.right);
    }
    
    
    public static void main(String args[]){

        //        BST1 
        //          2
        //         / \     if it is n
        //        1   4
        Node root1 = new Node(2);
        root1.left = new Node(1);
        root1.right = new Node(4);


        //        BST2 
        //          9
        //         / \      if it is m
        //        3   12
        Node root2 = new Node(9);
        root2.right = new Node(12);
        root2.left = new Node(3);

       // merged BST 
       //            3
       //          /   \
       //         1     9
       //          \   / \ 
       //           2 4  12
       
       // time complexity = O(n+m)

       Node root = mergedBST(root1, root2);
       preorder(root);
        
    }
}


















