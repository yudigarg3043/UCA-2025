/**
 * A simple implementation of a hash table using separate chaining for
 * collision resoltuion. This implementation does not handle resizing
 * or load factor management.
 *
 * @param <Key> the type of keys maintained by this hash table
 * @param <Value> the type of mapped values
 */
public class HashTable<Key, Value> {
  private int M = 32;
  private Node[] st = new Node[M];

  /**
   * Representation of a node in the linked list used for chaining.
   */
  static class Node {
    private Object key;
    private Object value;
    private Node next;

    Node(Object key, Object value, Node next) {
      this.key = key;
      this.value = value;
      this.next = next;
    }
  }

  /**
   * Hash Function to compute the index for a given key.
   *
   * @param key Key to compute hashCode
   *
   * @return index in the hash table array
   */
  private int hash(Key key) {
    return (key.hashCode() & 0x7fffffff) % M;
  }

  /**
   * Retrieves the value associated with the given key.
   *
   * @param key key to get value for
   *
   * @return value associated with the key, or null if not found
   */
  public Value get(Key key) {
    int i = hash(key);

    for (Node x = st[i]; x != null; x = x.next) {
      if (x.key.equals(key)) {
        return ((Value) x.value);
      }
    }
    return null;
  }

  /**
   * Insert a key-value pair into the hash table. If the key already exists,
   * update its value
   *
   * @param key key to put value
   *
   * @param value the value to be put in hashtable
   */
  public void put(Key key, Value value) {
    int i = hash(key);

    for (Node x = st[i]; x != null; x = x.next) {
      if (x.key.equals(key)) {
        x.value = x.value;
      }
    }

    st[i] = new Node(key, value, st[i]);
  }
}
