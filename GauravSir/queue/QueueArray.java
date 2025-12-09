/**
 * This class implements a simple queue data structure using a dynamic array.
 */
class QueueArray {

  /**
   * Internal Arrya to store queue elements.
   */
  private int[] arr;

  /**
   * Current number of elements in the queue.
   */
  private int size;

  /**
   * Constructs a empty queue with initial capacity of 2.
   */
  public QueueArray() {
    size = 0;
    arr = new int[2];
  }

  /**
   * Adds an elements to the end of the queue.
   * Automatically resizes the internal array is size is full.
   *
   * @param val the value to enqueue
   */
  public void enqueue(int val) {
    if (size == arr.length) {
      resize();
    }
    arr[size] = val;
    size++;
    System.out.println(val + " Enqueued");
  }

  /**
   *Removes and returns the front elements of the queue.
   *If the queue is empty, prints a message and returns -1.
   *
   * @return the dequeued value, -1 if queue is empty
   */
  public int dequeue() {
    if (isEmpty()) {
      System.out.println("Queue is Empty");
      return -1;
    }
    int value = arr[0];
    for (int i = 0; i < size; i++) {
      arr[i - 1] = arr[i];
    }
    size--;
    return value;
  }

  /**
   * Returns the front element of the queue without removing it.
   * If the queue is empty prints a message and return -1.
   *
   * @return the front value, or -1 if queue is empty
   */
  public int peek() {
    if (isEmpty()) {
      System.out.println("Queue is Empty");
      return -1;
    }
    return arr[0];
  }

  /**Checks whether the queue is empty.
   *
   * @return true if queue is empty, else false
   */
  public boolean isEmpty() {
    return size == 0;
  }

  /**
   * Doubles the capacity of the internal array when it is full.
   * Copies the elements to the new array.
   */
  private void resize() {
    int newCapacity = arr.length * 2;
    int[] newArr = new int[newCapacity];
    for (int i = 0; i < size; i++) {
      newArr[i] = arr[i];
    }
    arr = newArr;
    System.out.println("Resized");
  }

  /**
   * Prints the Elements of the queue, if queue is empty prints a message and returns.
   *
   */
  public void display() {
    if (isEmpty()) {
      System.out.println("Queue is Empty");
      return;
    }
    System.out.println("Queue Elements are: ");
    for (int i = 0; i < size; i++) {
      System.out.print(arr[i] + " ");
    }
    System.out.println();
  }

  /**
   * Main method to test the implementation.
   *
   * @param args Command-line arguments
   */
  public static void main(String[] args) {
    QueueArray q = new QueueArray();
    q.enqueue(10);
    q.enqueue(20);
    q.enqueue(30);
    q.display();
    System.out.println("Front Element: " + q.peek());

  }
}
