class NQueens {
  public static int totalNQueens(int n) {
    boolean[][] mat = new boolean[n][n];
    int[] ans = new int[1];
    helper(mat, 0, 0, ans);
    return ans[0];
  }

  private static void helper(boolean[][] mat, int row, int count, int[] ans) {
    if (count == mat.length) {
      ans[0]++;
      return;
    }
    for (int i = 0; i < mat[0].length; i++) {
      if (isSafe(mat, row, i)) {
        mat[row][i] = true;
        helper(mat, row + 1, count + 1, ans);
        mat[row][i] = false;
      }
    }
  }

  public static boolean isSafe(boolean[][] mat, int row, int col) {
    for (int i = 0; i < mat.length; i++) {
      if (mat[i][col]) {
        return false;
      }
    }

    for (int i = row, j = col; i >= 0 && j < mat.length; i--, j++) {
      if (mat[i][j]) {
        return false;
      }
    }

    for (int i = row, j = col; i >=0 && j >=0; i--, j++) {
      if (mat[i][j]) {
        return false;
      }
    }
    return true;
  }

  public static void main(String[] args) {
  }
}
