//binary tree is a hirarchial datastructure whereas
//  queue,stacks and others are linear datastructure

// creating the binaryTree 
// public class binaryTree {
//     static class Node {
//         int data;
//         Node left;
//         Node right;

//         Node(int data) {
//             this.data = data;
//             this.left = null;
//             this.right = null;
//         }
//     }

//     static class BinaryTree {
//         static int idx = -1;

//         public static Node buildtree(int nodes[]) {
//             idx++;   // Move to next index FIRST

//             if (nodes[idx] == -1) {
//                 return null;
//             }

//             Node newNode = new Node(nodes[idx]);
//             newNode.left = buildtree(nodes);
//             newNode.right = buildtree(nodes);

//             return newNode;
//         }
//     }



//     public static void main(String args[]) {
//         int nodes[] = {1, 2, 3, -1, -1, 4, -1, -1, 5, -1, -1};

//         BinaryTree tree = new BinaryTree();
//         Node root = tree.buildtree(nodes);

//         System.out.println(root.data);
//     }
// }

// printing the binary tree using preorder traversal

// public class binaryTree {
//     static class Node {
//         int data;
//         Node left;
//         Node right;

//         Node(int data) {
//             this.data = data;
//             this.left = null;
//             this.right = null;
//         }
//     }

//     static class BinaryTree {
//         static int idx = -1;

//         public static Node buildtree(int nodes[]) {
//             idx++;   // Move to next index FIRST

//             if (nodes[idx] == -1) {
//                 return null;
//             }

//             Node newNode = new Node(nodes[idx]);
//             newNode.left = buildtree(nodes);
//             newNode.right = buildtree(nodes);

//             return newNode;
//         }
//     }

//     public static void preOrderTraversal(Node root){
//         if(root == null){
//             System.out.print(-1+" ");
//             return;
//         }
//         System.out.print(root.data+" ");
        

//         preOrderTraversal(root.left);
//         preOrderTraversal(root.right);
        
//     }

//     public static void main(String args[]) {
//         int nodes[] = {1, 2, 3, -1, -1, 4, -1, -1, 5, -1, -1};

//         BinaryTree tree = new BinaryTree();
//         Node root = tree.buildtree(nodes);

//         preOrderTraversal(root);
//     }
// }




// printing the binarytree using postorder traversal O(n)

// public class binaryTree {
//     static class Node {
//         int data;
//         Node left;
//         Node right;

//         Node(int data) {
//             this.data = data;
//             this.left = null;
//             this.right = null;
//         }
//     }

//     static class BinaryTree {
//         static int idx = -1;

//         public static Node buildtree(int nodes[]) {
//             idx++;   // Move to next index FIRST

//             if (nodes[idx] == -1) {
//                 return null;
//             }

//             Node newNode = new Node(nodes[idx]);
//             newNode.left = buildtree(nodes);
//             newNode.right = buildtree(nodes);

//             return newNode;
//         }
//     }

//     public static void postOrder(Node root){
//         if(root == null){
//             System.out.print(-1+" ");
//             return;
//         }
//         postOrder(root.left);
//         postOrder(root.right);
//         System.out.print(root.data +" ");
//     }
//     public static void main(String args[]) {
//         int nodes[] = {1, 2, 3, -1, -1, 4, -1, -1, 5, -1, -1};

//         BinaryTree tree = new BinaryTree();
//         Node root = tree.buildtree(nodes);

//         postOrder(root);
       
//     }
// }


// printing elements by using inorder traversal

// public class binaryTree {
//     static class Node {
//         int data;
//         Node left;
//         Node right;

//         Node(int data) {
//             this.data = data;
//             this.left = null;
//             this.right = null;
//         }
//     }

//     static class BinaryTree {
//         static int idx = -1;

//         public static Node buildtree(int nodes[]) {
//             idx++;   // Move to next index FIRST

//             if (nodes[idx] == -1) {
//                 return null;
//             }

//             Node newNode = new Node(nodes[idx]);
//             newNode.left = buildtree(nodes);
//             newNode.right = buildtree(nodes);

