import java.util.*;

class Graph {

  Map<Integer, Set<Integer>> edgeMap;

  Graph() {
    edgeMap = new HashMap<>();
  }

  void addEdge(int a, int b) {
    edgeMap.putIfAbsent(a, new HashSet<>());
    edgeMap.putIfAbsent(b, new HashSet<>());
    edgeMap.get(a).add(b);
    edgeMap.get(b).add(a);
  }

  List<String> getAllPaths(int startNode) {
    List<String> allPaths = new ArrayList<>();
    Set<Integer> processed = new HashSet<>();
    StringBuilder sb = new StringBuilder();

    dfs(startNode, processed, sb, allPaths);
    return allPaths;
  }

  private void dfs(int node, Set<Integer> processed, StringBuilder sb, List<String> allPaths) {
    processed.add(node);
    int len = sb.length();

    if (sb.length() > 0) sb.append(" -> ");
    sb.append(node);

    boolean isUnvisited = false;
    for (int neighbor : edgeMap.getOrDefault(node, Collections.emptySet())) {
      if (!processed.contains(neighbor)) {
        isUnvisited = true;
        dfs(neighbor, processed, sb, allPaths);
      }
    }

    if (!isUnvisited) {
      allPaths.add(sb.toString());
    }

      sb.setLength(len);
      processed.remove(node);
  }

  public boolean hasCycle() {
    Set<Integer> visited = new HashSet<>();

    for (int start : edgeMap.keySet()) {
      if (!visited.contains(start)) {
        if (bfs(start, visited)) {
          return true;
        }
      }
    }

    return false;
  }

  private boolean bfs(int start, Set<Integer> visited) {
    Queue<int[]> queue = new LinkedList<>();
    queue.offer(new int[]{start, -1});
    visited.add(start);

    while (!queue.isEmpty()) {
      int[] current = queue.poll();
      int node = current[0];
      int parent = current[1];

      for (int neighbor : edgeMap.getOrDefault(node, Collections.emptySet())) {
        if (!visited.contains(neighbor)) {
          visited.add(neighbor);
          queue.offer(new int[]{neighbor, node});
        } else if (neighbor != parent) {
          return true;
        }
      }
    }

    return false;
  }

  public static void main(String[] args) {
    Graph g = new Graph();
    g.addEdge(1, 2);
    g.addEdge(2, 5);
    g.addEdge(2, 3);
    g.addEdge(3, 6);
    g.addEdge(3, 4);
    g.addEdge(3, 7);
    g.addEdge(5, 1);

    System.out.println(g.getAllPaths(1));

    System.out.println(g.hasCycle());

  }

}
