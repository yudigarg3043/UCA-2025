import java.util.*;

class RondomizedSet {
  private Map<Integer, Integer> map;
  private List<Integer> list;

  public RandomizedSet() {
    map = new HashMap<>();
    list = new ArrayList<>();
  }

  public boolean insert(int val) {
    if(map.contains(val)) {
      return false;
    }
    map.put(val, list.size());
    list.add(val);
    return true;
  }

  public boolean remove(int val) {
    if (!map.contains(val)) {
      return false;
    }

    int idx = map.get(val);
    int lastEle = list.get(list.size() - 1);

    list.set(idx, lastEle);
    map.put(lastEle, idx);

    list.remove(list.size() - 1);
    map.remove(val);

    return true;
  }
  public int getRandom() {
    int idx = (int) (Math.random() * list.size());
    return list.get(idx);
  }
}
