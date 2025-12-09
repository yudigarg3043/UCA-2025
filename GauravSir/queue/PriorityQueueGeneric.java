/**
 * The MaxPriority Queue class represents a priority
 * queue for integer data types, It supports
 * the usual insert and delete the maximum operations,
 * It also supports methods for peeking at a maximum key,
 * checking if the priority queue is empty and the number
 * of elements in the queue.
 */
public class PriorityQueueGeneric<T> {
  private T[] pq;
  private int size;

  /**
   * Initialize an Empty priority queue.
   *
   * @param cap initial size of the queue
   */
  public PriorityQueueGeneric(int cap) {
    this.pq = (T []) new Object[cap + 1];
    this.size = 0;
  }

  /**
   * Check whether queue is empty or not.
   *
   * @return true if queue is empty, else false
   */
  public boolean isEmpty() {
    return this.size == 0;
  }

  /**
   * Checks the size of the queue.
   *
   * @return size of the queue
   */
  public int size() {
    return this.size;
  }

  // Helper Functiom
  private void exch(int i, int j) {
    T temp = this.pq[i];
    this.pq[i] = this.pq[j];
    this.pq[j] = temp;
  }

  // Helper Function
  private boolean less(int i, int j) {
    return ((Comparable<T>) pq[i]).compareTo(((T)pq[j])) < 0;
  }

  /**
   * Inserts an element into the priority queue and
   * if needed adjusts the array elements to ensure
   * binary heap order for max queue is maintained.
   *
   */
  public void insert(T x) {
    this.pq[size++] = x;
    swim(size);
  }

  // Swims elements to its rightful position.
  private void swim(int k) {
    while (k > 1 && less(k / 2, k)) {
      exch(k, k / 2);
      k = k / 2;
    }
  }

  /**
   * delete the maximum element in the priority queue.
   *
   * @return max element in the queue
   */
  public T delMax() {
    T ele = this.pq[1];
    exch(1, size--);
    sink(1);

    return ele;
  }

  // Sinks elemets to its rightful position
  private void sink(int k) {
    while (2 * k <= size) {
      int j = 2 * k;

      if (j < size && less(j, j + 1)) {
        j++;
      }
      if (!less(k, j)) {
        break;
      }
      exch(k, j);
      k = j;
    }
  }

  /**
   * Entry Point of the program.
   *
   * @param args not used
   */
  public static void main(String[] args) {
    PriorityQueueGeneric<Integer> pq = new PriorityQueueGeneric<>(32);
    pq.insert(2);
    pq.insert(7);
    pq.insert(4);
    pq.insert(5);
    pq.insert(3);
    pq.insert(3);
    pq.insert(2);
    pq.insert(9);

    assert pq.delMax() == 9;

    pq.insert(8);

    assert pq.isEmpty() == false;
    assert pq.size() == 8;
    assert pq.delMax() == 8;
    assert pq.delMax() == 8;
    assert pq.delMax() == 7;
    assert pq.delMax() == 5;
    assert pq.delMax() == 4;
    assert pq.delMax() == 3;
    assert pq.delMax() == 3;
    assert pq.delMax() == 2;
    assert pq.delMax() == 2;

    System.out.println("All Testcases Passed");
  }
}
