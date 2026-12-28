//Program: Chapter 19 Programming Project - Generics in Action
//Program Description: A simple implementation of three generic methods that handle ArrayLists of varying type. The first is a method that finds and
//removes duplicate entries within the list. The second is a method that shuffles the objects in the ArrayList into a random order. The third is a method
//that sorts the contained objects in ascending order. I also included a generic method for printing the list of numbers and a userPrompt method
//primarily to check that the list is a valid integer list with 10 elements containing at least 1 duplicate so every demonstration's validity is verifiable
//Inputs: Keyboard input through Java console (though this is just to test these methods should work with ArrayLists from any source)
//Outputs: The java console (though, once again this is just to test. These methods could easily be used in any manner of I/O)

import java.util.ArrayList;               //Import ArrayList to hold mutable lists of objects
import java.util.Random;                  //Import Random to generate random numbers for shuffling
import java.util.Scanner;                 //Import Scanner for system.in stream as well as reading the user list into the ArrayList
import java.util.InputMismatchException;  //Import InputMismatchException for ensuring integers are entered only
import java.util.zip.DataFormatException;     //Import DataFormatException for making sure the user enters the correct length list
import java.lang.Exception;               //Import Exception for a custom exception with input (no duplicates)

public class Chap19PP_Christopher {                   //Beginning of public level class Chap19PP_Christopher

   public static void main(String[] args) {           //Beginning of Main method
      
      Scanner keyboardInput = new Scanner(System.in); //Create a new Scanner object keyboardInput with the System input stream
      
      userPrompt(keyboardInput);               //Call the userPrompt method with the scanner object as the argument to read a line from the console
                                               //then demonstrate all methods
   
      //stringTest();         //This is just here because I was morbidly curious if the generic part of the code functioned correctly with non-numeric types
   }
   
   public static void stringTest(){          //beginning of the stringtest method to test with an ArrayList of strings
      
      Random namePicker = new Random();                                       //Initialize a new Random object namePicker to select names randomly for string test
      ArrayList<String> nameList = new ArrayList<String>();                   //Initialize a new String ArrayList to hold the chosen names
      
      String[] names = {"Andrew", "Beatrice", "Carl", "Dana", "Erdrick", "Francine", "Gary", "Hilary"}; //Initialize a hardcoded array of names. I just wanted
                                                                                                        //1) Distinct names alphabetically
                                                                                                        //2) Less than 10 to chose from to ensure duplicates
      for(int i = 0; i < 10; i++) {                   //simple for loop to generate a size() 10 ArrayList of names
         nameList.add(names[namePicker.nextInt(8)]);  //Add a randomly chosen name from String array names to the ArrayList
      }
      
      printGenericDemo(nameList);   //Run the demo for the ArrayList of Strings
      
   }
   
   public static void userPrompt(Scanner keyboardInput) {   //Beginning of userPrompt method
      
      boolean isValidInput = false;                               //Initialize isValidInput boolean to false for looping behavior
      Scanner buffer;                                             //Initialize a new reference Scanner object named buffer to split the input line into the ArrayList
      ArrayList<Integer> integerList;                             //Initialize a new ArrayList integerList for Integer objects
      
      while(isValidInput == false) { //Main check loop continue until isValidInput is true
         System.out.println("Please enter a list of only 10 integers, including duplicates, seperated by spaces then hit enter"); //Prompt user for a list of 10 integers that includes at least 1 duplicate element

            try {                                                                         //Try block for checking for a valid list with duplicates
               buffer = new Scanner(keyboardInput.nextLine());                            //Assign the buffer reference with a new Scanner using the next input line as the constructor argument
               integerList = new ArrayList<Integer>();
               
               while(buffer.hasNext())                                     //Inner loop attempts to empty the buffer until there are no more integers left.
                  integerList.add(buffer.nextInt());                       //Add the next integer token in the buffer to the integerList (InputMismatchException may be thrown here)
               
               if(integerList.size() != 10)                                                                       //If the ArrayList is not 10 elements
                  throw new DataFormatException();  //Throw an exception with the error message
               
               ArrayList<Integer> duplicateCheck = new ArrayList<Integer>(integerList);   //Initialize a new ArrayList that is a copy of integerList to ensure the input list does contain duplicates
               removeDuplicates(duplicateCheck);                                          //call removeDuplicates for the copy of integerList

               if(duplicateCheck.size() == integerList.size())  //if, after removing duplicates from the original list, the copy is still the same size as the original                          
                  throw new Exception(); //There were no duplicate elements, throw exception
               
            }
            catch(InputMismatchException e) {   //Catch clause for InputMismatchException
               System.out.println("Sorry, your list included an invalid value. Please enter only integer values. "); //Output an error message to the user stating they included a non-integer
               continue;                        //Restart outter loop
            }
            catch(DataFormatException e) {      //Catch clause for DataFormatException (used for listlength)
               System.out.println("Sorry, your list must have 10 elements. Please enter only 10 elements."); //Output an error message informing user their list need 10 elements
               continue;
            }
            catch(Exception e) {                //Catch clause for if no duplicates were in the list
               System.out.println("Sorry, your list didn't include any duplicates. Please enter an integer value at least twice."); //Output an error message informing user their list did not have duplicates
               continue;                        //Restart outter loop
            }
            
         
         isValidInput = true; //isValidInput is assigned true and the outter loop can end
                              //This can only be reached if the user input line passes all of the validity tests above
         buffer.close();         //Release the buffer scanner object's resources (I'm just trying to be better about remembering to do thi)
         printGenericDemo(integerList);   //Once a valid list of integers has been input, call the printGenericDemo method to demonstrate the methods created
      }
      
      keyboardInput.close();  //release the keyboardInput object's resources
      
      
   }
   
