import java.util.HashMap;
import java.util.Stack;

/**
 * Converts infix expression to postfix.
 */
public class InfixToPostfix {
  /**
   * Converts an infix expression to its postfix equivalent.
   *
   * @param s the infix expression as a String
   * @return the postfix expression as a String
   */
  public static String toPostfix(String s) {
    HashMap<Character, Integer> map = new HashMap<>();
    map.put('*', 2);
    map.put('/', 2);
    map.put('+', 1);
    map.put('-', 1);

    StringBuilder res = new StringBuilder();
    Stack<Character> stack = new Stack<>();

    for (char ch : s.toCharArray()) {
      if (Character.isLetterOrDigit(ch)) {
        res.append(ch);
      } else if (ch == '(') {
        stack.push(ch);
      } else if (ch == ')') {
        while (!stack.isEmpty() && stack.peek() != '(') {
          res.append(stack.pop());
        }
        if (!stack.isEmpty() && stack.peek() == '(') {
          stack.pop();
        }
      } else {
        while (!stack.isEmpty() 
                && stack.peek() != '('
                && map.getOrDefault(ch, 0) <= map.getOrDefault(stack.peek(), 0)) {
          res.append(stack.pop());
        }
        stack.push(ch);
      }
    }
    while (!stack.isEmpty()) {
      res.append(stack.pop());
    }
    return res.toString();
  }

  /**
   * Main method to test the code conversion logic.
   *
   * @param args Comman-Line arguments
   */
  public static void main(String[] args) {
    assert (toPostfix("0*8-4*6+4/7*2").equals("08*46*-47/2*+"));
    assert (toPostfix("(3+(3+2)*(4+5+2)*(1+2-3/(1-2*(4+4))))-3*5")
        .equals("332+45+2+*12+31244+*-/-*+35*-"));
    assert (toPostfix("1+(2*3)*4").equals("123*4*+"));
    assert (toPostfix("(1+2)+3").equals("12+3"));
    assert (toPostfix("1+2*3").equals("123*+"));
    assert (toPostfix("1+2-3").equals("12+3-"));
    assert (toPostfix("1+2*3").equals("123*+"));
    assert (toPostfix("(1+2)/(3-4)").equals("12+34-/"));
    assert (toPostfix("((1+2)*(3-4)+5)/(6+7)").equals("12+34-*5+67+/"));
    assert (toPostfix("(1*(2+3+(4*5))+1)").equals("123+45*+*1+"));
    assert (toPostfix("(((1)))").equals("1"));
    assert (toPostfix("1").equals("1"));
    assert (toPostfix("(1+2)3").equals("12+3"));
    assert (toPostfix("(3/(2+5)+9*5-1/3)").equals("325+/95*+13/-"));
    assert (toPostfix("()").equals(""));
    assert (toPostfix("(3+2)*5").equals("32+5*"));
    assert (toPostfix("(3+2)*5").equals("32+5*"));
    assert (toPostfix("(3+2-4)*5").equals("32+4-5*"));
    assert (toPostfix("((3+2)-4)+9").equals("32+4-9+"));

  }
}
