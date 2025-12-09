import java.util.Stack;

/**
 * This code provides a method to check whether a sequence of integres can be nested like
 * Matrioshka dolls.
 */
public class Matrioshkas {

  /**
   * Checks whether the given sequence of integer can be nested like Matrioshka dolls.
   *
   * @param num the sequence of integers to check
   * @return true if sequence is validly nested else false
   */
  public static boolean check(int[] num) {
    Stack<Integer> stack = new Stack<>();
    Stack<Integer> sumStack = new Stack<>();

    for (int i : num) {
      if (i < 0) {
        if (!stack.isEmpty() && Math.abs(i) >= Math.abs(stack.peek())) {
          return false;
        }
        stack.push(i);
        sumStack.push(0); // Track inner sum
      } else if (i > 0) {
        if (stack.isEmpty() || Math.abs(stack.peek()) != i) {
          return false;
        }
        int open = stack.pop();
        int innerSum = sumStack.pop();

        if (innerSum >= i) {
          return false;
        }

        if (!sumStack.isEmpty()) {
          sumStack.push(sumStack.pop() + i);
        }
      }
    }
    return stack.isEmpty();
  }

  /**
   * Main method to run test cases.
   *
   * @param args Command-line
   */
  public static void main(String[] args) {
    assert (check(new int[]{-9, -7, -2, 2, -3, -2, -1, 1, 2, 3, 7, 9}) == true);
    assert (check(new int[]{-9, -7, -2, 2, -3, -1, -2, 2, 1, 3, 7, 9}) == false);
    assert (check(new int[]{-9, -7, -2, 2, -3, -1, -2, 3, 2, 1, 7, 9}) == true);
    assert (check(new int[]{-100, -50, -6, 6, 50, 100}) == true);
    assert (check(new int[]{-100, -50, -6, 6, 45, 100}) == false);
    assert (check(new int[]{-10, -5, -2, 2, 5, -4, -3, 3, 4, 10}) == true);
    assert (check(new int[]{-9, -5, -2, 2, 5, -4, -3, 3, 4, 9}) == false);
    assert (check(new int[]{-10, -5, -3, 3, -1, 1, 5, -4, 4, 10}) == true);
    assert (check(new int[]{10}) == false);
    assert (check(new int[]{-10, 10}) == true);
    assert (check(new int[]{-10}) == false);
  }
}
