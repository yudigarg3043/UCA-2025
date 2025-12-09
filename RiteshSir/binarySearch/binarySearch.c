/*
 * Binary Search Implementation in C
 *
 * Copyright (c) 2025 Yudhish Garg
 */
#include <stdio.h>

int binary(int arr[], int k, int n) {
  int left = 0;
  int right = n - 1;
  while (left < right) {
    int mid = left + (right - left) / 2;
    if (arr[mid] == k) {
      return mid;
    } else if (arr[mid] > k) {
      right = mid - 1;
    } else {
      left = mid + 1;
    }
  }
  return -1;
}

int main() {
  int arr[] = {1, 2, 3, 4, 5, 6, 7, 8, 9};
  int n = sizeof(arr) / sizeof(arr[0]);
  int k = 5;
  int idx = binary(arr, k, n);
  printf("Element %d lies at index: %d\n", k, idx);

  return 0;
}
