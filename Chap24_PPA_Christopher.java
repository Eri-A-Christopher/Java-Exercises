//Program: Chapter 24 Programming Project Part A - MyList implementation
//Program Description: The primary purpose of this program is to implement default methods addAll, removeAll, retainAll, toArray(), and toArray(T[])
//to the MyList interface provided in Chapter 24 of Introduction to Java by David Liang. From there a concrete TestList class was made to make all of
//The methods concrete and perform a quick test of these five methods. Naturally the compiler also got mad at me for not implementing several other methods
//with overrides so this is a bit overdeveloped and more robust than intended.
//Input: Hypothetically any, although a hardcoded array is used for these purposes
//Output: Hypothetically any, but the testbench uses java console outputs

import java.util.Collection;              //Import collection for Mylist to inherit from
import java.util.Iterator;                //Import iterator to define iterators for custom structures
import java.util.NoSuchElementException;  //Import NoSuchElementException for oodles of bounds checks with lists
import java.util.Random;                  //Import Random for making a nice little test bench
import java.util.Arrays;                  //import Arrays to for easy conversion of Arrays to Collections

public class Chap24_PPA_Christopher {

   public static void main(String[] args) {  //Beginning of main method to test the MyList methods
   
      Random picker = new Random();    //Initialize a new random object for removeAll and retainAll testing
      //I just hardcoded an array of state names to pick from for this
      String[] states = {"Alabama", "Alaska", "Arizona", "Arkansas", "California", "Colorado", "Conneticut", "Delaware", "Florida", "Georgia", "Hawaii", "Idaho", "Illinois", "Inidiana", "Iowa", "Kansas", "Kentucky", "Louisian", "Maine", "Maryland", "Massachusetts", "Michiagan", "Minnesota", "Mississippi", "Missouri", "Montana", "Nebraska", "Nevada", "New Hampshire", "New Jersey", "New Mexico", "New York", "North Carolina", "North Dakota", "Ohio", "Oklahoma", "Oregon", "Pennsylvania", "Rhode Island", "South Carolina", "South Dakota", "Tennessee", "Texas", "Utah", "Vermont", "Virginia", "Washington", "West Virginia", "Wisonsin", "Wyoming"};
      
      System.out.print("Test List Initialization: Initial Capacity - 50, Current Size - ");  //Initializing a TestList object to hold Strings
      TestList<String> testListToRemove = new TestList<String>(); //Initialize new TestList object testListToRemove to hold objects to removeAll and retainAll
      TestList<String> testList = new TestList<String>(50);       //Initialize new TestList object testList to hold all 50 states then be modified
      System.out.println(testList.size());                        //Output the current size, both default and argumented constructors are tested here
      
      System.out.print("addAll and toArray() test for 50 states: "); //Beginning of the addAll and toArray() tests
      testList.addAll(Arrays.asList(states));         //Add the hardcoded string array to the list as individual string objects
      Object[] statesArray;                           //Create a new reference Object array statesArray to hold the toArray() test
      statesArray = testList.toArray();               //Assign statesArray with testList.toArray()'s result
      for(Object s: statesArray)                      //Enchanced for loop for statesArray
         System.out.print(s + ", ");                  //print each state followed by a comma
      System.out.println();                           //finally print a new line
      
      System.out.println("removeAll() and toArray(T[]) test for random list of 10 states: \n Random 10 states: ");   //Beginning of removeAll and toArray(T[]) tests
      for(int currentIndex = 0; currentIndex < 10; currentIndex++)   //iterate through listToRemove for 10 objects
         testListToRemove.add(0, states[picker.nextInt(50)]);        //Randomly pick 10 states from the list of 50
         
      String[] testArray = new String[10];            //Initialize new stringArray testArray with size 10 to hold the toArray(T[]) test
      testArray = testListToRemove.toArray(testArray);//Assign testArray with testListToRemove(toArray(String[] testArray))'s result
      for(String s: testArray)                        //Enchanced for loop to iterate through testArray
         System.out.print(s + ", ");                  //print each state to remove followed by a comma
      System.out.println();                           //finally print a new line
      System.out.print("List with states removed: "); //Perform the removeAll test
      testList.removeAll(Arrays.asList(testArray));   //removeAll of the picked states
      statesArray = testList.toArray();               //assign statesArray with the testList.toArray()'s result
      for(Object s: statesArray)                      //enhanced for loop to iterate through statesArray
         System.out.print(s + ", ");                  //print the updated list of states each followed by a comma
      
      System.out.println();                           //finally print a new line
         
      for(int currentIndex = 0; currentIndex < 10; currentIndex++)   //For ten elements in the testListToRemove list
         testListToRemove.set(0, states[picker.nextInt(50)]);        //randomly pick 10 new states and test the set method
         
      testList.clear();                         //clear the list
      testList.addAll(Arrays.asList(states));   //Reinitialize the list with all 50 states
      
      System.out.print("States to retain for retainAll test: ");  //beginning of retainAll test
      testArray = testListToRemove.toArray(testArray);            //assign testArray with testListToRemove.toArray(testArray)'s result
      for(String s: testArray)                                    //Enchanced for loop to iterate through testArray
         System.out.print(s + ", ");                              //print each state to retain followed by a comma
      System.out.println();                                       //finally print a new line
      System.out.print("List with states retained: ");             //perform retainAll test
      testList.retainAll(Arrays.asList(testArray));               //retainAll of the picked states
      statesArray = testList.toArray();                           //assign statesArray with the testList.toArray()'s result
      for(Object s: statesArray)                                  //Enchanced for loop to iterate through statesArray
         System.out.print(s + ", ");                              //print the updated list of states each followed by a comma
      
   }
}

