import java.util.Queue;
import java.util.LinkedList;
import java.util.Stack;

public class DirectedBFS {
  private boolean[] marked; // Track Visited vertices
  private int[] edgeTo; // Reconstruct the path
  private int s; // source vertex

  /**
   * Constructor: Initiates the BFS from the source vertex.
   * @param g Directed Graph object.
   * @param s Starting vertex.
   */
  public DirectedBFS(DirectedGraph g, int s) {
    this.marked = new boolean[g.V()];
    this.edgeTo = new int[g.V()];
    this.s = s;
    bfs(g, s);
  }

  /** Private helper method to perform BFS.
   * @param g Directed Graph object.
   * @param v Starting vertex
   */
  private void bfs(DirectedGraph g, int v) {
    Queue<Integer> q = new LinkedList<>();
    q.add(v);
    marked[v] = true;

    while (!q.isEmpty()) {
      int w = q.poll();

      for (int z : g.adj(w)) {
        if (marked[z]) {
          marked[z] = true;
          edgeTo[z] = w;
          q.add(z);
        }
      }
    }
  }

  /**
   * Check if path exist from s to v.
   * @param v target vertex.
   * @return true if connected, else false.
   */
  public boolean connected(int v) {
    return this.marked[v];
  }

  /**
   * Prints the Shortest Path.
   * @param v target vertex.
   */
  public void printPath(int v) {
    if (!connected(v)) return;

    Stack<Integer> path = new Stack<>();
    for (int w = v; w != s; w = edgeTo[w]) {
      path.push(w);
    }

    while (!path.isEmpty()) {
      System.out.print(path.pop() + " -> ");
    }
    System.out.println();
  }
}
