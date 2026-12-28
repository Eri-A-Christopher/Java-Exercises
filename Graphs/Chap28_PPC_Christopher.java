//Program: Chapter 28 Part 3 - Loading a graph from a txt file
//Program Description: Program that loads a graph in from a .txt file and properly parses it into a new UnweightedGraph Object. 
//Then the user is prompted to enter two vertices and the program displays the shortest path before exiting.
//Inputs: Hypothetically any, but in this case a custom .txt file based on a format from the book
//Outputs: Hypothetically any, but in this case the test program outputs to the JVM console.

import java.io.BufferedReader;         //Import the BufferedReader class for Graph parsing
import java.io.FileReader;             //Import the FileReader class for Graph parsing
import java.io.File;                   //Import the File class for reading, creating, and saving files
import java.io.FileNotFoundException;  //Import FileNotFoundException to catch errors with Graphs that should be included with base program
import java.io.IOException;            //Import IO exception to catch errors with general IO
import java.util.*;                    //Import java.util for using some of the Arrays functionality. I might trim this down to a smaller import at the end.

public class Chap28_PPC_Christopher {  //Beginning of public level class for test program

   public static void main(String[] args) { // Beginning of test program for shortest vertex path
        
      Scanner keyboardInput = new Scanner(System.in); // Initialize a new scanner object for user input
      System.out.println("Please enter the name of the graph file (e.g., graph.txt) you wish to load then press return."); // Prompt user to enter a file name
      String graphName = keyboardInput.nextLine(); // Read a filename from the user

      ArrayList<ArrayList<Integer>> parsedGraphData = readGraph(graphName); // Read the graph file and store the parsed data in an ArrayList of ArrayList<Integer>
  
      if (parsedGraphData == null || parsedGraphData.isEmpty()) { // Check if the graph data was successfully loaded or if it is empty
         System.out.println("Could not load or parse graph data. Exiting."); // Display an error message to the user
         return; // Exit the main method if data loading failed
      }
  
      int numVertices = parsedGraphData.get(0).get(0); // Initialize an integer with the total number of vertices from the first line of the parsed data
  
      List<Integer> vertices = new ArrayList<>(); // Initialize a list to hold the vertices (0 to N-1)
      for (int i = 0; i < numVertices; i++) { // Loop to populate the list of vertices
         vertices.add(i); // Add the current index as a vertex
      }

      List<Edge> edges = new ArrayList<>(); // Initialize a list to store all the individual edges
  
      for (int i = 1; i < parsedGraphData.size(); i++) { // Iterate through the parsed data, skipping the first element (which is the vertex count)
         ArrayList<Integer> lineData = parsedGraphData.get(i); // Get the data for the current line (source vertex and its neighbors)
         if (lineData.isEmpty()) 
            continue; // Skip if the line is unexpectedly empty

         int u = lineData.get(0); // The source vertex is the first element in the line

         for (int j = 1; j < lineData.size(); j++) { // Iterate through the rest of the line's elements, which are the neighbors
            int v = lineData.get(j); // The target vertex
            edges.add(new Edge(u, v)); // Create a new Edge object and add it to the list of edges
         }
      }

      UnweightedGraph<Integer> graph = new UnweightedGraph<>(vertices, edges); // Instantiate the UnweightedGraph object using the list of vertices and the list of edges
  
      System.out.println("Graph loaded with " + graph.getSize() + " vertices."); // Confirm successful graph loading and display the vertex count
      System.out.println("Please enter the starting vertex (0 to " + (numVertices - 1) + "):"); // Prompt the user for the starting vertex
      int startVertex = keyboardInput.nextInt(); // Read the starting vertex from user input

      System.out.println("Please enter the ending vertex (0 to " + (numVertices - 1) + "):"); // Prompt the user for the ending vertex
      int endVertex = keyboardInput.nextInt(); // Read the ending vertex from user input
      keyboardInput.close(); // Close the scanner after all necessary input is read

      if (startVertex < 0 || startVertex >= numVertices || endVertex < 0 || endVertex >= numVertices) { // Validate that the entered vertices are within the graph's range
         System.out.println("Invalid vertex entered. Please enter a vertex within the range 0 to " + (numVertices - 1) + "."); // Display an error message for invalid input
         return; // Exit the main method due to invalid input
      }


      UnweightedGraph<Integer>.SearchTree searchTree = graph.bfs(startVertex); // Perform Breadth-First Search (BFS) starting from the start vertex, returning a search tree
  
      List<Integer> path = searchTree.getPath(endVertex); // Use the search tree to retrieve the shortest path (list of vertices) from the start to the end vertex

      if (path.isEmpty()) { // Check if the returned path list is empty (meaning no path was found)
         System.out.println("No path exists between " + startVertex + " and " + endVertex + "."); // Display the result that no path exists
      } 
      else { // Otherwise, If a path was found
         System.out.print("\nThe shortest path between " + startVertex + " and " + endVertex + " is: "); // Display the beginning of the path output
         
         for (int i = 0; i < path.size(); i++) { // Iterate through the list of vertices in the path
            System.out.print(path.get(i) + (i < path.size() - 1 ? " " : "")); // Print the current vertex, followed by a space unless it's the last element
         }
         
         System.out.println(); // Print a final newline character for clean formatting
      }
   }
       
