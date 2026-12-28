//Program: Chapter 28 Part 2 - Finding the components of a graph
//Program Description: Simple program that takes an input graph and determines which of the vertexes in the graph are connected
//In one way or another as a 'component'. Components include all duplicate elements, so a much simpler set of edges was chosen
//To ensure the program was actually seperating the components correctly
//Inputs: Hypothetically any, but in this case
//Outputs: Hypothetically any, but in this case the test program outputs to the JVM console.

import java.util.*;  //import java.util for lists and Arraylists

public class Chap28_PPB_Christopher {  //Beginning of public level class for test program

   public static void main(String[] args) { //This test program is quite literally lifted and lightly modified from Listing 28.9 in David Liang's Introduction to Java Programming and Data Structures pp. 1086
      
      String[] vertices = {"Seattle", "San Francisco", "Los Angeles", "Denver", "Kansas City", "Chicago", "Boston", "New York", "Atlanta", "Miami", "Dallas", "Houston"};  //Hardcoded array of city names
      
      //Hardcoded array of edges
      int[][] edges = { {0, 1}, {0, 2}, {2, 1}, {4, 5}, {5, 6}, {7, 8} };        //test component array (the original example only had 1 component)
   
   
      MyGraph<String> testGraph = new MyGraph<>(vertices, edges);                   //Initialize a new graph with the vertices and edges
      
      List<List<Integer>> connectedComps = testGraph.getConnectedComponents();   //Initialize a new List of List<Integer> and test the getConncetect Components method
      
      for(int i = 0; i < connectedComps.size(); i++) {   //For each list in the list of lists
      
         System.out.print("Component: [");               //Start a new component
         
         for(int j = 0; j < connectedComps.get(i).size(); j++) {  //For each element in the list
         
            System.out.print(connectedComps.get(i).get(j));       //Output that element
               
            if (j < connectedComps.get(i).size() - 1) {           //If the last element has not been reached
               System.out.print(", ");                            //Add a comma and space
            }
         }
         
         System.out.println("]");                                 //End a component with a closed bracket
         
      }
   }

}

class MyGraph<V> extends UnweightedGraph<V> {

   protected MyGraph() { super(); }						                                                //Call argless superclass constructor
   protected MyGraph(V[] vertices, int[][] edges) { super(vertices, edges); }	                     //Call array vert and edge superclass constructor
   protected MyGraph(List<V> vertices, List<Edge> edges) { super(vertices, edges); }               //Call ArrayList vert and edge superclass constructor
   protected MyGraph(List<Edge> edges, int numberOfVertices) { super(edges, numberOfVertices); }   //Call ArrayList edge and number of vertices superclass constructor
   protected MyGraph(int[][] edges, int numberOfVertices) { super(edges, numberOfVertices); }      //Call multi-dim array edge and number of vert superclass constructor 

   public List<List<Integer>> getConnectedComponents() {
   
      List<List<Integer>> components = new ArrayList<>(); //Initialize a new array list to hold the connected components
      int size = getSize();  //Initialize a new integer size to hold the size of this graph
      boolean[] isVisited = new boolean[size]; //Initialize a new boolean array the same size as the vertice list to keep track of visited nodes
      
      for(int index = 0; index < size; index++) {  //Iterate through each vertices in the graph
         if(!isVisited[index]) { //If the vertex at the index has not been visited
            List<Integer> component = new ArrayList<>(); //initialize a new component
            
            int[] parent = new int[size]; //Initialize a new integer array to track parents of nodes for a DFS
            Arrays.fill(parent, -1);      //Initialize all values to -1
            
            dfs(index, parent, component, isVisited); //perform a depth first search on that component
            
            components.add(component); //Add the component to the list            
         }
      }
      
      return components; //Return the component list to the caller
      
   }
   
}