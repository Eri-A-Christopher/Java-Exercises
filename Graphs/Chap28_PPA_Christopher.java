//Program: Chapter 28 Part 1 – Depth First Search Without Recursion
//Program Description: The primary purpose of this exercise was simply to implement a depth first search algorithm for an unweighted graph without a recursive element
//Inputs: Hypothetically any, but in this case a randomly generated set of vertexes for the graph
//Outputs: Hypothetically any, but in this case the test program outputs to the JVM console.

import java.util.*;  //Import java.util for list functionality

public class Chap28_PPA_Christopher {  //Beginning of public level class for test program
   
   public static void main(String[] args) {  //This test program is quite literally lifted from Listing 28.9 in David Liang's Introduction to Java Programming and Data Structures pp. 1086
      
      String[] vertices = {"Seattle", "San Francisco", "Los Angeles", "Denver", "Kansas City", "Chicago", "Boston", "New York", "Atlanta", "Miami", "Dallas", "Houston"};  //Hardcoded array of city names
      
      //Hardcoded array of edges
      int[][] edges = { {0, 1}, {0, 3}, {0, 5}, {1, 0}, {1, 2}, {1, 3}, {2, 1}, {2, 3}, {2, 4}, {2, 10}, {3, 0}, {3, 1}, {3, 2}, {3, 4}, {3, 5}, {4, 2}, {4, 3}, {4, 5}, {4, 7}, {4, 8}, {4, 10}, {5, 0}, {5, 3}, {5, 4}, {5, 6}, {5, 7}, {6, 5}, {6, 7}, {7, 4}, {7, 5}, {7, 6}, {7, 8}, {8, 4}, {8, 7}, {8, 9}, {8, 10}, {8, 11}, {9, 8}, {9, 11}, {10, 2}, {10, 4}, {10, 8}, {10, 11}, {11, 8}, {11, 9}, {11, 10} }; 
   
   
      Graph<String> graph = new UnweightedGraphWithNonrecursiveDFS<>(vertices, edges);                   //Initialize a new graph with the vertices and edges
      UnweightedGraphWithNonrecursiveDFS<String>.SearchTree dfs = graph.dfs(graph.getIndex("Chicago"));  //Start a new search tree beginning with the Chicago node
      
      java.util.List<Integer> searchOrders = dfs.getSearchOrder();   //Get the search order from the dfs search tree
      
      System.out.println(dfs.getNumberOfVerticesFound() + " vertices are searched in this DFS order:");  //Print to console the order vertices are searched
      for (int i = 0; i < searchOrders.size(); i++)                     //Iterate through each node
         System.out.print(graph.getVertex(searchOrders.get(i)) + " ");  //Output the vertex
      System.out.println();                                             //Print new line
      
      for (int i = 0; i < searchOrders.size(); i++)                     //Iterate through each node
         if (dfs.getParent(i) != -1)                                    //If there is a parent node
            System.out.println("parent of " + graph.getVertex(i) + " is " + graph.getVertex(dfs.getParent(i)));   //output the node and its parent
   }
   
}

class UnweightedGraphWithNonrecursiveDFS<V> extends UnweightedGraph<V> {   //UnweightedGraphWithNonrecursiveDFS is an extension of Liang's Unweighted Graph with a non-recursive depht first search algorithm

   //I don't know why I bothered with all the super class constructors, the compilor would have likely been fine if I stuck with the ones I actually used.
   
   protected UnweightedGraphWithNonrecursiveDFS() { super(); }						                                                //Call argless superclass constructor
   protected UnweightedGraphWithNonrecursiveDFS(V[] vertices, int[][] edges) { super(vertices, edges); }	                     //Call array vert and edge superclass constructor
   protected UnweightedGraphWithNonrecursiveDFS(List<V> vertices, List<Edge> edges) { super(vertices, edges); }               //Call ArrayList vert and edge superclass constructor
   protected UnweightedGraphWithNonrecursiveDFS(List<Edge> edges, int numberOfVertices) { super(edges, numberOfVertices); }   //Call ArrayList edge and number of vertices superclass constructor
   protected UnweightedGraphWithNonrecursiveDFS(int[][] edges, int numberOfVertices) { super(edges, numberOfVertices); }      //Call multi-dim array edge and number of vert superclass constructor 
   
   @Override //Obtaining a DFS tree starting from vertex V non-recursively
   public SearchTree dfs(int v) {
      
      List<Integer> searchOrder = new ArrayList<>(); //Initialize a new ArrayList cast as a List<Integer> for the search order
      int[] parent = new int[vertices.size()];      //Initialize a new integer array for parent nodes based on the vertex list's size
      
      Arrays.fill(parent, -1);      //Initialize all values in parent to -1
   
      boolean[] isVisited = new boolean[vertices.size()];   //Initialize a new boolean array the same size as the vertice list to keep track of visited nodes
      Stack<Integer> stack = new Stack<>();                 //Initialize a new Integer stack to hold the vertexes as they are traversed (this is how we avoid recursion)
      
      stack.push(v); //push the initial value onto the stack
      isVisited[v] = true; //mark the initial node as visited
      
      while(!stack.isEmpty()) {
         
         int current = stack.pop(); //initialize a current vertex pointer
         searchOrder.add(current);  //Addthe current vertex to the search order
         
         for(Edge e : neighbors.get(current)) { //Iterate through each neighbor
            int currentNeighbor = e.v;          //Initialize a new current neighbor pointer
            if(!isVisited[currentNeighbor]) {
               parent[currentNeighbor] = current; //The parent of the current neighbor is the current vertex
               isVisited[currentNeighbor] = true; //The current neighbor has been visited
               stack.push(currentNeighbor);       //Push that current neighbor onto the stack
            }
         }
      }
      
      return new SearchTree(v, parent, searchOrder); //return a new search tree using the stack method
      
   }
}



