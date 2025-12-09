import java.util.PriorityQueue;

/**
 * This class finds the largest element in an array using min heap.
 */
public class KthLargestElement {
  /**
   * Finds the kth largest element in the given array.
   *
   * @param nums the array of integers
   * @param k the position ofthe largest element to find
   * @return the kth largest element
   */

  public int findKthLargest(int[] nums, int k) {
    PriorityQueue<Integer> minheap = new PriorityQueue<>();

    for (int num : nums) {
      minheap.offer(num);

      if (minheap.size() > k) {
        minheap.poll();
      }
    }

    return minheap.peek();
  }


  /**
   * Main method to check correctness of the code.
   *
   *@param args Command-Line arguments
   */
  public static void main(String[] args) {
    KthLargestElement finder = new KthLargestElement();

    int[] num = {3, 2, 1, 5, 6, 4};
    int k = 2;

    assert finder.findKthLargest(num, k) == 5 : "Test Case Failed";

    num = new int[]{3, 2, 3, 1, 2, 4, 5, 5, 6};
    k = 4;
    assert finder.findKthLargest(num, k) == 4 : "Test Case Failed";
  }
}
