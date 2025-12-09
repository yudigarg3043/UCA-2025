import java.util.*;

//---------------------------------------------------------------------------------
//                            Easy Method(Rohit Sir)
//---------------------------------------------------------------------------------
class GraphAllPaths {

  Map<Integer, Set<Integer>> edgeMap;

  GraphAllPaths() {
    edgeMap = new HashMap<>();
  }

  void addEdge(int a, int b) {
    edgeMap.computeIfAbsent(a, e -> new HashSet<>()).add(b);
    edgeMap.computeIfAbsent(b, e -> new HashSet<>()).add(a);
  }

  List<String> getAllPaths(int startNode) {
    List<String> allPaths = new ArrayList<>();
    dfs(startNode, allPaths, new StringBuilder().append(startNode), null);

    return allPaths;
  }

  private void dfs(int startNode, List<String> allPaths, StringBuilder paths, Integer parentNode) {
    boolean isLeaf = true;

    for (Integer edgeNode : edgeMap.getOrDefault(startNode, new HashSet<>())) {
      if (edgeNode != parentNode) {
        isLeaf = false;
        dfs(edgeNode, allPaths, new StringBuilder(paths).append(" -> ").append(edgeNode), startNode);
      }
    }

    if (isLeaf) {
      allPaths.add(paths.toString());
    }
  }

  public boolean isCycleDetected() {
    Set<Integer> visited = new HashSet<>();

    for (int node : edgeMap.keySet()) {
      if (!visited.contains(node)) {
        if (dfsCycle(node, -1, visited)) {
          return true;
        }
      }
    }
    return false;
  }

  private boolean dfsCycle(int node, int parent, Set<Integer> visited) {
    visited.add(node);

    for (int neighbor : edgeMap.getOrDefault(node, Collections.emptySet())) {
      if (!visited.contains(neighbor)) {
        if (dfsCycle(neighbor, node, visited)) {
          return true;
        }
      } else if (neighbor != parent) {
        return true;
      }
    }
    return false;
  }

  public static void main(String[] args) {
    GraphAllPaths g = new GraphAllPaths();
    g.addEdge(1, 2);
    g.addEdge(2, 5);
    g.addEdge(2, 3);
    g.addEdge(3, 6);
    g.addEdge(3, 4);
    g.addEdge(3, 7);
    g.addEdge(5, 1);

    System.out.println(g.getAllPaths(1));

    System.out.println("Cycle Present: " + g.isCycleDetected());

  }
}
