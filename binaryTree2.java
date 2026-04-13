//for printing the Nodes based on given level 
// import java.util.*;

// public class binaryTree2 {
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
    

//     public static void KthLevel(Node root,int level,int k){
        
//         if(root == null){
//             return;
//         }
//         if(level == k){
//             System.out.print(root.data+" ");
//             return;
//         }

//         KthLevel(root.left,level+1, k);
//         KthLevel(root.right,level+1, k);
//     }
   
//     public static void main(String args[]){

//         Node root = new Node(1);
//         root.left = new Node(2);
//         root.right = new Node(3);
//         root.left.left = new Node(4);
//         root.left.right = new Node(5);
//         root.right.left = new Node(6);
//         root.right.right = new Node(7);


//         KthLevel(root,1, 3);
        

//     }
// }



// APPROACH = 1
// finding the ancestor of two nodes
// approach : firstly store the path of nodes in two different arraylist
// secondly compare the elements on both the arraylist using an iterator and
// pick the common element 



// import java.util.*;

// public class binaryTree2 {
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

//     public static boolean getPath(Node root,int n,ArrayList<Node> path){

//         if(root == null){
//             return false;
//         }
//         path.add(root);

//         if(root.data == n){
//             return true;   
//         }
//         if(getPath(root.left, n, path) || getPath(root.right, n, path)){
//             return true;
//         }


//         // very important point
//         path.remove(path.size()-1);
//         return false;
//     }

//     public static Node lca(Node root,int n1,int n2){
//         ArrayList<Node> path1 = new ArrayList<>();
//         ArrayList<Node> path2 = new ArrayList<>();


//         getPath(root, n1, path1);
//         getPath(root, n2, path2);

//         int i = 0;
//         for(;i<path1.size() && i<path2.size();i++){
//             if(path1.get(i) != path2.get(i)){
//                 break;
//             }
//         }

//         Node lca = path1.get(i-1);
//         return lca;
//     }


    
//     public static void main(String args[]){


//         //               1
//         //             /    \
//         //            2      3
//         //           / \    / \
//         //          4   5  6   7
//         // 
//         Node root = new Node(1);
//         root.left = new Node(2);
//         root.right = new Node(3);
//         root.left.left = new Node(4);
//         root.left.right = new Node(5);
//         root.right.left = new Node(6);
//         root.right.right = new Node(7);

//         int n1 = 4; int n2 = 5;
//         // when we call this we get Node address not the data so
//         // System.out.println(lca(root, n1, n2));
//         System.out.println(lca(root, n1, n2).data);
        

//     }
// }


// APPROACH  = 2
// checking the left subtree if it has node
// checking the right subtree if it has node 
// for better understanding watch video
// time comple

// import java.util.*;

// public class binaryTree2 {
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

//     public static Node lca(Node root,int n1,int n2){

//         if(root == null){
//             return root;
//         }
//         if(root.data == n1 || root.data == n2){
//             return root;
//         }

//         Node leftLca = lca(root.left, n1, n2);
//         Node rightLca = lca(root.right, n1, n2);

//         //checking the other possibility
//         if(leftLca == null){
//             return rightLca;
//         }
//         if(rightLca == null){
//             return leftLca;
//         }

//         return root;
//     }

   


    
//     public static void main(String args[]){


//         //               1
//         //             /    \
//         //            2      3
//         //           / \    / \
//         //          4   5  6   7
//         // 
//         Node root = new Node(1);
//         root.left = new Node(2);
//         root.right = new Node(3);
//         root.left.left = new Node(4);
//         root.left.right = new Node(5);
//         root.right.left = new Node(6);
//         root.right.right = new Node(7);

//         int n1 = 4; int n2 = 5;
//         System.out.println(lca(root, n1, n2).data);
        
        

//     }
// }


// for calculating the minimum distance between two nodes we must 
// understand the ancestor problem after getting the required node
// while returing we add 1 for tracking the distance on both sides



// import java.util.*;

// public class binaryTree2 {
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

//     public static Node lca(Node root,int n1,int n2){