   public static ArrayList<ArrayList<Integer>> readGraph(String fileName) { //readGraph is a general method for reading a Graph file into an arbitrary general ArrayList of ArrayList<String> that I totally just took from my final project. This is just a stupid useful lil method for my purposes
                                                                      
      File f;                                //Assign a reference File variable f
      FileReader fr;                         //Assign a reference FileReader variable fr
      BufferedReader br;                     //Assign a reference Buffered reader br
      ArrayList<ArrayList<Integer>> records;  //Assign a reference ArrayList<ArrayList<String>> records to contain the Graph

      f = new File("Graph" + ".txt");        //Create a new file with the input name to look in the program directory for matching Graph
      try {                            //Try/Catch block to look for the file
         fr = new FileReader(f);       //Initialize fr as a new FileReader object with Graphname.csv as the constructor argument
         br = new BufferedReader(fr);  //Initialize br as a new BufferedReader with the preceding FileReader as the constructor argument
         records = new ArrayList<>();  //Initialize records as a new ArrayList of ArrayList<String>
         String line;                  //Assign a reference for the current line of the .csv file
         
         //System.out.println("inside the try block");
         while((line = br.readLine()) != null) {   //While bufferedreader's line = the current line and is not the null pointer
         
            String[] stringValues = line.split(" ");        //We're going to handle all of the casting here to make our lives a little easier and split things up
            ArrayList<Integer> values = new ArrayList<>();  //Create a new ArrayList<Integer> to hold the values cast from the .txt file

            for (String s : stringValues) {        //Iterate through the entire line
               try {                               //try Catch to silence the compiler
                  values.add(Integer.parseInt(s)); //Add the next value using the parseInt method
               } 
               catch (NumberFormatException e) { // Handle cases where a part of the string is not a valid integer

               System.err.println("Skipping invalid number: " + s);  //Give the user an error message

               }
            }
            records.add(values);           //Add that Array List of Strings to the ArrayList of ArrayList<String>
            //System.out.println(records);   //This is just hear to be toggleable for testing.
         }
         return records;                  //Return the ArrayList<ArrayList<String>> once the end of the file is reached
      }
      catch(FileNotFoundException e) {    //If the file was not found catch a fileNotFoundException (I'll maybe make this more robust latewr)
      
      }
      catch(IOException e) {              //If there is a general IO error catch an IOException (O'll maybe make this more robust later) 
      
      }
      finally{                            //The compiler was getting mad if I put the return statement here. Revisit this if you have time.
      
      
      }
      
      return null;   //Otherwise if the process fails return the null pointer
   }
}
