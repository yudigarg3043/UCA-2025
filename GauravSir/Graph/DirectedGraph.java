import java.util.LinkedList;

/**
 * Represents a directed graph.
 * A directed Graph consists of a set of vertices and a set of directed edges,
 * where each edge(v -> w) goes from a source vertex v to destination vertex w.
 */
public class DirectedGraph {
  private int V;
  private int E;
  private LinkedList<Integer>[] adj;

  /**
   * Initializes an empty Directed Graph with V vertices.
   * @param V the number of vertices.
   */
  public DirectedGraph(int V) {
    this.V = V;
    //Initializing the array. Size of array is number of vertices
    this.adj = new LinkedList[V];
    this.E = 0;
    for (int i = 0; i < V; i++) {
      //Initializing each adjacency List.
      this.adj[i] = new LinkedList<Integer>();
    }
  }

  /**
   * Adds a directed Edge from vertex v to vertex w.
   * @param v the tail vertex
   * @param w the head vertex
   */
  public void addEdge(int v, int w) {
    this.adj[v].add(w);
    this.E++;
  }

  /**
   * Returns a new Directed graph that is the reverse of this graph.
   * @return the reverse directed graph.
   */
  public DirectedGraph reverse() {
    DirectedGraph R = new DirectedGraph(V);
    for (int v = 0; v < V; v++) {
      for (int w : adj(v)) {
        R.addEdge(w, v);
      }
    }
    return R;
  }

  /**
   * Returns the number of vertices in this graph.
   * @return the number of vertices
   */ 
  public int V() {
    return this.V;
  }

  /**
   * Returns the number of edges in this graph.
   * @return the number of edges
   */
  public int E() {
    return this.E;
  }

  /**
   * Returns the vertices adjacent from vertex v.
   * @param v the vertex
   * @return the iterable collection of vertices adjacent from vertex v.
   */
  public Iterable<Integer> adj(int v) {
    return this.adj[v];
  }
}
