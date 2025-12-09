import java.util.Comparator;
/**
 * The MaxPriority Queue class represents a priority
 * queue for integer data types, It supports
 * the usual insert and delete the maximum operations,
 * It also supports methods for peeking at a maximum key,
 * checking if the priority queue is empty and the number
 * of elements in the queue.
 */
public class GenericMaxHeapComparator<T> {
  private T[] pq;
  private int curr;
  private int maxSize;
  private Comparator<T> comparator;

  /**
   * Initialize an Empty priority queue.
   *
   * @param cap initial size of the queue
   */
  public GenericMaxHeapComparator(int cap) {
    this.pq = (T []) new Object[cap];
    this.maxSize = cap;
    this.curr = 0;
    this.comparator = null;
  }

  /**
   * Constructor with a Comparator.
   *
   * @param cap initial size of the queue
   * @param c comparator
   */
  public GenericMaxHeapComparator(int cap, Comparator<T> c) {
    maxSize = cap;
    this.pq = (T []) new Object[maxSize];
    this.curr = 0;
    this.comparator = c;
  }

  /**
   * Check whether queue is empty or not.
   *
   * @return true if queue is empty, else false
   */
  public boolean isEmpty() {
    return this.curr == 0;
  }

  /**
   * Checks the size of the queue.
   *
   * @return size of the queue
   */
  public int size() {
    return this.curr;
  }

  // Helper Functiom
  private void swap(int i, int j) {
    T temp = this.pq[i];
    this.pq[i] = this.pq[j];
    this.pq[j] = temp;
  }

  // Helper Function
  private void resizeAndCopy(int newSize) {
    T[] newHeap = (T []) new Object[newSize];
    for (int i = 0; i < curr; i++) {
      newHeap[i] = pq[i];
    }
    pq = newHeap;
  }

  /**
   * Prints the current state of the array
   * backing the heap.
   */
  public void printState() {
    for (T i : pq) {
      System.out.print(i + " ");
    }
    System.out.println();
  }

  // Helper Function
  private boolean less(int i, int j) {
    if (comparator != null) {
      return comparator.compare(pq[i], pq[j]) < 0;
    }
    return ((Comparable<T>) pq[i]).compareTo(pq[j]) < 0;
  }

  /**
   * Inserts an element into the priority queue and
   * if needed adjusts the array elements to ensure
   * binary heap order for max queue is maintained.
   *
   */
  public void insert(T x) {
    this.pq[curr] = x;
    swim(curr);
    curr++;
    if (curr == maxSize) {
      maxSize *= 2;
      resizeAndCopy(maxSize);
    }
  }

  // Swims elements to its rightful position.
  private void swim(int k) {
    while (k > 0 && less((k - 1) / 2, k)) {
      swap(k, (k - 1) / 2);
      k = (k - 1) / 2;
    }
  }

  /**
   * delete the maximum element in the priority queue.
   *
   * @return max element in the queue
   */
  public T delMax() {
    if (curr > 0) {
      T max = pq[0];
      swap(0, curr - 1);
      curr--;
      sink(0);

      if (curr <= maxSize / 4) {
        maxSize /= 2;
        resizeAndCopy(maxSize);
      }
      return max;
    }
    return null;
  }

  // Sinks elemets to its rightful position
  private void sink(int k) {
    while (true) {
      int larger = k;
      int lc = 2 * k + 1;
      int rc = 2 * k + 2;
      if (lc < curr && less(larger, lc)) {
        larger = lc;
      }
      if (rc < curr && less(larger, rc)) {
        larger = rc;
      }

      if (larger != k) {
        swap(larger, k);
        k = larger;
      } else {
        break;
      }
    }
  }

  /**
   * Entry Point of the program.
   *
   * @param args not used
   */
  public static void main(String[] args) {
    GenericMaxHeapComparator<Integer> pq = new GenericMaxHeapComparator<>(32);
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

    Comparator<Integer> minComparator = (a, b) -> b - a;
    GenericMaxHeapComparator<Integer> minHeap = new GenericMaxHeapComparator<>(4, minComparator);

    minHeap.insert(50);
    minHeap.insert(10);
    minHeap.insert(30);

    assert minHeap.delMax() == 10;
    assert minHeap.delMax() == 30;
    assert minHeap.delMax() == 50;

    System.out.println("All Testcases Passed");
  }
}
