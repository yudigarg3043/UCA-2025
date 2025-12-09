/**
 * Represents a Stack using a Linked List.
 */
public class StackUsingLinkedList {

  /**
   * Represents a node in the linked list.
   */
  class Node {
    /**
     * The data stored in the node.
     */
    int data;

    /**
     * Reference to the next node.
     */
    Node next;

    /**
     * Constructor to initialize the node with value.
     *
     * @param val The value to be stored in the node
     */
    Node(int val) {
      this.data = val;
      this.next = null;
    }
  }

  /**
   * Refenrence to the top node of the Stack.
   */
  private Node top;

  /**
   * Constructor to initialize the Stack.
   */
  public StackUsingLinkedList() {
    top = null;
  }

  /**
   * Pushes a value onto the stack.
   *
   * @param val The value to be pushed onto the stack
   */
  public void push(int val) {
    Node newNode = new Node(val);
    newNode.next = top;
    top = newNode;
    System.out.println("Pushed: " + val);
  }

  /**
   * Pops a value from the Stack.
   *
   * @return The value popped from the Stack or -1 if Stack is empty
   */
  public int pop() {
    if (isEmpty()) {
      System.out.println("Stack is Empty");
      return -1;
    }
    int val = top.data;
    top = top.next;
    return val;
  }

  /**
   * Peeks at the top value of the Stack.
   *
   * @return the top value of the Stack or -1 if the Stack is empty
   */
  public int peek() {
    if (isEmpty()) {
      System.out.println("Stack is Empty");
    }
    return top.data;
  }

  /**
   * Checks whether the Stack is Empty.
   *
   * @return true if stack is empty, else false
   */
  public boolean isEmpty() {
    return top == null;
  }

  /**
   * Display all the values of the Stack.
   */
  public void display() {
    if (isEmpty()) {
      System.out.println("Stack is Empty");
    }
    Node temp = top;
    System.out.println("Stack Elements are: ");
    while (temp != null) {
      System.out.print(temp.data + " ");
      temp = temp.next;
    }
    System.out.println();
  }

  /**
   * Main method to Test Implementation.
   *
   * @param args Command-line arguments
   */
  public static void main(String[] args) {
    StackUsingLinkedList stack = new StackUsingLinkedList();
    stack.push(10);
    stack.push(20);
    stack.push(30);
    stack.display();
    System.out.println("Top Element is: " + stack.peek());
    System.out.println("Popped Element: " + stack.pop());
    stack.display();
  }
}
