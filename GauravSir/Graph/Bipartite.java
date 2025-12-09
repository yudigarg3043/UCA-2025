import java.util.Arrays;
import java.util.HashSet;

public class Bipartite {
  private boolean[] marked;
  private int[] color;
  private HashSet<Integer> setA;
  private HashSet<Integer> setB;

  public Bipartite(Graph g) {
    this.marked = new boolean[g.V()];
    this.color = new int[g.V()];
    this.setA = new HashSet<>();
    this.setB = new HashSet<>();

    Arrays.fill(color, -1);

    for (int v = 0; v < g.V(); v++) {
      if (!marked[v]) {
        color[v] = 0;
        dfs(g, v);
      }
    }
  }


  private void dfs(Graph g, int v) {
    marked[v] = true;

    if (color[v] == 0) {
      setA.add(v);
    } else {
      setB.add(v);
    }

    for (int w : g.adj(v)) {
      if (!marked[w]) {
        color[w] = 1 - color[v];
        dfs(g, w);
      }
    }
  }

  public void printSets() {
    System.out.println("Set 1 : " + setA);
    System.out.println("Set 2 : " + setB);
  }

  public static void main(String[] args) {
    Graph g1 = new Graph(6);

    g1.addEdge(0, 3);
    g1.addEdge(0, 4);
    g1.addEdge(1, 4);
    g1.addEdge(1, 5);
    g1.addEdge(2, 3);
    g1.addEdge(2, 5);

    Graph g2 = new Graph(7);

    g2.addEdge(0, 1);
    g2.addEdge(0, 5);
    g2.addEdge(0, 6);
    g2.addEdge(1, 3);
    g2.addEdge(2, 3);
    g2.addEdge(2, 4);
    g2.addEdge(4, 5);
    g2.addEdge(4, 6);

    Bipartite b1 = new Bipartite(g1);
    System.out.println("Graph 1 : ");
    b1.printSets();

    Bipartite b2 = new Bipartite(g2);
    System.out.println("Graph 2 : ");
    b2.printSets();
  }
}
