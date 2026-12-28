//Input: Hypothetically any, although a hardcoded array is used for these purposes
//Output: Hypothetically any, but the testbench uses java console outputs

import java.util.Collection;  //Import collection for MyList to inherit from
import java.util.Iterator;    //Import iterator for creating custom iterator classes
import java.util.Random;      //Import Random for randomly picking elements for test program

public class Chap24_PPC_Christopher {
   
   public static void main(String[] args) {
   
      Random picker = new Random();             //Assign new random object picker to randomly pick from the hardcoded name array
      
      //I hardcoded a name string for this one (same as one way linked list)
      String[] names = {"Alfred", "Bill", "Carey", "Devyn", "Elliot", "Francis", "Gilbert", "Hilary", "Ingrid", "Jackson"};
   
      TwoWayLinkedList<String> testList = new TwoWayLinkedList<>();   //Testing initializing a new list
      
      for(int currentIndex = 0; currentIndex < 20; currentIndex++)      //Iterate through the list for 20 nodes
         testList.add(names[picker.nextInt(10)]);                       //randomly pick names from the name array
      System.out.print("get test printing list, shows names added successfully: ");                     //begin get test
      for(int currentIndex = 0; currentIndex < 20; currentIndex++)      //Iterate through the list
         System.out.print(testList.get(currentIndex) + ", ");           //print the contents of the list using get
      System.out.println();                                             //print a new line
      System.out.print("contains test, does list contain \"Carey\": " + testList.contains("Carey") + "\n"); //print a line to test the contains method
      System.out.print("indexOf test, does index of \"Carey\": " + testList.indexOf("Carey") + "\n");       //print a line to test the indexOf method
      System.out.print("lastIndexOf test, does index of \"Carey\": " + testList.lastIndexOf("Carey") + "\n");//print a line to test the lastIndexOf method
      System.out.print("set test printing list after set(5, \"Billy-Bob\"), addLast(\"Billy-Bob\"), addFirst(\"Billy-Bob\"): \n");                           //Test the set method by making the value at index 5 "Billy-bob"
      testList.set(5, "Billy-Bob");                                  //call the set method
      testList.addFirst("Billy-Bob");                                  //call the set method
      testList.addLast("Billy-Bob");                                  //call the set method
      for(int currentIndex = 0; currentIndex < 20; currentIndex++)   //Iterate through the list
         System.out.print(testList.get(currentIndex) + ", ");        //Print the contents of the modified list
      System.out.println("List currently has " + testList.size() + "elements before removeFirst, removeLast, remove(\"Billy-bob\") tests");
      testList.removeFirst();
      testList.removeLast();
      testList.remove("Billy-bob");
      System.out.println("toString() test: " + testList);
      
   }

}

interface MyList<E> extends Collection<E> {  //MyList implementation from chapter 24 of Introduction to Java Programming and Data Structures, Liang
   
   public int size();                     //Return the number of elements in the list
   public void add(int index, E e);       //Add a new element at the specified index in this list
   public E get(int index);               //Return the element from this list at the specified index
   public int indexOf(Object e);          //Return the index of the first matching element, else return -1
   public int lastIndexOf(E e);           //Return the index of the last matching element, else return -1
   public E remove(int index);            //Remove the element at the specified index and shift following elements to left and return removed element
   public E set(int index, E e);          //Replace the element at the specefied index and returns the new set
   @Override
   public default boolean add(E e) {   //add adds an input element to the end of the list
      add(size(), e);                  
      return true;
   }
   @Override
   public default boolean isEmpty() {  //checks if the list is currently empty
      return size() == 0;              //return the result of size() == 0
   }   
   @Override
   public default boolean remove(Object e) { //remove the specified object
      if(indexOf(e) >= 0) {            //If the specified object has an index in the list
         remove(indexOf(e));           //remove the element at that index
         return true;                  //return true boolean
      }
      else
         return false;                 //else if there were no objects e in the list then return false
   }
   