class TestList<E> implements MyList<E> {

   private final int INITIAL_CAPACITY = 16; //Initialize private final integer constant INITIAL CAPACITY for the default constructor
   private E[] data;   //Initialize E array reference to hold data in this list
   private int size;   //Initialize integer reference size for the size of the list
   
   @SuppressWarnings("unchecked")                             //Annotation to shut compiler up
   public TestList() { data = (E[]) (new Object[INITIAL_CAPACITY]); } //Default constructor initializes an array of size INITIAL CAPACITY to holkd objects
   
   @SuppressWarnings("unchecked")                             //Annotation to shut compiler up
   public TestList(int initialCapacity) { data = (E[]) (new Object[initialCapacity]); } //Constructor for a specific length list initializes new object array with input size as integer
   
   @SuppressWarnings("unchecked")                             //Annotation to shut compiler up
   private void ensureCapacity() {                            //private ensureCapacity method to dynamically grow the array to fit more data
      if (size >= data.length) {                               //If the current size is greater then the length of the data
         E[] newData = (E[]) (new Object[data.length * 2]);    //create a new object array of twice the size cast to this generic type
         System.arraycopy(data, 0, newData, 0, size);          //call arraycopy to copy the old data into the new larger array
         data = newData;                                       //assign this object's data array with newdata
      }
   }   
   
   private void checkIndex(int index) {            //private checkIndex method to ensure valid index
      if(index < 0 || index >= size)               //If the index is out of bounds
         throw new IndexOutOfBoundsException();     //throw an index out of bounds exception
   }
   
   @Override
   public int size() { return this.size; }         //simple getter method for this list's size
   
   @Override
   public void add(int index, E e) {               //add is concrete implementation of the add method to insert an eelement at specified index
      if(index < 0 || index > size)               //If the index is out of bounds
         throw new IndexOutOfBoundsException();     //throw an index out of bounds exception
      ensureCapacity();                            //call ensure capacity to make sure there is room in the list
      
      for(int currentIndex = size - 1; currentIndex >= index; currentIndex--) //Iterate through the list backwards
         data[currentIndex + 1] = data[currentIndex]; //Shift each element to the right one index to make space for the insertion
      
      data[index] = e;     //Insert the element at the specified index
      size++;              //increment size
      
   }
   
   @Override
   public E get(int index) {  //Concrete get method to return the element at the specified index
      checkIndex(index);      //call check index to ensure valid index
      return data[index];     //return the data at the specified index
   }
   
   @Override
   public int indexOf(Object e) {                                       //concrete implementation of the indexOf method to return the index of the specified element
      
      for(int currentIndex = 0; currentIndex < size; currentIndex++) {  //Iterate through the list
         if(e == null) {                     //If the value being searched for is null
            if(data[currentIndex] == null) { //If there is a null value in the data array
               return currentIndex;          //return the current index
            }
         }
         else if(e.equals(data[currentIndex])) {   //Otherwise if the input element equals an element in the list
            return currentIndex;                   //return the current index
         }
      
      }
      return -1;  //Otherwise return -1 to indicate the element was not found
   
   }
   
