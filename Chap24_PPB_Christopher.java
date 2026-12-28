//Program: Chapter 24 Programming Project part B Linked List implementation
//Program Description: This program is an attempt at implementing a custom linked list structure using the MyList interface made in the preceding part of
//this chapter's project. From there we perform a test to demonstrate the contains(E e), get(int index), indexOf(E e), lastIndexOF(E e), and set(int index, E e)
//methods.
//Input: Hypothetically any, although a hardcoded array is used for these purposes
//Output: Hypothetically any, but the testbench uses java console outputs

import java.util.Collection;  //Import collection for MyList to inherit from
import java.util.Iterator;    //Import iterator for creating custom iterator classes
import java.util.Random;      //Import Random for randomly picking elements for test program

public class Chap24_PPB_Christopher {

   public static void main(String[] args) {     //Beginning of testbench for MyLinkedListExtra
   
      Random picker = new Random();             //Assign new random object picker to randomly pick from the hardcoded name array
      
      //I hardcoded a name string fro this one
      String[] names = {"Alfred", "Bill", "Carey", "Devyn", "Elliot", "Francis", "Gilbert", "Hilary", "Ingrid", "Jackson"};
      
      MyLinkedListExtra<String> testList = new MyLinkedListExtra<>();   //Testing initializing a new list
      
      for(int currentIndex = 0; currentIndex < 20; currentIndex++)      //Iterate through the list for 20 nodes
         testList.add(names[picker.nextInt(10)]);                       //randomly pick names from the name array
      System.out.print("get test printing list: ");                     //begin get test
      for(int currentIndex = 0; currentIndex < 20; currentIndex++)      //Iterate through the list
         System.out.print(testList.get(currentIndex) + ", ");           //print the contents of the list using get
      System.out.println();                                             //print a new line
      System.out.print("contains test, does list contain \"Carey\": " + testList.contains("Carey") + "\n"); //print a line to test the contains method
      System.out.print("indexOf test, does index of \"Carey\": " + testList.indexOf("Carey") + "\n");       //print a line to test the indexOf method
      System.out.print("lastIndexOf test, does index of \"Carey\": " + testList.lastIndexOf("Carey") + "\n");//print a line to test the lastIndexOf method
      System.out.print("set test printing list after set(5, \"Billy-Bob\"): \n");                           //Test the set method by making the value at index 5 "Billy-bob"
      testList.set(5, "Billy-Bob");                                  //call the set method
      for(int currentIndex = 0; currentIndex < 20; currentIndex++)   //Iterate through the list
         System.out.print(testList.get(currentIndex) + ", ");        //Print the contents of the modified list
      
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

class MyLinkedListExtra<E> extends MyLinkedList<E> {
   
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
   
   public E set(int index, E e) {   //set method for setting a particular node to the input value
      add(index, e);                //add the element at that index
      E removed = get(index + 1);   //pluck the replaced element from the list
      remove(index + 1);            //remove the newly shifted element that took its place
      return removed;               //return the removed element
   }
   
}



/*This is the MyLinkedList class from Chapter 24 in David Liang's Intro to Java book, I didn't bother going through and commenting this bit.
I hope that's okay given I didn't write it.*/

abstract class MyLinkedList<E> implements MyList<E> {
   private Node<E> head;
   private Node<E> tail;
   private int size;
   
   public MyLinkedList() {
   
   }
   
   public MyLinkedList(E[] elements) {
      for(int listIndex = 0; listIndex < elements.length; listIndex++)
         add(elements[listIndex]);
   }
   
   public int size() {return size;}
   
   public void addFirst(E e) {
      Node<E> newNode = new Node<>(e);
      newNode.next = head;
      head = newNode;
      size++;
      
      if(tail == null)
         tail = head;
   }
   
   public void addLast(E e) {
      Node<E> newNode = new Node<>(e);
      
      if(tail == null)
         head = tail = newNode;
      else {
         tail.next = newNode;
         tail = newNode;
      }
      
      size++;
   }
   
   public E removeFirst() {
      if(size == 0)
         return null;
      else {
         Node<E> temp = head;
         head = head.next;
         size--;
         if(head == null)
            tail = null;
         return temp.element;   
      }
   }
   
   public E removeLast() {
      if(size == 0)
         return null;
      else if(size == 1) {
         Node<E> temp = head;
         head = tail = null;
         size = 0;
         return temp.element;
      }
      else{
         Node<E> current = head;
         
         for(int listIndex = 0; listIndex < size - 2; listIndex++)
            current = current.next;
            
         Node<E> temp = tail;
         tail = current;
         tail.next = null;
         size--;
         return temp.element;
      }
   }
   
   public E getFirst() {
      if(size == 0)
         return null;
      else
         return head.element;
   }
   
   public E getLast() {
      if(size == 0)
         return null;
      else
         return tail.element;
   }
   
   public void add(int index, E e) {
      if(index == 0)
         addFirst(e);
      else if(index >= size)
         addLast(e);
      else {
         Node<E> current = head;
         for(int i = 1; i < index; i++)
            current = current.next;
         Node<E> temp = current.next;
         current.next = new Node<>(e);
         (current.next).next = temp;
         size++;
      }
   }
   
   public E remove(int index) {
      if (index < 0 || index >= size)
         return null;
      else if(index == 0)
         return removeFirst();
      else if(index == size - 1)
         return removeLast();
      else {
         Node<E> previous = head;
         
         for(int listIndex = 0; listIndex < index; listIndex++)
            previous = previous.next;
         
         Node<E> current = previous.next;
         previous.next = current.next;
         size--;
         return current.element;
      }
   }
   
   public String toString() {
      StringBuilder result = new StringBuilder("[");
      
      Node<E> current = head;
      for(int listIndex = 0; listIndex < size; listIndex++) {
         result.append(current.element);
         current = current.next;
         if(current != null) {
            result.append(", ");
         }
         else {
            result.append("]");
         }
      }
      
      return result.toString();
   }
   
   public void clear() {
      size = 0;
      head = tail = null;
   }
   
   public java.util.Iterator<E> iterator() {
      return new LinkedListIterator();
   }
   
   private class LinkedListIterator implements java.util.Iterator<E> {
      private Node<E> current = head;
      
      public boolean hasNext() {
         return (current != null);
      }
      
      public E next() {
         E e = current.element;
         current = current.next;
         return e;
      }
      
   }
   
   private static class Node<E> {
      E element;
      Node<E> next;
   
      public Node(E element) {
         this.element = element;
      }   
   }   

}