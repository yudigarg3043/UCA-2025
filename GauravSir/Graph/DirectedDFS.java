import java.util.Stack;

/**
 * Implements DFS in directed graph.
 */
public class DirectedDFS {
  private boolean[] marked;
  private int[] edgeTo;
  private int s;

  /**
   * Initializes the DFS traversal from a source vertex.
   *
   * @param g the Directed Graph object.
   * @param s the source vertex.
   */
  public DirectedDFS(DirectedGraph g, int s) {
    this.marked = new boolean[g.V()];
    this.edgeTo = new int[g.V()];
    this.s = s;
    dfs(g, s);
  }

  /**
   * Recursive helper method that performs DFS.
   *
   * @param g The Directed Graph object.
   * @param v the Current Vertex.
   */
  private void dfs(DirectedGraph g, int v) {
    marked[v] = true;

    for (int w : g.adj(v)) {
      if (!marked[w]) {
        edgeTo[w] = v;
        dfs(g, w);
      }
    }
  }

  /**
   * Checks if a path exists from the source s to vertex v.
   *
   * @param v The Target Vertex.
   * @return true if connected, else false.
   */
  public boolean connected(int v) {
    return this.marked[v];
  }

  /**
   * Prints the path found from source s to vertex v.
   *
   * @param v The target vertex.
   */
  public void printPath(int v) {
    if (!connected(v)) return;

    Stack<Integer> path = new Stack<>();

    for (int w = v; w != s; w = edgeTo[w]) {
      path.push(w);
    }

    path.push(s);

    while (!path.isEmpty()) {
      System.out.print(path.pop() + " -> ");
    }
    System.out.println();
  }
}