   public default boolean addAll(Collection<? extends E> c) {  //Default addAll method adds an entire collection to the list object
      Iterator<? extends E> collectionToAdd = c.iterator();    //Create a new iterator with the input collection object
      while(collectionToAdd.hasNext())                         //While there are still elements in the iterator
         add(collectionToAdd.next());                          //add those elements to the list
   
      return true;                                             //return true that the operation was successfull
   }
   
   @Override
   public default boolean removeAll(Collection<?> c) {         //Default removeAll method removes an entire collection from the list object
      Iterator<?> collectionToRemove = c.iterator();           //Create a new iterator with the input collection object
      while(collectionToRemove.hasNext())                      //While there are still elements in the iterator
         remove(collectionToRemove.next());                    //remove those elements from the list
         
      return true;                                             //return true that the operation was successfull
   }
   @Override default boolean containsAll(Collection<?> c) { //Default method containsAll checks if a collection is contained in this list
      Iterator<?> collectionToCheck = c.iterator();         //Make an iterator of the input collection
      boolean containsAll = true;                           //Initialize a boolean containsAll to return the result of this method
      
      while(collectionToCheck.hasNext())           //While the iterator still has elements to check
         if(!contains(collectionToCheck.next()))   //If the next element is not contained in this list
            containsAll = false;                   //toggle containsAll to false
            
      return containsAll;  //return the resulting containsAll value
   }
   @Override
   public default boolean retainAll(Collection<?> c) {     //adds all of the input collection of objects to the list
      boolean isModified = false;         //Initialize boolean isModified to false
      Iterator<E> iterator = iterator();  //Initialize a new Iterator to iterate through this list
   
      while (iterator.hasNext()) {     //Iterate through each element in the list
         E element = iterator.next();  //assign the variable of type E element with the next object in the iterator
         
         if (!c.contains(element)) {   //If any element in this collection is not in the input collection
            iterator.remove();         //remove that element from the iterator
            isModified = true;         //assign isModified with true to signifiy the input list did not match this list
         }
      }
      
      return isModified;   //return the value of isModified to caller
   }
   
   public default Object[] toArray() {
      Iterator<E> iterator = iterator(); //Initialize a new iterator of this list
      Object[] newArray = new Object[size()];   //Initialize a new array of Objects with the size of this list
      int index = 0;                            //Initialize a new integer reference index for iterating through the new array
      
      while(iterator.hasNext()) {  //Iterate through this list
      
         newArray[index] = iterator.next();        //Add each element in the iterator to the new object array
         index++;                                  //Increment to the next empty slot in array
      }
      return newArray;              //return the new object array
   }
   
   public default <T> T[] toArray(T[] array) {
      Iterator<E> iterator = iterator();                                //Initialize a new iterator of this list
      T[] result;                                                     //Initialize a new reference array of type T in case this list is too big for the the input array
      boolean isContained = (size() <= array.length) ? true : false;    //Initialize a new reference boolean for whether this list fits in input array then assign it true/false using a ternary statement to check this list size against the input array length
      int index = 0;                                                    //Initialize a new integer reference index for iterating through the new array
      
      if(array.length < size()) {         //If the input array is smaller than this list
      
         @SuppressWarnings("unchecked")   //I just wanted the compiler to stop yelling at me about the type casting below
         T[] newArray = (T[])java.lang.reflect.Array.newInstance(array.getClass().getComponentType(), size()); //create a new array of the same type as the input list. This is the easiest way around Java's generic array limitation
         result = newArray;               //Assign result with the newly created array
      }
      else                                //otherwise the input array is either smaller or the same size as this list
         result = array;                  //assing the input array to result
         
      while(iterator.hasNext()) {         //While there are still elements in this list
      
         @SuppressWarnings("unchecked")   //I just wanted the compiler to stop yelling at me about the type casting below
         T element = (T)iterator.next();  //assign the next element in this list to 'element'
         result[index] = element;         //assign element to the current index in the result array
         index++;                         //increment index
      }
      
      return result;                      //return the result array
         
   }
   
}

