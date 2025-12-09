import java.util.Arrays;
class MergeSort {
  public static void merge(int[] nums1, int m, int[] nums2, int n) {
    int k = m + n - 1;

    int i = m - 1, j = n - 1;
    while (i >= 0 && j >= 0) {
      if (nums1[i] > nums2[j]) {
        nums1[k--] = nums1[i--];
      } else {
        nums1[k--] = nums2[j--];
      }
    }

    while (j >= 0) {
      nums1[k--] = nums2[j--];
    }
  }

  public static void main(String[] args) {
    int[] arr1 = new int[]{1, 2, 3, 0, 0, 0};
    int[] arr2 = new int[]{4, 5, 6};
    int[] arr3 = new int[]{2, 2, 2, 2, 0, 0, 0, 0};
    int[] arr4 = new int[]{1, 2, 1, 2};
    int[] arr5 = new int[]{7, 6, 8, 9, 8, 0, 0, 0, 0};
    int[] arr6 = new int[]{1, 2, 2, 3};
    int[] arr7 = new int[0];
    int[] arr8 = new int[0];

    merge(arr1, 3, arr2, 3);
    merge(arr3, 4, arr4, 4);
    merge(arr5, 5, arr6, 4);
    merge(arr7, 0, arr8, 0);

    int[] res1 = new int[]{1, 2, 3, 4, 5, 6};
    int[] res2 = new int[]{1, 1, 2, 2, 2, 2, 2, 2};
    int[] res3 = new int[]{1, 2, 2, 3, 6, 7, 8, 8, 9};
    int[] res4 = new int[0];

    assert Arrays.equals(arr1, res1);
    assert Arrays.equals(arr3, res2);
    assert Arrays.equals(arr5, res3);
    assert Arrays.equals(arr7, res4);

    System.out.println("test passed");
  }
}
