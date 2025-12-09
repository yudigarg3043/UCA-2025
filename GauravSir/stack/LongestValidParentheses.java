import java.util.Stack;

/**
 * The code provides a method to compute the length of the longest valid parentheses substring
 * It uses stack based approach.
 */
public class LongestValidParentheses {

  /**
   * Returns the length of longest valid parentheses substring in the given input.
   *
   * @param s the input string consisting of '(' and ')' characters
   * @return the length of the longest valid parentheses substring
   */
  public static int isValid(String s) {
    Stack<Integer> stack = new Stack<>();
    int max = 0;

    for (int i = 0; i < s.length(); i++) {
      char ch = s.charAt(i);
      if (ch == '(') {
        stack.push(i);
      } else {
        stack.pop();
        if (stack.isEmpty()) {
          stack.push(i);
        } else {
          max = Math.max(max, i - stack.peek() - 1);
        }
      }
    }
    return max;
  }

  /**
   * Main method to run test cases.
   *
   * @param args Command-line arguments
   */
  public static void main(String[] args) {
    assert (isValid("(()") == 2);
    assert (isValid(")()())") == 4);
    assert (isValid("") == 0);
    assert (isValid("((()))") == 6);
    assert (isValid("(()(()))") == 8);
    assert (isValid("(((((((((())))))))))") == 20);
    assert (isValid("((((((((())))))))))") == 18);
  }

}
