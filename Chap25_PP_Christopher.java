//Program: Chapter 25 Programming Project - Binary Search Trees
//Program Description: This program seeks to implement the Binary Search Tree data structure as it is presented in David Liang's Introduction to
//Java Programming and Data Structures and extend the BST with three methods. The first method seeks to count the number of 'leaf' nodes in a tree,
//i.e. nodes with no children. The second method seeks to count all 'non-leaf' nodes, i.e. nodes with children. The last method seeks to perform a
//breadth first traversal of the binary tree structure (which is level by level in this case) by enqueueing and dequeueing elements in the appropriate
//order.
//Inputs: Hypothetically any, but in this case some arrays representing trees from the book were chosen to have a consisten viusalization to go with
//these outputs.
//Outputs: Hypothetically any, but in this case the test program outputs to the JVM console.

import java.util.Collection;  //Import Collection for Tree and BST to inherit from
import java.util.Queue;       //Import Queue for the breadth first traversal to keep each level of the tree in order
import java.util.LinkedList;  //Import LinkedList as an additional structure for the node queue to adhere to

public class Chap25_PP_Christopher {  //Beginning of public facing Chapter 25 programming project class

   public static void main(String[] args) {  //Beginning of static main test method for each method
   
      BSTWithNumberOfLeaves<Integer> testTree1 = new BSTWithNumberOfLeaves<Integer>();   //Initialize a new binary search tree to mimic figure 25.3
      BSTWithNumberOfNonLeaves<Integer> testTree2 = new BSTWithNumberOfNonLeaves<Integer>();   //Initialize a new binary search tree to mimic figure 25.3
      BSTWithBFT<Integer> testTree3 = new BSTWithBFT<Integer>();                               //Initialize a new binary search tree to test the breadth first traversal (level by level) method
      BSTWithNumberOfLeaves<Integer> testTree4 = new BSTWithNumberOfLeaves<Integer>();   //Initialize a new binary search tree to mimic initial values I randomly chose for a BST
      BSTWithNumberOfNonLeaves<Integer> testTree5 = new BSTWithNumberOfNonLeaves<Integer>();   //Initialize a new binary search tree to mimic initial values I randomly chose for a BST
      BSTWithBFT<Integer> testTree6 = new BSTWithBFT<Integer>();                               //Initialize a new binary search tree to test the breadth first traversal (level by level) method
      int[] fig253 = {60, 55, 100, 45, 57, 67, 107};   //The initial values used in figure 25.3
      int[] myBST = {25, 46, 89, 123, 145, 23, 11, 2, 4, 5, 66, 7, 8, 9, 0, 1, 2}; //The initial values I randomly chose for a BST
      
      for(int i = 0; i < fig253.length; i++)          //Iterate through the fig253 array
         testTree1.insert(fig253[i]);                  //Insert each element into the tree with leaf count method
         
      for(int i = 0; i < fig253.length; i++)          //Iterate through the fig253 array
         testTree2.insert(fig253[i]);                  //Insert each element into the tree with non leaf count method
         
      for(int i = 0; i < fig253.length; i++)          //Iterate through the fig253 array
         testTree3.insert(fig253[i]);                  //Insert each element into the tree with BFT method 
         
      for(int i = 0; i < myBST.length; i++)          //Iterate through the myBST array
         testTree4.insert(myBST[i]);                  //Insert each element into the tree with leaf count method
         
      for(int i = 0; i < myBST.length; i++)          //Iterate through the myBST array
         testTree5.insert(myBST[i]);                  //Insert each element into the tree with non leaf count method
         
      for(int i = 0; i < myBST.length; i++)          //Iterate through the myBST array
         testTree6.insert(myBST[i]);                  //Insert each element into the tree with BFT method 
         
      System.out.println("\nNumber of Leaves: " + testTree1.getNumberOfLeaves(testTree1.getRoot())); //count the number of leaves
      System.out.println("\nNumber of non-Leaves: " + testTree2.getNumberOfNonLeaves(testTree2.getRoot())); //count the number of nonleaves
      System.out.println("\nBreadth-First Traversal of List: ");
      testTree3.breadthFirstTraversal();
      
      System.out.println("\nNumber of Leaves: " + testTree4.getNumberOfLeaves(testTree4.getRoot())); //count the number of leaves
      System.out.println("\nNumber of non-Leaves: " + testTree5.getNumberOfNonLeaves(testTree5.getRoot())); //count the number of nonleaves
      System.out.println("\nBreadth-First Traversal of List: ");
      testTree6.breadthFirstTraversal();
   }

}


class BSTWithNumberOfLeaves<E> extends BST {

   public int getNumberOfLeaves(TreeNode<E> root) { //Method getNumberOfLeaves counts the number of nodes in the tree with no children
   
      if(root == null)                                                        //If the tree is empty
         return 0;                                                            //return 0
      else if(root.left == null && root.right == null)                        //Otherwise, If the node has no children
         return 1;                                                            //Return 1
      else                                                                    //Otherwise
         return getNumberOfLeaves(root.left) + getNumberOfLeaves(root.right);  //Recursively call this method for the right and left subtrees until null is reached for each recursive branch
   
   }

}

