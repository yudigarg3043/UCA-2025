public class BST<Key extends Comparable<Key>, Value> {

  private Node root;

  private class Node {
    Key key;
    Value value;
    Node left;
    Node right;
    int N;
    Node(Key key, Value value) {
      this.key = key;
      this.value = value;
      this.N = 1;
    }
  }

  public Key min() {
    return minKey(root);
  }

  private Key minKey(Node root) {
    if (root == null) return null;
    if (root.left == null) return root.key;
    return minKey(root.left);
  }

  public Key max() {
    return maxKey(root);
  }

  private Key maxKey(Node root) {
    if (root == null) return null;
    if (root.right == null) return root.key;
    return maxKey(root.right);
  }

  public void delMin() {
    root = delMin(root);
  }

  private Node delMin(Node root) {
    if (root.left == null) return root.right;
    root.left = delMin(root.left);
    return root;
  }

  public int rank(Node x, Key k) {
    if (x == null) return 0;
    int cmp = k.compareTo(x.key);
    if (cmp < 0) return rank(x.left, k);
    else if (cmp > 0) return 1 + sizeof(x.left) + rank(x.right, k);
    else return sizeof(x.left);
  }

  public Value get(Key key) {
    return get(root, key);
  }

  private Value get(Node x, Key key) {
    if (x == null) return null;

    int cmp = key.compareTo(x.key);

    if (cmp == 0) return x.value;
    else if (cmp < 0) return get(x.left, key);
    else return get(x.right, key);
  }

  private int sizeof(Node x) {
    return x == null ? 0 : x.N;
  }

  public void put(Key key, Value value) {
    root = put(root, key, value);
  }

  private Node put(Node x, Key key, Value value) {
    if (x == null) return new Node(key, value);

    int cmp = key.compareTo(x.key);

    if (cmp == 0) x.value = value;
    else if (cmp < 0) x.left = put(x.left, key, value);
    else x.right = put(x.right, key, value);
    x.N = 1 + sizeof(x.left) + sizeof(x.right);
    return x;
  }

  public Key floor(Key key) {
    Node x = floor(root, key);
    if (x == null) return null;
    return x.key;
  }

  private Node floor(Node x, Key key) {
    if (x == null) return null;
    int cmp = key.compareTo(x.key);

    if (cmp == 0) return x;
    if (cmp < 0) return floor(x.left, key);
    Node t = floor(x.right, key);
    if (t != null) return t;
    else return x;
  }

  public Key ceil(Key key) {
    Node x = ceil(root, key);
    if (x == null) return null;
    return x.key;
  }

  private Node ceil(Node x, Key key) {
    if (x == null) return null;
    int cmp = key.compareTo(x.key);

    if (cmp == 0) return x;
    if (cmp > 0) return ceil(x.right, key);

    Node t = ceil(x.left, key);
    if (t != null) return t;
    else return x;
  }

  public static void main(String[] args) {
    BST<Integer, String> bst = new BST<Integer, String>();

    bst.put(5, "A");
    bst.put(1, "X");
    bst.put(3, "Y");
    bst.put(4, "Z");
    bst.put(7, "B");
    bst.put(6, "C");
    bst.put(8, "D");

    assert bst.get(5).equals("A") : "Test 1 Failed";
    assert bst.get(1).equals("X") : "Test 2 Failed";
    assert bst.get(3).equals("Y") : "Test 3 Failed";
    assert bst.get(4).equals("Z") : "Test 4 Failed";
    assert bst.get(7).equals("B") : "Test 5 Failed";
    assert bst.get(10) == null : "Test 6 Failed";

    /*
    System.out.println("Min: ", bst.min());
    System.out.println("Max: ", bst.max());
    System.out.println(bst.rank(7));
    System.out.println(bst.floor(4));
    System.out.println(bst.floor(2));
    System.out.println(bst.ceil(4));
    System.out.println(bst.ceil(2));
    System.out.println("All TestCases passed");
    */
  }
}
