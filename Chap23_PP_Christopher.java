// Copy the relevant subarray from array to auxArray
        // No need to copy the right half (if any remaining), 
    // because they are already in the correct place in auxArray, 
    // but in this implementation, the whole subarray was copied 
    // to auxArray before the merge, so this simplifies things.
    
    
    //Program: Chapter 23 Programming Project - Sorting Collections
//Program Description: A simple project demonstrating the efficiency and operation of sorting lists through the traditional merge sort 
//method along side some specifically targetting merge sorts to check for time complexity. The intent is to compare and contrast these 
//sorting methods to gain better insight into their optimal use cases.
//Inputs: Hypothetically any input could be used, but the test bench was implemented using Random (I'm not addicted to Random I swear)
//Outputs: Hypothetically any, but the testbench is outputting to the java console in this case

import java.util.List;     //Import list for the sorting methods to use for generic inheritance
import java.util.ArrayList;//Import ArrayList for the sorting methods to use for generic inheritance
import java.util.Random;   //Import Random for randomized test values

public class Chap23_PP_Christopher {   //Beginning of top public level test class for all underlying methods

   public static void main(String[] args) {  //Beginning of main with String array arguments accepted from console
   
   }

}

class MergeSort { //Beginning of Sorter wrapper class for sort methods. I figured the combination of a dynamic wrapper class and static generic methods would help make things as compact as possible.
   
   public static <E extends Comparable<? super E>> void mergeSort(List<E> list) {
        if(list == null || list.size() <=1) {   //Basic sanity check for: if the list isn't null or only has 0 or 1 element  
         return;                                //return after doing nothing
         }
         
        @SuppressWarnings("unchecked")                      //Silence the compiler and leave proper casting up to the coder
        E[] array = (E[]) list.toArray();                   //Convert generic List to generic Array for efficient indexing
       
        @SuppressWarnings("rawtypes")                       //Silence the compiler and leave proper casting up to the coder
        E[] auxArray = (E[]) new Comparable[array.length];  //Create the single auxiliary generic array (O(N) space, not O(N log N))
        
        mergeSortRecursive(array, auxArray, 0, array.length - 1); //Perform the recursive sort, passing the auxiliary array

        
        for (int i = 0; i < array.length; i++) {   //For each element in the newly sorted array
            list.set(i, array[i]);                 //replace each element in the input list with the corresponding element in the sorted array
        }
    }
   
   private static <E extends Comparable<? super E>> void mergeSortRecursive(E[] array, E[] auxArray, int low, int high) {
        
        if (low < high) { //If the lower index is less than the higher index (fails if equal)
        
            int mid = low + (high - low) / 2;                     //establish an element as a midpoint
            mergeSortRecursive(array, auxArray, low, mid);        //sort the left half of the array
            mergeSortRecursive(array, auxArray, mid + 1, high);   //sort the righ half of the array
            merge(array, auxArray, low, mid, high);               //Merge the two halves using the auxiliary array
        
        }
    }
    
    private static <E extends Comparable<? super E>> void merge(E[] array, int low, int mid, int high) {
    
        int n1 = mid - low + 1;  //Create an initial size for the left half list
        int n2 = high - mid;     //Create an initial size for the right half list

        List<E> L = new ArrayList<>(n1);  //Initialize a new left half list L
        List<E> R = new ArrayList<>(n2);  //Initialize a new right half list R

        for (int i = 0; i < n1; ++i)   //For the entire left list
            L.add(array[low + i]);     //Add the left half of the array
        for (int j = 0; j < n2; ++j)   //For the entire right list
            R.add(array[mid + 1 + j]); //Add the right half of the array

        
   }
   
   public static int partition(int[] list, int first, int last) {       //partition method for figuring the best pivot
   
      int pivot = list[first]; // Choose the first element as the pivot
      int low = first + 1; // Index for forward search
      int high = last; // Index for backward search
      
      while (high > low) {    //While the higher index is strictly bigger than the lower
      
         while (low <= high && list[low] <= pivot) //while the low index is <= the high index AND the element at the lower index is <= the pivot
            low++;                                 //increment the lower index
         
         while (low <= high && list[high] > pivot) //while the low index is <= the high index AND the element at the higher index is strictly greater than the pivot
            high--;                                //decrement the higher index
         
         if (high > low) {       //If high is still larger than low
         int temp = list[high];  //put the element at index high into a temp value
         list[high] = list[low]; //copy the largest element in the left side to the right side of the partition
         list[low] = temp;       //replace that previous element with the temporary value on the left side
         }
      }
   
      while (high > first && list[high] >= pivot)  //while the high index is strictly grater than the first index and the element at the high index is >= the pivot
         high--;                                   //decrement the higher index
      
      for (int i = low; i <= high; i++) {
        auxArray[i] = array[i];
       }
   
       int i = low;      // Index for the left half (in auxArray)
       int j = mid + 1;  // Index for the right half (in auxArray)
       int k = low;      // Index for the main array
   
       // Merge the two halves back into array[low..high]
       while (i <= mid && j <= high) {
           if (auxArray[i].compareTo(auxArray[j]) <= 0) {
               array[k] = auxArray[i];
               i++;
           } else {
               array[k] = auxArray[j];
               j++;
           }
           k++;
       }

    // Copy any remaining elements of the left half
    while (i <= mid) {
        array[k] = auxArray[i];
        i++;
        k++;
    }

      
      if (pivot > list[high]) {     //If the pivor is still greater than the element at the high index
         list[first] = list[high];  //Copy the element over to leftmost position in the right partition
         list[high] = pivot;        //Assign it as the new pivot
         return high;               //return the high value as the partition point
      }
      else {
         return first;              //Otherwise return the value occupying that index without replacement
      }
   }
}