public class DetectCycle {
  private boolean[] marked;
  private boolean cycle;


  public DetectCycle(Graph g) {
    this.marked = new boolean[g.V()];
    this.cycle = false;

    for (int v = 0; v < g.V(); v++) {
      if (!marked[v]) {
        dfs(g, v, v);
      }
    }
  }

  private void dfs(Graph g, int v, int parent) {
    marked[v] = true;

    for (int w : g.adj(v)) {
      if (!marked[w]) {
        dfs(g, w, v);
      } else if (w != parent) {
        cycle = true;
        return;
      }
    }
  }

  public boolean hasCycle() {
    return cycle;
  }

  public static void main(String[] args) {
    Graph g = new Graph(6);
    g.addEdge(0, 4);
    g.addEdge(0, 5);
    g.addEdge(0, 3);
    g.addEdge(0, 1);
    g.addEdge(1, 2);
    g.addEdge(2, 3);

    DetectCycle detector = new DetectCycle(g);
    assert detector.hasCycle() == true;
    System.out.println("Given Graph has Cycle? " + (detector.hasCycle() ? "yes" : "no"));
  }
}
