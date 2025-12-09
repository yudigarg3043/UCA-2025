/**
 * A class representing a queue implementation using a linked list.
 */
public class QueueLinkedList {

  /**
   * class representing node in a linked list.
   */
  class Node {

    /**
     * The data stored in the node.
     */
    int data;

    /**
     * Reference to the next node in the list.
     */
    Node next;

    /**
     * Contructs a new node with the given data.
     *
     * @param data the value to store in the node
     */
    public Node(int data) {
      this.data = data;
      next = null;
    }
  }
  
  /**
   * The front of the queue.
   */
  Node head;

  /**
   * The rear of the queue.
   */
  Node tail;

  /**
   * The number of elements in the queue.
   */
  int size;

  /**
   * Contructs a empty queue.
   */
  public QueueLinkedList() {
    head = null;
    tail = null;
    size = 0;
  }

  /**
   * Adds a new element to the rear of the queue.
   *
   * @param val the value to be added
   */
  public void enqueue(int val) {
    Node newNode = new Node(val);
    if (size == 0) {
      head = newNode;
      tail = head;
    } else {
      tail.next = newNode;
      tail = tail.next;
    }
    size++;
    System.out.println(val + " Enqueued");
  }

  /**
   * Returns the front element of the queue without removing it.
   *
   * @return the front value, or -1 if queue is empty
   */
  public int peek() {
    if (isEmpty()) {
      System.out.println("Queue is Empty");
      return -1;
    }
    return head.data;
  }

  /**
   * Checks whether Queue is Empty.
   *
   * @return true if queue is empty, else false
   */
  public boolean isEmpty() {
    return size == 0;
  }

  /**
   * Removes the front element from the queue.
   */
  public void dequeue() {
    if (isEmpty()) {
      System.out.println("Queue is Empty");
      return;
    }
    int val = head.data;
    head = head.next;
    if (head == null) {
      tail = null;
    }
    System.out.println("Element Dequeued: " + val);
    size--;
  }

  /**
   * Displasy all the elements of the queue.
   */
  public void display() {
    Node temp = head;
    System.out.println("Queue Elements are: ");
    while (temp != null) {
      System.out.print(temp.data + "  ");
      temp = temp.next;
    }
    System.out.println();
  }

  /**
   * Main method to check the correctness of the implementation of data structure queue.
   *
   * @param args Command-line arguments
   */
  public static void main(String[] args) {
    QueueLinkedList q = new QueueLinkedList();
    q.enqueue(10);
    q.dequeue();
    q.enqueue(20);
    q.enqueue(30);
    q.display();
    q.peek();
  }
}