//             return newNode;
//         }
//     }

//     public static void inOrder(Node root){
//         if(root == null){
//             System.out.print(-1+" ");
//             return;
//         }
//         inOrder(root.left);
//         System.out.print(root.data +" ");
//         inOrder(root.right);
        
//     }
//     public static void main(String args[]) {
//         int nodes[] = {1, 2, 3, -1, -1, 4, -1, -1, 5, -1, -1};

//         BinaryTree tree = new BinaryTree();
//         Node root = tree.buildtree(nodes);

//         inOrder(root);
       
//     }
// }



// many companys frequently asked questions
// in the above problems we used dfs(depth first search)
// but in this problem we use bfs(breath first search)

// tc = O(n)

// import java.util.*;
// public class binaryTree {
//     static class Node {
//         int data;
//         Node left;
//         Node right;

//         Node(int data) {
//             this.data = data;
//             this.left = null;
//             this.right = null;
//         }
//     }

//     static class BinaryTree {
//         static int idx = -1;

//         public static Node buildtree(int nodes[]) {
//             idx++;   // Move to next index FIRST

//             if (nodes[idx] == -1) {
//                 return null;
//             }

//             Node newNode = new Node(nodes[idx]);
//             newNode.left = buildtree(nodes);
//             newNode.right = buildtree(nodes);

//             return newNode;
//         }
//     }

//     public static void levelOrder(Node root){

//         if(root == null){
//             return;
//         }
//         Queue<Node> q = new LinkedList<>();
//         q.add(root);
//         q.add(null);

//         while(!q.isEmpty()){
//             Node currNode = q.remove();
//             if(currNode == null){
//                 System.out.println();
//                 if(q.isEmpty()){
//                     break;
//                 }else{
//                     q.add(null);
//                 }
//             }else{
//                 System.out.print(currNode.data + " ");
//                 if(currNode.left != null){
//                     q.add(currNode.left);
//                 }
//                 if(currNode.right != null){
//                     q.add(currNode.right);
//                 }
//             }
//         }

//     }
//     public static void main(String args[]) {
//         int nodes[] = {1, 2, 3, -1, -1, 4, -1, -1, 5, -1, -1};

//         BinaryTree tree = new BinaryTree();
//         Node root = tree.buildtree(nodes);
//         levelOrder(root);

        
       
//     }
// }


// the maximum questions in trees are solved through recursion because
// we tell the children to return the maximum height and add 1 for that
// particular root


// the maximum questions in trees are solved through recursion because
// we tell the children to return the count of roots and add 1 for that
// particular root



// import java.util.*;
// public class binaryTree {
//     static class Node {
//         int data;
//         Node left;
//         Node right;

//         Node(int data) {
//             this.data = data;
//             this.left = null;
//             this.right = null;
//         }
//     }

//     public static int height(Node root){
//         if(root == null){
//             return 0;
//         }

//         int ln = height(root.left);
//         int rn = height(root.right);

//         return Math.max(ln, rn)+1;
//     }

//     public static int count(Node root){

//         if(root == null){
//             return 0 ;
//         }

//         int ln = count(root.left);
//         int rn = count(root.right);

//         return ln+rn+1;
//     }

//     public static int sumOfNodes(Node root){

//         if(root == null){
//             return 0;
//         }

//         int leftNodeSum = sumOfNodes(root.left);
//         int rightNodeSum = sumOfNodes(root.right);

//         return leftNodeSum + rightNodeSum + root.data;
//     }

//     public static void main(String args[]) {
        
        /*             1
                    /    \
                   2      3
                  / \    / \
                 4   5  6   7
        */ 

//         Node root = new Node(1);
//         root.left = new Node(2);
//         root.right = new Node(3);
//         root.left.left = new Node(4);
//         root.left.right = new Node(5);
//         root.right.left = new Node(6);
//         root.right.right = new Node(7);

//         System.out.println("height is : "+height(root)); 
//         System.out.println("count of nodes : "+count(root));
//         System.out.println("sum of nodes : "+sumOfNodes(root));  
       
//     }
// }