//      if(root == null){
//             return root;
//         }
//         if(root.data == n1 || root.data == n2){
//             return root;
//         }

//         Node leftLca = lca(root.left, n1, n2);
//         Node rightLca = lca(root.right, n1, n2);

//         //checking the other possibility
//         if(leftLca == null){
//             return rightLca;
//         }
//         if(rightLca == null){
//             return leftLca;
//         }

//         return root;
//     }

//     public static int getDis(Node root,int n){
//         if(root == null){
//             return -1;
//         }

//         if(root.data == n){
//             return 0;
//         }
//         int leftDis = getDis(root.left, n);
//         int rightDis = getDis(root.right, n);

//         if(leftDis == -1 && rightDis == -1){
//             return -1;
//         }else if(leftDis == -1){
//             return rightDis+1;
//         }else{
//             return leftDis+1;
//         }
//     }

//     public static int minDis(Node root,int n1,int n2){
       
//         Node lca = lca(root, n1, n2);
//         int dis1 = getDis(lca,n1);
//         int dis2 = getDis(lca,n2);

//         return dis1+dis2;

//     }

   


    
//     public static void main(String args[]){


//         //               1
//         //             /    \
//         //            2      3
//         //           / \    / \
//         //          4   5  6   7
//         // 
//         Node root = new Node(1);
//         root.left = new Node(2);
//         root.right = new Node(3);
//         root.left.left = new Node(4);
//         root.left.right = new Node(5);
//         root.right.left = new Node(6);
//         root.right.right = new Node(7);

//         int n1 = 4; int n2 = 7;
//         //System.out.println(lca(root, n1, n2).data);
        
//         System.out.print(minDis(root, n1, n2));

//     }
// }


// finding the kth level ancestor of given node




// import java.util.*;

// public class binaryTree2 {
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


//    public static int Kancestor(Node root,int n,int k){

//         if(root == null){
//             return -1;
//         }
//         if(root.data == n){
//             return 0;
//         }

//         int leftDis = Kancestor(root.left, n, k);
//         int rightDis = Kancestor(root.right, n, k);

//         if(leftDis == -1 && rightDis == -1){
//             return -1;
//         }

//         int max = Math.max(leftDis, rightDis);
//         if(max+1 == k){
//             System.out.println(root.data);
//         }

//         return max+1;
//    }


    
//     public static void main(String args[]){


//         //               1
//         //             /    \
//         //            2      3
//         //           / \    / \
//         //          4   5  6   7
//         // 
//         Node root = new Node(1);
//         root.left = new Node(2);
//         root.right = new Node(3);
//         root.left.left = new Node(4);
//         root.left.right = new Node(5);
//         root.right.left = new Node(6);
//         root.right.right = new Node(7);

//         int n1 = 4; 
//         // first ancestor
//         Kancestor(root,n1,1);

//     }
// }




// sum tree means it gives the tree of nodes where each node has data
// contains the sum of its children nodes data



// import java.util.*;

// public class binaryTree2 {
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

//     public static int helper(Node root){
//         if(root == null){
//             return 0;
//         }

//         int leftSum = helper(root.left);
//         int rightSum = helper(root.right);
//         int data = root.data;

//         // for null node we write this case

//         int newLeft = root.left==null ?0:root.left.data ;
//         int newRight = root.right==null ?0:root.right.data ;


//         root.data = leftSum +newLeft + rightSum + newRight;

//         return data;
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


//         //               1               
//         //             /    \
//         //            2      3
//         //           / \    / \
//         //          4   5  6   7
//         // 

//         //               27
//         //             /    \
//         //            9      13
//         //           / \    / \
//         //          0   0  0   0
//         // 
//         Node root = new Node(1);
//         root.left = new Node(2);
//         root.right = new Node(3);
//         root.left.left = new Node(4);
//         root.left.right = new Node(5);
//         root.right.left = new Node(6);
//         root.right.right = new Node(7);

//         helper(root);
//         preOrderTraversal(root);
        
       

//     }
// }




