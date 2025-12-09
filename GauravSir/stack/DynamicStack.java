/**
 * A Dynamic stack Implementation that resize itself as needed.
 */
public class DynamicStack {
  /**
   * Aarray to store stack.
   */
  private int[] stack;

  /**
   *Index of the top element.
   */
  private int top;

  /**
   *Current capacity of the stack.
   */
  private int capacity;

  /**
   *Constructs a Dynamic stack with initial capacity 2.
   */
  DynamicStack() {
    top = -1;
    capacity = 2;
    stack = new int[capacity];
  }

  /**
   *Pushes a value into stack.
   *
   * @param val the value to be pushed into stack
   */
  public void push(int val) {
    if (top == capacity - 1) {
      resize(capacity * 2);
    }
    stack[++top] = val;
  }

  /**
   * Pops a value from stack.
   *
   * @return the value popped from the stack, or -1 if the stack is empty
   */
  public int pop() {
    if (isEmpty()) {
      System.out.println("Stack is Empty");
      return -1;
    }
    int val = stack[top--];
    if (top + 1 <= capacity / 4 && capacity > 2) {
      resize(capacity / 2);
    }
    return val;
  }

  /**
   * Peeks at the top vakue of the stack without removing it.
   *
   * @return the top value of the stack or -1 if empty
   */
  public int peek() {
    if (isEmpty()) {
      System.out.println("Stack is Empty");
      return -1;
    }
    return stack[top];
  }

  /**
   * Check if stack is Empty.
   *
   * @return true if stack is empty else false
   */
  public boolean isEmpty() {
    return top == -1;
  }

  /**
   * Return the current size of stack.
   *
   * @return the size of stack
   */
  public int size() {
    return top + 1;
  }

  /**
   * Resizes the stack to a new capacity.
   *
   * @param newCapacity the new capacity of stack
   */
  private void resize(int newCapacity) {
    int[] newStack = new int[newCapacity];
    for (int i = 0; i <= top; i++) {
      newStack[i] = stack[i];
    }
    stack = newStack;
    capacity = newCapacity;
    System.out.println("Stack is Resized");
  }

  /**
   * Entry point of program.
   *
   * @param args Command-line arguments
   */
  public static void main(String[] args) {
    DynamicStack stack = new DynamicStack();
    for (int i = 1; i <= 10; i++) {
      stack.push(i);
      System.out.println("Pushed " + i);
    }
    System.out.println();
    while (!stack.isEmpty()) {
      System.out.println("Popped " + stack.pop());
    }
  }

}