class BSTWithNumberOfNonLeaves<E extends Comparable<E>> extends BST<E> {

   public int getNumberOfNonLeaves(TreeNode<E> root) { //Method getNumberOfLeaves counts the number of nodes in the tree with no children
   
      if(root == null || (root.left == null && root.right == null))           //If the tree is empty or there is one lone leaf node
         return 0;                                                            //return 0
      else
         return 1 + getNumberOfNonLeaves(root.left) + getNumberOfNonLeaves(root.right);  //return 1 + a recursive call to this method for the right and left subtrees until a leaf is reached for each recursive branch
   
   }

}

class BSTWithBFT<E extends Comparable<E>> extends BST<E> {               //Beginning of custom Binary Search Tree class with a breadth-first traversal algorithm
   
   public void breadthFirstTraversal() {           //Helper method to begin the traversal with this tree's root
      breadthFirstTraversal(root);
   }
   
   public void breadthFirstTraversal(TreeNode<E> root) { //breadth first traversal method traverses the binary tree level by level
      if(root == null)  //If the tree is empty
         return;        //return null
      
      Queue<TreeNode> treeQueue = new LinkedList<>();    //Create a new queue to hold elements as the list is traversed
      treeQueue.add(root);                               //enqueue the root node
      
      while(!treeQueue.isEmpty()) {             //While the tree is not empty
         
         TreeNode<E> current = treeQueue.poll();//Dequeue from the node queue
         System.out.print(current + ", ");      //Print the current node followed by a comma and space
         if(current.left != null)               //if the left subtree is not empty
            treeQueue.add(current.left);        //Add that to the queue
         if(current.right != null)              //if the right subtree is not empty
            treeQueue.add(current.right);       //add that to the queue
      }                                         //repeat until each 'level' is queued in order
   }

}

interface Tree<E> extends Collection<E> { //Tree class taken from chapter 25 of David Liang's Introduction to Java Programming and Data Structures

   //Return true if the element is in the tree
   public boolean search(E e);
   
   //Insert element e into the binary tree, return true if inserted successfully
   public boolean insert(E e);
   
   //Delete the specified element from the tree, return true if deleted successfully
   public boolean delete(E e);
   
   //Get the number of elements in the tree
   public int getSize();
   
   //Inorder traversal from the root
   public default void inorder() {}
   
   //Postorder traversal from the root
   public default void postorder() {}
   
   //Preorder traversal from the root
   public default void preorder() {}
   
   @Override //Return true if the tree is empty
   public default boolean isEmpty() {
      return size() == 0;
   }
   
   @Override
   public default boolean contains(Object e) {
      return search((E)e);
   }
   
   @Override 
   public default boolean add(E e) {
      return insert(e);
   }
   
   @Override
   public default boolean remove(Object e) {
      return delete((E)e);
   }
   
   @Override
   public default int size() {
      return getSize();
   }
   
   @Override
   public default boolean containsAll(Collection<?> c) {
      //left as exercise
      return false;
   }
   
   @Override
   public default boolean addAll(Collection<? extends E> c) {
      //left as exercise
      return false;
   }
   
   @Override
   public default boolean removeAll(Collection<?> c) {
      //left as exercise
      return false;
   }
   
   @Override
   public default boolean retainAll(Collection<?> c) {
      //left as exercise
      return false;
   }
   
   @Override
   public default Object[] toArray() {
      //left as exercise
      return null;
   }
   
   @Override
   public default <T> T[] toArray(T[] array) {
      //left as exercise
      return null;
   }
}

class BST<E extends Comparable<E>> implements Tree<E> { //BST class taken from chapter 25 of David Liang's Introduction to Java Programming and Data Structures

   protected TreeNode<E> root;
   protected int size = 0;
   
   //Create an empty binary tree
   public BST() {}
   
   //Creat a binary tree from an array of objects
   public BST(E[] objects) {
      for(int i = 0; i < objects.length; i++)
         add(objects[i]);
   }
   
   @Override //Returns true if the element is in the tree
   public boolean search(E e) {
      TreeNode<E> current = root;   //Start from the root
      
      while(current != null) {
         if(e.compareTo(current.element) < 0)
            current = current.left;
         else if (e.compareTo(current.element) > 0)
            current = current.right;
         else
            return true;
      }
      return false;
   }
   
   @Override //Insert element e into the binary tree, return true if the element is inserted successfully
   public boolean insert(E e) {
      if(root == null)
         root = createNewNode(e);
      else {
      
         TreeNode<E> parent = null;
         TreeNode<E> current = root;
         
         while(current != null) {
            if(e.compareTo(current.element) < 0) {
               parent = current;
               current = current.left;
            }
            else if(e.compareTo(current.element) > 0) {
               parent = current;
               current = current.right;
            }
            else{
               return false;
            }
         }
         if(e.compareTo(parent.element) < 0)
            parent.left = createNewNode(e);
         else
            parent.right = createNewNode(e);
      }
      
      size++;
      return true;
   }
   
