class CountPath {
  public static int countPaths(int m, int n, int x, int y) {
    if (x == 0 && y == 0) return 0;
    return helper(m, n, x, y);
  }

  private static int helper(int m, int n, int x, int y) {
    if (x < 0 || y < 0) {
      return 0;
    }
    if (x == 0 && y == 0) {
      return 1;
    }

    int up = helper(m, n, x - 1, y);
    int left = helper(m, n, x, y - 1);

    return up + left;
  }

  public static void main(String[] args) {
  }
}
