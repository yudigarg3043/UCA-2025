/**
 * The MaxPriorityQueue class represents a priority queue for integre data types.
 *
 */
public class MaxPriorityQueue {

  private int[] pq;
  private int size;

  /**
   * Constructor initializes an empty priority queue.
   *
   * @param capacity the initial size of queue
   */
  public MaxPriorityQueue(int capacity) {
    this.pq = new int[capacity + 1];
    this.size = 0;
  }

  /**
   * Check whether queue is empty or not.
   *
   * @return true if queue is empty else false
   */
  public boolean isEmpty() {
    return this.size == 0;
  }

  /**
   * Returns the size of the queue.
   *
   * @return size of the queue
   */
  public int size() {
    return this.size;
  }

  private void swap(int i, int j) {
    int temp = this.pq[i];
    this.pq[i] = this.pq[j];
    this.pq[j] = temp;
  }

  private boolean less(int i, int j) {
    return this.pq[i] < this.pq[j];
  }

  /**
   * Insert a value into the priority queue and ensures
   * binary heap order for max queue is maintained.
   *
   * @param val value to be inserted
   */
  public void insert(int val) {
    this.pq[++size] = val;
    swim(size);
  }

  private void swim(int k) {
    while (k > 1 && less(k / 2, k)) {
      swap(k, k / 2);
      k = k / 2;
    }
  }

  /**
   * Deletes max value int the priority Queue.
   *
   * @return max value in the priority queue
   */
  public int delMax() {
    int val = this.pq[1];
    swap(1, size--);
    sink(1);
    return val;
  }

  private void sink(int k) {
    while (2 * k <= size) {
      int j = 2 * k;

      if (j < size && less(j, j + 1)) {
        j++;
      }
      if (!less(k, j)) {
        break;
      }

      swap(k, j);
      k = j;
    }
  }

  /**
   * Main method to test implementation.
   *
   * @param args Command-Line arguments
   */
  public static void main(String[] args) {
    MaxPriorityQueue pq = new MaxPriorityQueue(32);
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
    assert pq.delMax() == 7;
    assert pq.delMax() == 5;
    assert pq.delMax() == 4;
    assert pq.delMax() == 3;
    assert pq.delMax() == 3;
    assert pq.delMax() == 2;
    assert pq.delMax() == 2;

    assert pq.isEmpty() == true;
  }
}