class TwoWayLinkedList<E> implements MyList<E> {   //Beginning of TwoWayLinkedList class as an implementation of a multi-linked list
   private Node<E> head;            //Initialize private reference Node variable for the head of the list
   private Node<E> tail;            //Initialize private reference Node variable for the tail of the list
   private int size;                //Initialize private reference intefer for the list's current size
   
   public TwoWayLinkedList() {      //Default constructor initializes an empty list awaiting its first entry
   
   }
   
   public TwoWayLinkedList(E[] elements) {                              //argumented constructor for an array of input elements to the list
      for(int listIndex = 0; listIndex < elements.length; listIndex++)  //Traverse the entire array of objects
         add(elements[listIndex]);                                      //add each object to the list
   }
   
   public int size() {return size;}    //getter method for this list's size
   
   public void addFirst(E e) {         //addFirst method for adding to the beginning of the list
      Node<E> newNode = new Node<>(e); //Initialize a new doubly linked node to hold the input object
      newNode.next = head;             //Insert the new node in front of the head node
      newNode.previous = null;         //Assign the new node's previous node to null
      if(head != null)
         head.previous = newNode; // <--- FIX NEEDED: If the list was non-empty, the old 'head' is now the second node. Its 'previous' needs to point to the new head.
      head = newNode;                  //Assign this list's head node with the new node
      size++;                          //increment size
      
      if(tail == null)                 //If it is the only node in the list
         tail = head;                  //tail node is head node
   }
   
   public void addLast(E e) {
       Node<E> newNode = new Node<>(e); 
       
       if (tail == null) {
           head = tail = newNode;
       } else {
           
           newNode.previous = tail; 
           tail.next = newNode; 
           tail = newNode; 
       }
       
       size++;
   }
   
   public E removeFirst() {         //removeFirst method to remove the first element in the double linked list
      if(size == 0)                 //if the list is empty
         return null;               //return null
      else {                        //otherwise
         Node<E> temp = head;       //Initialize new temporary node with the list's current head node
         head = head.next;          //assign this list's headnode with the headnode's next node
         size--;                    //decrement the list's size
         if(head != null)
            head.previous = null;   //assign the new headnode's previous node with null
         else                       //if the list is now empty
            tail = null;            //set the tail node to null
         return temp.element;       //return the picked element
      }
   }
   
   public E removeLast() {          //removeLast method to remove the last element in the double linked list
      if(size == 0)                 //if the list is empty
         return null;               //return null
      else if(size == 1) {          //otherwise if the list contains only one element
         return removeFirst();      //proceed to the normal remove first algorithm with handling for list of size 1
      }
      else{                         //otherwise
         Node<E> temp = tail;       //Initialize new temporary node with the list's current tail node
         Node<E> newTail = tail.previous;//assign newTail with the current tailnode's previous node
         newTail.next = null;          //assign the new tailnode's next node with null
         tail = newTail;            //Assign the tail with newTail
         size--;                    //decrement the list's size
         return temp.element;       //return the object contained in the node
      }
   }
   
   public E getFirst() {      //getFirst method gets the first item in the list without removing it
      if(size == 0)           //if list is empty
         return null;         //return null
      else                    //Otherwise
         return head.element; //return the head element
   }
   
   public E getLast() {       //getLast method gets the last item in the list without removing it
      if(size == 0)           //If list is empty
         return null;         //return null
      else                    //otherwise
         return tail.element; //return the tail element
   }
   