   public static <E extends Comparable<E>> void printGenericDemo(ArrayList<E> list) {  //Generic method to handle pulling up all of the methods and printing the appropriate labels in console
   
      System.out.print("           User Input List: ");  //Label this line as the input list
      printList(list);                                   //print the list and go to next line
      removeDuplicates(list);                            //call the removeDuplicates method
      System.out.print("List W/ Duplicates Removed: ");  //Label this line as the duplicate-emoved list
      printList(list);                                   //print the list w/o duplicates and go to the next line
      shuffle(list);                                     //call the shuffleList method
      System.out.print("      List After Shuffling: ");  //label this line for the shuffled list
      printList(list);                                   //print the shuffled list and go to the next line
      sort(list);                                        //call the sort method
      System.out.print(" List After Ascending Sort: ");  //label this line as the list sorted in ascending order
      printList(list);                                   //print the sorted list and return control to userPrompt (then main to terminate)
   
   }
   
   public static <E> void printList(ArrayList<E> list) { //Beginning of printList generic method for outputting ArrayLists to console
      for(int i = 0; i < list.size(); i++) {    //For loop to iterate over each element in the ArrayList
         System.out.print(list.get(i) + ", ");  //Output the current element plus a comma and space to the console
      }
      System.out.println();      //Output a new line before returning control to the caller
   } 
   
   public static <E> void shuffle(ArrayList<E> list) {   //Beginning of shuffle generic method for shuffling ArrayLists
      
      Random r = new Random();                  //make a new Random object for the sake of shuffling
      int pickIndex;
      
      for(int i = 0; i < list.size(); i++) {    //For loop iterating over each element in the list
         pickIndex = r.nextInt(list.size());
         E pick = list.get(i);                  //Assign the generic variable 'pick' with the element at index I to represent an element being picked out of the list
         list.remove(i);                        //remove that element from the list
         list.add(pickIndex, pick);//Add the element back into the list at a random index less than the size of the list.
      }                                         //(This ended up being really convenient behavior for indexes because random.nextInt(n) goes from 0 to n-1)
         
   }
   
   public static <E> ArrayList<E> removeDuplicates(ArrayList<E> list) { //Beginning of the removeDuplicates generic method for Arraylists
      
      for(int i = 0; i < list.size(); i++)                   //for loop to iterate over each element in the array list                                    
         for(int j = 0; j < list.size(); j++)                //for loop to iterate over each other combination of elements in the array list              
            if(i != j & list.get(i) == list.get(j)){         //If the element at index i is equal to the element at index j]                 
               list.remove(j);                               //remove the other item
               j--;                                          //Repeat iterating over this index because the list shifted down
            }
      return list;   //return the list with all duplicates removed
   }
   
   public static <E extends Comparable<E>> void sort(ArrayList<E> list) {  //Beginning of the sort generic method for ArrayLists
   
      E min;         //Initialize a generic reference variable min which will be determined by the type of the ArrayList
      int mindex;    //Initialize a reference integer 'mindex' to keep track of where the minimum element is in the ArrayList (sorry if portmanteaus aren't the most profession)
      
      for(int i = 0; i < list.size(); i++) { //For loop to iterate over each element in the array list
      
         min = list.get(i);   //each loop assign the element at index i to min
         mindex = i;          //record the index, i, of the i-th element
      
         for(int j = i + 1; j < list.size(); j++) {         //for loop to iterate over every unique combination of elements (i.e. {e-1, e-2} = {e-2, e-1})
            if(i != j & min.compareTo(list.get(j)) > 0) {   //if the compareTo method for min with the element at index j is greater than 0
               min = list.get(j);                           //assign this element as the new minimum
               mindex = j;                                  //record the index
            }
         }
         
         if(mindex != i) {                   //If at the end of the inner loop mindex has changed from i to some j
            list.remove(mindex);             //Remove the element at mindex
            list.add(mindex, list.get(i));   //Add the element at index i to the position at mindex
            list.remove(i);                  //remove the element at i
            list.add(i, min);                //replace that element with the recorded minimum element
         }
      }
   }
}