   protected TreeNode<E> createNewNode(E e) {
      return new TreeNode<E>(e);
   }
   
   @Override
   public void inorder() {
      inorder(root);
   }
   
   protected void inorder(TreeNode<E> root) {
      if(root == null) return;
      inorder(root.left);
      System.out.print(root.element + " ");
      inorder(root.right);
   }
   
   @Override
   public void postorder() {
      postorder(root);
   }
   
   protected void postorder(TreeNode<E> root) {
      if(root == null) return;
      postorder(root.left);
      postorder(root.right);
      System.out.print(root.element + " ");
   }
   
   @Override
   public void preorder() {
      preorder(root);
   }
   
   protected void preorder(TreeNode<E> root) {
      if(root == null) return;
      System.out.println(root.element + " ");
      preorder(root.left);
      preorder(root.right);
   }
   
   public static class TreeNode<E> {
      protected E element;
      protected TreeNode<E> left;
      protected TreeNode<E> right;
      
      public TreeNode(E e) {
         element = e;
      }
      
      public String toString() {
         return element.toString();
      }
   }
   
   @Override //Get the number of nodes in the tree
   public int getSize() {
      return size;
   }
   
   //Returns the root of the tree
   public TreeNode<E> getRoot() {
      return root;
   }
   
   //Returns a path from the root leading to the specified element
   public java.util.ArrayList<TreeNode<E>> path(E e) {
      java.util.ArrayList<TreeNode<E>> list = new java.util.ArrayList<>();
      TreeNode<E> current = root;   //Start from the root
   
      while(current != null) {
         list.add(current);
         if(e.compareTo(current.element) < 0)
            current = current.left;
         else if(e.compareTo(current.element) > 0)
            current = current.right;
         else
            break;
      }
      
      return list; //Return an array list of nodes
   }
   
   @Override //Delete an element from the binary tree, return true if deleted successfully, return false if not found
   public boolean delete(E e) {
      //Locate the node to be deleted and also locate its parent
      TreeNode<E> parent = null;
      TreeNode<E> current = root;
      while(current != null) {
         if(e.compareTo(current.element) < 0) {
            parent = current;
            current = current.left;
         }
         else if(e.compareTo(current.element) > 0) {
            parent = current;
            current = current.right;
         }
         else {
            break;   //Element is in the tree pointed at by current
         }
      }
      
      if(current == null)
         return false; //Element is not in the tree
         
      //Case 1: current has no left child
      if(current.left == null) {
         //Connect the parent with the right child of the current node
         if(parent == null) {
            root = current.right;
         }
         else {
            if(e.compareTo(parent.element) < 0)
               parent.left = current.right;
            else
               parent.right = current.left;
         }
      }
      else {
         //Case 2: The current node has a left child; Locate the rightmost node in the left subtree and its parent
         TreeNode<E> parentOfRightMost = current;
         TreeNode<E> rightMost = current.left;
         
         while(rightMost.right != null) {
            parentOfRightMost = rightMost;
            rightMost = rightMost.right;
         }
         
         //Replace the element in current by the element in rightMost
         current.element = rightMost.element;
         
         //Elminate rightmost node
         if(parentOfRightMost.right == rightMost)
            parentOfRightMost.right = rightMost.left;
         else  //special case: parentOfRightMost == current
            parentOfRightMost.left = rightMost.left;
      }
      
      size--;
      return true; //Element deleted successfully
   }
   
   @Override //Obtain an iterator. Use inorder.
   public java.util.Iterator<E> iterator() {
      return new InorderIterator();
   }
   
   //Inner class InorderIterator
   private class InorderIterator implements java.util.Iterator<E> {
      private java.util.ArrayList<E> list = new java.util.ArrayList<>();
      private int current = 0; //Point to the current element in the list
      
      public InorderIterator() {
         inorder();  //Traverse binary tree and store elements in list
      }
      
      //Inorder traversal from the root
      private void inorder() {
         inorder(root);
      }
      
      //Inorder traversal from a subtree
      private void inorder(TreeNode<E> root) {
         if(root == null) return;
         inorder(root.left);
         System.out.print(root.element + " ");
         inorder(root.right);
      }
      
      @Override   //More elements for traversing?
      public boolean hasNext() {
         if(current < list.size())
            return true;
         
         return false;
      }
      
      @Override   //Get the current element and move to the next 
      public E next() {
         return list.get(current++);
      }
      
      @Override   //Remove the current element
      public void remove() {
         if (current == 0)  //next() has not been called yet
            throw new IllegalStateException();
         
         delete(list.get(--current));
         list.clear();  //Clear the list
         inorder();     //Rebuild the list
      }
   }   
   
   @Override   //Remove all elements from the tree
   public void clear() {
      root = null;
      size = 0;
   }
   

   
}