// LEETCODE PROBLEM = 108
// Converting sorted array to BinaryTree

// import org.w3c.dom.Node;

/**
 * Definition for a binary tree node.
 * public class TreeNode {
 *     int val;
 *     TreeNode left;
 *     TreeNode right;
 *     TreeNode() {}
 *     TreeNode(int val) { this.val = val; }
 *     TreeNode(int val, TreeNode left, TreeNode right) {
 *         this.val = val;
 *         this.left = left;
 *         this.right = right;
 *     }
 * }
 */
/*class Solution {
    public TreeNode sortedArrayToBST(int[] nums) {
        return build(nums, 0, nums.length - 1);
    }

    private TreeNode build(int[] nums, int left, int right) {
        if (left > right) {
            return null;
        }

        int mid = left + (right - left) / 2;
        TreeNode root = new TreeNode(nums[mid]);

        root.left = build(nums, left, mid - 1);
        root.right = build(nums, mid + 1, right);

        return root;
    }
}*/


/*

Class Solution{
    public List<Integer> inorderTraversal(TreeNode root){

        List<Integer> list = new ArrayList<>();
        helper(root,list);
        return list;
    }

    public void helper(TreeNode root,List<Integer> list){
        if(root == null){
            return;
        }
        
        helper(root.left,list);
        list.add(root.val);
        helper(root.right,list);
    }
}
*/

                      // APPROACH - 1 and 2

// diameter of tree = the longest distance between two leaf nodes
// main approach is of three steps
// 1. find the diameter of left subtree and simultaneously left height
// 2. find the diameter of right subtree and simultaneously right height
// 3. then find diameter which passes through the root by 
//        = left height + right height + 1;
// so return the maximum value of these three steps
/*import java.util.*;

public class binaryTree{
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

    public static int height(Node root){

        if(root == null){
            return 0;
        }

        int lh = height(root.left);
        int rh = height(root.right);

        return Math.max(lh, rh)+1;
    }

    public static int diameter2(Node root){

        if(root == null){
            return 0;
        }
        // time complexity = O(n^2)  because of calculating the height
        // which requires O(n) time and it travel through every node
        int leftdiam = diameter2(root.left);
        int lefthei = height(root.left);
        int rightdiam = diameter2(root.right);
        int righthei = height(root.right);

        int self = lefthei+righthei+1;

        return Math.max(self, Math.max(rightdiam, leftdiam));

    }

    static class Info{

        int diam;
        int ht;

        public Info(int diam,int ht){
            this.diam = diam;
            this.ht = ht;
        }
    }

    public static Info diameter(Node root){

        if(root == null){
            return new Info(0, 0);
        }
        // time complexity is O(n) because we are calculating both
        // the height and diam at the same time



        Info leftInfo = diameter(root.left);
        Info rightInfo = diameter(root.right);

        int diam = Math.max(Math.max(leftInfo.diam, rightInfo.diam),leftInfo.ht+rightInfo.ht+1);

        int ht = Math.max(leftInfo.ht, rightInfo.ht)+1;

        return new Info(diam, ht);
    }



    public static void main(String args[]){

        //               1
        //             /    \
        //            2      3
        //           / \    / \
        //          4   5  6   7
        // 

        Node root = new Node(1);
        root.left = new Node(2);
        root.right = new Node(3);
        root.left.left = new Node(4);
        root.left.right = new Node(5);
        root.right.left = new Node(6);
        root.right.right = new Node(7);

        System.out.println(height(root));
        
        System.out.println("the diameter of given tree is : "+diameter2(root));

        System.out.println(diameter(root).diam);
        System.out.println(diameter(root).ht);

    }
} */

// step -1 finding the subroot in main tree if found
// step -2 checking the remaining nodes in subtree for their existance

// public class binaryTree{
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

//     public static boolean isIdentical(Node node,Node subRoot){

//         // for this we have to find out false statements
        
//         if(node== null && subRoot== null){
//             return true;
//         }else if(node== null || subRoot== null || node.data != subRoot.data){
//             return false;
//         }

