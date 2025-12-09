import java.util.Stack;

/**
 * This Program helps to calculate the largest rectangle in a histogram.
 */
public class LargestRectangleInHistogram {

  /**
   * Calculates the largest rectangle area in a histogram.
   *
   * @param heights the array of bar heights.
   * @return the maximum rectangle area.
   */
  public static int calcLargestArea(int[] heights) {
    int n = heights.length;
    Stack<Integer> stack = new Stack<>();
    int maxArea = 0;
    for (int i = 0; i <= n; i++) {
      int curr = (i == n) ? 0 : heights[i];
      while (!stack.isEmpty() && curr < heights[stack.peek()]) {
        int height = heights[stack.pop()];
        int width = (stack.isEmpty()) ? i : i - stack.peek() - 1;
        int area = height * width;
        maxArea = Math.max(area, maxArea);
      }
      stack.push(i);
    }
    return maxArea;
  }

  /**
   * Test Cases for the algorithm.
   *
   * @param args Command-line arguments.
   */
  public static void main(String[] args) {
    assert (calcLargestArea(new int[]{2, 1, 5, 6, 2, 3}) == 10);
    assert (calcLargestArea(new int[]{2, 4}) == 4);
    assert (calcLargestArea(new int[]{1, 3, 1}) == 3);
    assert (calcLargestArea(new int[]{1, 2, 1}) == 3);
    assert (calcLargestArea(new int[]{5, 4, 3, 2, 1}) == 9);
    assert (calcLargestArea(new int[]{1, 2, 3, 4, 5}) == 9);
    assert (calcLargestArea(new int[]{2, 1, 2}) == 3);

  }
}