   public void add(int index, E e) {         //add method to add an element to this list at the specified index
      if(index == 0)                          //if the index is 0
         addFirst(e);                        //call the addFirst method with the input object as an argument
      else if(index >= size)                 //If the specified index is greater than an index in the list
         addLast(e);                          //add it to the end of the list
       else {
           // ... (traversal loop)
           Node<E> temp = current.next; 
           Node<E> newNode = new Node<>(e); // Create the new node
           
           // Link new node (newNode) in
           current.next = newNode;
           newNode.previous = current; 
           newNode.next = temp;
           
           // Link the node after the insertion (temp) back to the new node
           if (temp != null) { // <--- FIX: Need to check if temp is null (i.e., inserting before the tail)
               temp.previous = newNode; // <--- FIX
           }
   
           size++;
       }
   }
   
   
   public E remove(int index) {              //remove to remove an element at the specified index
      if (index < 0 || index >= size) {      //if the index is out of bounds
         return null;                        //return null
      }
      else if(index == 0) {                  //else if the index is the first element
         return removeFirst();               //call removeFirst
      }
      else if(index == size - 1) {           //else if the index is the last element
         return removeLast();                //call removeLast
      }
      else {                                 //otherwise index is between 0 and size - 1
         Node<E> selectedNode = head;            //Initialize new reference node selectedNode to keep track of traversed node
         
         for(int listIndex = 0; listIndex < index; listIndex++)   //Traverse the list until the input index is reached
            selectedNode = selectedNode.next;                     //assign selectedNode with the next node in the list
         
         Node<E> previousNode = selectedNode.previous;    //Assign the removed node's with selectednode's next node
         Node<E> nextNode = selectedNode.next;        //Assign the next node with selectednode's next node unlinking the selectedNode
         previousNode.next = nextNode;               //assign the selectedNode with nextNode
         nextNode.previous = previousNode;           //relink the nodes in the list
         size--;                                                  //decrement the size of the list
         return selectedNode.element;                             //return the removed node
      }
   }
   
   public String toString() {                                  //turn this linked list into a string
      StringBuilder result = new StringBuilder("[");           //Initialize a new StringBuilder result to store the output string with a open bracket
      
      Node<E> current = head;                                  //Initialize a new node current with the head node
      for(int listIndex = 0; listIndex < size; listIndex++) {  //for loop to traverse the list
         result.append(current.element);                       //append the current element to the string
         current = current.next;                               //increment to the next element
         if(current != null) {                                 //if the next element is not the end of the list
            result.append(", ");                               //append a comma and space
         }
         else {                                                //otherwise
            result.append("]");                                //append a close bracket
         }
      }
      
      return result.toString();                                //return the build string
   }
   
   public void clear() {            //clear method to clear the list
      size = 0;                     //set size to 0
      head = tail = null;           //set head and tail pointer to null. garbage collector should handle the rest.
   }
   
   public boolean contains(Object e) {                //Contains method for determining whether the linked list has a particular object
      boolean isInList = false;                       //Initialize boolean isInList to false for testing the list
      Iterator<E> linkedListIterator = iterator();    //Initialize a new Iterator to quickly traverse the linked list
      
      while(linkedListIterator.hasNext()) {           //Traverse the linked list while its iterator still has elements
      
         E currentElement = linkedListIterator.next();//Assign new variable currentElement with the next element in the iterator
         
         if(e == null) {                  //if the element being searched for is null branch to avoid nullPointerExceptions
            if(currentElement == null) {  //If the current element in the list is null
               isInList = true;           //null is contained in the list
               break;                     //break from the loop
            }
         }
         else {                           //Otherwise nullPointerException shouldn't happen
            if(currentElement.equals(e)){ //So compare using the equals method instead, if the object is in the list
               isInList = true;           //the object is contained in the list
               break;                     //break from the loop
            }
         }
      }
      
      return isInList;     //return isInList to caller
      
   }
   
   public E get(int index) {                    //get method to return the element at the specified index
      if(index >= size() || index < 0)          //if the input index is out of bounds for the size of this linked list
         throw new IndexOutOfBoundsException(); //throw a new IndexOutOfBoundsException
      
      Iterator<E> linkedListIterator = iterator();    //Initialize a new Iterator to quickly traverse the linked list
      
      while(index > 0) {            //While the index is greater than 0
         linkedListIterator.next(); //shred through the list
         index--;                   //decrement index
      }
      
      return linkedListIterator.next();   //return the remaining object at index 0
   }
   
