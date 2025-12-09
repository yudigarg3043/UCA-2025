import java.util.Comparator;
import java.util.PriorityQueue;

/**
 * Given an array of Linked LIsts
 * Merge and sort them into one Linked List.
 */
public class MergeLists {

  /**
   * Definition of Singly Linked list.
   */
  public static class ListNode {
    int val;
    ListNode next;
    ListNode() {}
    ListNode(int val) { this.val = val; }
    ListNode(int val, ListNode next) { this.val = val; this.next = next; }
  }


  static class ListNodeComparator implements Comparator<ListNode> {
    @Override
    public int compare(ListNode n1, ListNode n2) {
      return Integer.compare(n1.val, n2.val);
    }
  }

  /**
   * Given a list of sorted lists, merge them
   * into a single sorted linked list.
   *
   * @param lists - Array of refernece to head nodes of input linked lists.
   * @return ListNode - Reference to the final merged sorted linked list
   */
  public ListNode mergeLists(ListNode[] lists) {
    PriorityQueue<ListNode> pq = new PriorityQueue<>(new ListNodeComparator());
    ListNode head = new ListNode();
    ListNode curr = head;

    for (ListNode list : lists) {
      if (list == null) {
        continue;
      }

      pq.offer(list);
    }
      while (!pq.isEmpty()) {
        // Pop the node with smallest value and link it to the output
        ListNode node = pq.poll();
        curr.next = node;
        curr = curr.next;

        if (node.next != null) {
          pq.offer(node.next);
        }
      }

      return head.next;
  }
  /**
   * Main method for testing the MergeLists class
   * @param args command-line argument
   */
  public static void main(String[] args) {
    ListNode[] lists = new ListNode[3];
    lists[0] = new ListNode(1, new ListNode(4, new ListNode(5)));
    lists[1] = new ListNode(1, new ListNode(3, new ListNode(4)));
    lists[2] = new ListNode(2, new ListNode(6));

    MergeLists obj = new MergeLists();
    ListNode merge = obj.mergeLists(lists);

    while (merge != null) {
      System.out.print(merge.val + " -> ");
      merge = merge.next;
    }
    System.out.println("null");
  }
}
