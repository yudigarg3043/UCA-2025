import java.util.Stack;

/**
 * Implements Topological Sort using DFS for a Directed Graph.
 * The topological Order is the reverse postorder in which vertices are finished during DFS.
 */
public class TopologicalSort {
  private boolean[] marked;
  private Stack<Integer> reversePostOrder;

  /**
   * Initializes topological sort by performing dfs on the graph.
   * @param g DirectedGraph object.
   */
  public TopologicalSort(DirectedGraph g) {
    reversePostOrder = new Stack<>();
    marked = new boolean[g.V()];

    for (int i = 0; i < g.V(); i++) {
      if (!marked[i]) {
        dfs(g, i);
      }
    }
  }

  /**
   * Recursive DFS traversal.
   * @param g Direceted Graph object.
   * @param v Current Vertex.
   */
  private void dfs(DirectedGraph g, int v) {
    marked[v] = true;

    for (int w : g.adj(v)) {
      if (!marked[w]) {
        dfs(g, w);
      }
    }
    reversePostOrder.push(v);
  }

  /**
   * Returns the topological order of the graphs vertices.
   * @return Stack of vertices in topological order.
   */
  public Stack<Integer> order() {
    return this.reversePostOrder;
  }

  /**
   * Main method to test the code.
   * @param args
   */
  public static void main(String[] args) {
    DirectedGraph g = new DirectedGraph(7);
    g.addEdge(0, 5);
    g.addEdge(0, 2);
    g.addEdge(0, 1);
    g.addEdge(3, 6);
    g.addEdge(3, 5);
    g.addEdge(3, 4);
    g.addEdge(5, 2);
    g.addEdge(6, 4);
    g.addEdge(6, 0);
    g.addEdge(3, 2);

    TopologicalSort ts = new TopologicalSort(g);

    Stack<Integer> s = ts.order();

    while (!s.isEmpty()) {
      System.out.print(s.pop() + " ");
    }
  }
}
