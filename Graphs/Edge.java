public class Edge { //Edge class from David Liang's Introduction to Java Programming and Data Structures pp. 1067
   int u;
   int v;
   
   public Edge(int u, int v) {
      this.u = u;
      this.v = v;
   }
   
   public boolean equals(Object o) {
      return u == ((Edge)o).u && v == ((Edge)o).v;
   }
}