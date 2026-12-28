import java.util.Collection;

public class Chap25_PPB_Christopher {

   public static void main(String[] args) {
   
   }

}


class BSTWithNumberOfNonLeaves extends BST {

}

interface Tree<E> extends Collection<E> { //Tree class taken from chapter 25 of David Liang's Introduction to Java Programming and Data Structures

   //Return true if the element is in the tree
   public boolean search();
   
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
         else if (e.comparTo(current.element) > 0)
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
         if(e.compareTo(paren.element) < 0)
            parent.left = createNewNode(e);
         else
            parent.right = createNewNode(e);
      }
      
      size++;
      return true;
   }
   
   protected TreeNode<E> createNewNode(E e) {
      return new TreeNodE<>(e);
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
      java.util.ArrayList<Treenode<E>> list = new java.util.ArrayList<>();
      TreeNode<E> current = root;   //Start from the root
   
      while(current != null) {
         list.add(current);
         if(e.compareTo(current.element < 0))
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
      TreeNodE<E> current = root;
      while(current != null) {
         if(e.compareTo(current.element) < 0) {
            parent = current;
            current = current.left;
         }
         else if(e.compareTO(current.element) > 0) {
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
         TreeNode<E> parentOfRigthMost = current;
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
      
      @Override   //Remove all elements from the tree
      public void clear() {
         root = null;
         size = 0;
      }
   }
}