//         if(!isIdentical(node.left, subRoot.left)){
//             return false;
//         }
//         if(!isIdentical(node.right, subRoot.right)){
//             return false;
//         }
//         return true;
//     }
//     public static boolean isSubTree(Node root,Node subRoot){

//         if(root == null){
//             return false;
//         }
//         if(root.data == subRoot.data){
//             if(isIdentical(root,subRoot)){
//                 return true;
//             }
//         }

//         return isSubTree(root.left, subRoot) || isSubTree(root.right, subRoot);
//     }

//     public static void main(String args[]){

        
        
//         // main tree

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

//         // subtree
//         //            2      
//         //           / \    
//         //          4   5

//         Node subRoot = new Node(2);
//         subRoot.left = new Node(4);
//         subRoot.right = new Node(5);

//         System.out.println(isSubTree(root, subRoot));
        
//     }
// }




// horizontal distance = the distace of a node from the root 
// assuming coordinate axis passes through 1 (root node)
// HD of 1 = 0
// HD of 2 = -1 and HD of 3 = +1
// HD of 4 = -2 and HD of 7 = -2    where as HD of 5 and 6 is 0 
// becausw they lie on y-axis as like root node and overlap to each other
        //               1
        //             /    \
        //            2      3
        //           / \    / \
        //          4   5  6   7
        // 

// top  view of a tree is nothing but 
// the nodes which do not have any nodes on above
// eg : 5 and 6 are not present in top view 
// because they are overlaped and present behind 1(root Node)

// so to find top view we actually use 
// HD(horizontal distance) and hashmap concepts


// import java.util.*;

// public class binaryTree{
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
//     static class Info{

//         Node node;
//         int hd;

//         public Info(Node node,int hd){
//             this.node = node;
//             this.hd = hd;
//         }
//     }
    

//     public static void TopView(Node root){
//         // level order
//         Queue<Info> q = new LinkedList<>();
//         HashMap<Integer,Node> map  = new HashMap<>();

//         int min=0,max = 0;
//         q.add(new Info(root, 0));
//         q.add(null);

//         while(!q.isEmpty()){
//             Info curr = q.remove();
//             if(curr == null){
//                 if(q.isEmpty()){
//                     break;
//                 }else{
//                     q.add(null);
//                 }
//             }else{
//                 if(!map.containsKey(curr.hd)){
//                     map.put(curr.hd, curr.node);
//                 }

//                 if(curr.node.left != null){
//                     q.add(new Info(curr.node.left, curr.hd-1));
//                     min = Math.min(min, curr.hd-1);
//                 }

//                 if(curr.node.right != null){
//                     q.add(new Info(curr.node.right, curr.hd+1));
//                     max = Math.max(max, curr.hd+1);
//                 }    
//             }

            

//         }

//         for(int i=min;i<=max;i++){
//             System.out.print(map.get(i).data+" ");
//         }
//         System.out.println();


//     }

    
//     public static void main(String args[]){ 
//         // main tree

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

//         TopView(root);
//     }
// }


// LEETCODE PROBLEM = 100 = IDENTICAL TREE

/*class Solution {
    public boolean isSameTree(TreeNode p, TreeNode q) {
        
        if(p == null && q==null){
            return true;
        }else if(p == null || q == null || p.val != q.val){
            return false;
        }

        if(!isSameTree(p.left,q.left)){
            return false;
        }

        if(!isSameTree(p.right,q.right)){
            return false;
        }

        return true;
    }

    
}*/

// LEETCODE PROBLEM = 101 = SYMMETRIC TREE(MIRROR)
/*class Solution {
    public boolean isSymmetric(TreeNode root) {
        if(root == null){
            return true;
        }

        return Helper(root.left,root.right);
           
    }

    public boolean Helper(TreeNode n1,TreeNode n2){

        if(n1 == null && n2 == null){
            return true;
        }else if(n1 == null || n2 == null || n1.val != n2.val){
            return false;
        }

        if(!Helper(n1.left,n2.right)){
            return false;
        }
        if(!Helper(n1.right,n2.left)){
            return false;
        }

        return true;


    }

}*/