   public int indexOf(Object e) {                        //indexOf method to search the list for the input object and return the first index it occurs at in the list
      Iterator<E> linkedListIterator = iterator();    //Initialize a new Iterator to quickly traverse the linked list       
      int index = 0;                                  //Initialize a new integer variable index to 0 for the current index in the list
      int outputIndex = -1;                           //Initialize outputIndex to -1 in case the object is not found
      
      while(linkedListIterator.hasNext()) {              //Traverse the linked list iterator while it still has elements
         E currentElement = linkedListIterator.next();   //Assign new variable currentElement with the next element in the iterator
         
         if(e == null) {                     //if the element being searched for is null branch to avoid nullPointerExceptions
            if(currentElement == null){     //If the current element in the list is null
               outputIndex = index;          //Assign outputIndex with the current index
               break;                        //break from the loop
            }
         }
         else{                               //otherwise nullPointerExceptions are avoided
            if(currentElement.equals(e)){    //If the current element equals the input object
               outputIndex = index;          //assign outputIndex with the current index
               break;                        //break from the loop
            }
         }
         index++;       //increment index
      }
      
      return outputIndex;  //return the outputIndex to caller, if no instance of input object found returns -1
   }
   
   public int lastIndexOf(E e) {                   //lastIndexOf method traverses the entire list looking for the last occurence of the input object in the list
      Iterator<E> linkedListIterator = iterator();    //Initialize a new Iterator to quickly traverse the linked list       
      int index = 0;                                  //Initialize a new integer variable index to 0 for the current index in the list
      int outputIndex = -1;                           //Initialize outputIndex to -1 in case the object is not found
      
      while(linkedListIterator.hasNext()) {              //Traverse the linked list iterator while it still has elements
         E currentElement = linkedListIterator.next();   //Assign new variable currentElement with the next element in the iterator
         
         if(e == null) {                     //if the element being searched for is null branch to avoid nullPointerExceptions
            if(currentElement == null){     //If the current element in the list is null
               outputIndex = index;          //Assign outputIndex with the current index
            }
         }
         else{                               //otherwise nullPointerExceptions are avoided
            if(currentElement.equals(e)){    //If the current element equals the input object
               outputIndex = index;          //assign outputIndex with the current index
            }
         }
         index++;       //increment index
      }
      
      return outputIndex;  //return the outputIndex to caller, if no instance of input object found returns -1
   }
   
   public E set(int index, E e) {
       if (index < 0 || index >= size) {
           throw new IndexOutOfBoundsException();
       }
    
       Node<E> current;
    
    // Optimization: start from head or tail depending on index
       if (index < size / 2) {
           current = head;
           for (int i = 0; i < index; i++) {
               current = current.next;
           }
       } else {
           current = tail;
           for (int i = size - 1; i > index; i--) {
               current = current.previous;
           }
       }

       E oldElement = current.element; // Store the old element
       current.element = e; // Replace the element
    
       return oldElement; // Return the old element
   }

   
   public Iterator<E> iterator() {   //concrete iterator method to return a custom iterator for this structure
      return new LinkedListIterator(); //create a new TestListIterator for this list and return
   }
   
   private class LinkedListIterator implements java.util.Iterator<E> {  //custom iterator object for this data structure
      private Node<E> current = head;     //Initialize a new node current to the head of this list
      
      public boolean hasNext() {    //hasNext method tells caller if iterator still has elements
         return (current != null);  //return the comparison current != null
      }
      
      public E next() {             //next method returns the next element in the list iterator to caller
         E e = current.element;     //return the current element
         current = current.next;    //increment to the next element
         return e;                  //return the picked element
      }
      
   }
   
   private static class Node<E> {   //private static node class to act as elements in the double linked list
      E element;                    //reference of type E element that is contained in this node
      Node<E> next;                 //reference of Node<E> for the next node in the list
      Node<E> previous;             //reference of Node<E> for the previous node in the list
   
      public Node(E element) {      //argumented constructor for a node
         this.element = element;    //assign this list element with the input element
      }   
   }   

}