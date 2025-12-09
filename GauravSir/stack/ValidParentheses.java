import java.util.Stack;

/**
 * This class provides a method to check if a string of parentheses is valid.
 */
public class ValidParentheses {

  /**
   * Checks if input string of parentheses is valid.
   *
   * @param s the input string containing parentheses charcters: {}, (), []
   * @return true if string is valid, else false
   */
  public static boolean isValid(String s) {
    Stack<Character> stack = new Stack<>();

    for (int i = 0; i < s.length(); i++) {
      char ch = s.charAt(i);
      if (ch == '(' || ch == '[') {
        stack.push(ch);
      } else if (ch == ')') {
        if (stack.isEmpty() || stack.peek() != '(') {
          return false;
        }
      } else if (ch == ']') {
        if (stack.isEmpty() || stack.peek() != ']') {
          return false;
        }
      }
    }
    return stack.isEmpty();
  }

  /**
   * Main method to run test cases and verify the correctness of this method.
   *
   * @param args Command-line arguments
   */
  public static void main(String[] args) {
    assert isValid("(()") == false : "Test 1 Failed";
    assert isValid(")()()()(") == false : "Test 2 Failed";
    assert isValid("()(()") == false : "Test 3 Failed";
    assert isValid("") == false : "Test 4 Failed";
    assert isValid("()()") == true : "Test 5 Failed";
    assert isValid("((()))") == true : "Test 6 Failed";
    assert isValid("((]") == false : "Test 7 Failed";
    assert isValid("([]") == true : "Test 8 Failed";
    assert isValid("([])") == true : "Test 9 Failed";
    assert isValid("[()]") == true : "Test 10 Failed";
    assert isValid("[([([])])]") == true : "Test 11 Failed";
    assert isValid("[(]") == false : "Test 12 Failed";
    assert isValid("[]()[]") == true : "Test 13 Failed";
    assert isValid("([([)]") == false : "Test 14 Failed";
    assert isValid("()()[][])") == false : "Test 15 Failed";
    assert isValid(")]([") == false : "Test 16 Failed";
    assert isValid("[])(][") == false : "Test 17 Failed";

  }
}