   @Override
   public int lastIndexOf(E e) {                                              //Concrete implementation of lastIndexOf method
      for(int currentIndex = size - 1; currentIndex >= 0; currentIndex--) {   //Iterate through the list backwards
         if(e == null) {                              //If the input is null
            if(data[currentIndex] == null) {          //and if the value at the current index is null
               return currentIndex;                   //return the current index
            }
         }
         else if(e.equals(data[currentIndex])) {      //Otherwise if the input object equals an object in the data structure
            return currentIndex;                      //return currentIndex
         }
      }
      
      return -1;           //Otherwise return -1 to signify object was not found
   }
   
   @Override
   public E remove(int index) {     //Concrete implementation of remove method
      checkIndex(index);            //call checkindex to ensure index is in bounds
      
      E e = data[index];            //pick the element to be removed out of the data structure and assign to temp variable
      
      for(int currentIndex = index; currentIndex < size - 1; currentIndex++)  //Traverse the list for one less element
         data[currentIndex] = data[currentIndex + 1];                         //Shift each element to the left one index
         
      data[size - 1] = null;     //Delete the empty entry at the end
      size--;                    //decrement the list size
      return e;                  //return the plucked object
   }
   
   @Override
   public E set(int index, E e) {      //Concrete implementation of set method
      checkIndex(index);               //Call check index to ensure index is in bounds
      E replacedElement = data[index]; //Assign new reference replacedElement with the element to be replaced
      data[index] = e;                 //replace the element in the data array
      return replacedElement;          //return the replaced element
   }
   
   @Override
   @SuppressWarnings("unchecked")                     //Silence that compiler. I'm an apprentice wizard, I know what I'm casting
   public void clear() {                                    //Concrete implementation of clear method
      E[] newData = (E[]) (new Object[INITIAL_CAPACITY]);    //create a new empty object array of default size cast to this generic type
      data = newData;                                        //assign this object's data array with newdata
      size = 0;                                              //Assign the cleared list with size 0                             
   }
   
   @Override
   public boolean contains(Object e) {                                  //concrete implementation of the contains method
      for(int currentIndex = 0; currentIndex < size; currentIndex++) {  //For loop to iterate through the list
         if(e == null) {                        //If the input object is null
            if(data[currentIndex] == null)      //and if there is a null object in the data structure
               return true;                     //return true
         }
         else if(e.equals(data[currentIndex]))  //Otherwise if the input object equals an object in the data array
            return true;                        //return true
      }
      return false;                             //Otherwise the object was not found return false
   }
   
   @Override
   public Iterator<E> iterator() {   //concrete iterator method to return a custom iterator for this structure
      return new TestListIterator(); //create a new TestListIterator for this list and return
   }
   
   private class TestListIterator implements java.util.Iterator<E> { //Custom iterator for this list
      
      private int currentIndex = 0;    //Initialize the current index to 0
      private int lastReturn = -1;   //Initialize private integer lastReturned to keep track of the last returned for remove()
      
      public boolean hasNext() {       //hasNext method returns true if the iterator still has elements to traverse.
         return (currentIndex < size); //return the result of the comparison currentIndex < size
      }
      
      public E next() {
         if (!hasNext())
            throw new NoSuchElementException(); // Always throw if no element is left
   
         lastReturn = currentIndex;    //set lastReturn to the current index
         E output = data[currentIndex];//Get the element at the current index
         currentIndex++;//Increment the index to point to the *next* element
         return output; //Return the retrieved element
      }
      
      public void remove() {     //Remove method for quickly removing an element from the iterator
         if (lastReturn == -1) {                   //If the last return is -1
             throw new IllegalStateException(); //throw IllegalStateException()
         }
        
         TestList.this.remove(lastReturn);   // Call the list's own remove method using the index of the last element returned by next()
         currentIndex = lastReturn;          // Since an element was removed, all subsequent elements shifted left. adjust the currentIndex back one position. 
         lastReturn = -1;                    // Invalidate lastRet so remove() can't be called twice for the same next() call
     }
   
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