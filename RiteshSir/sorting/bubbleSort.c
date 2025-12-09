/*
 * Bubble Sort Implementation in C
 * Copyright (c) 2025 Yudhish Garg
 */

#include <stdio.h>
#include <assert.h>
#include <stdbool.h>

// Function Declaration
void bubbleSort(int arr[], int n);
bool isSorted(int arr[], int n);

// Replaces TestCase({}) with the below code so that we do not
// need to write it again and again
// Assert will check whether testcases fail or pass
#define TestCase(arr) { \
  int n = sizeof(arr) / sizeof(arr[0]); \
  bubbleSort(arr, n); \
  assert(isSorted(arr, n));  \
}

// Sort Array using Bubble Sort
// Time Complexity: O(n*n)
void bubbleSort(int arr[], int n) {
  for (int i = 0; i < n - 1; i++) {
    // n-i-1 avoids rechecking values which are already sorted
    for (int j = 0; j < n - i - 1; j++) {
      if (arr[j] > arr[j + 1]) {
        // Swap Values
        int temp = arr[j];
        arr[j] = arr[j + 1];
        arr[j + 1] = arr[j];
      }
    }
  }
}

// Function to check if an array is sorted
bool isSorted(int arr[], int n) {
  for (int i = 0; i < n - 1; i++) {
    if (arr[i] > arr[i+1]) {
      return false;
    }
  }
  return true;
}

// Main Function to runt test cases
int main() {
  // Defining Test Cases
  int arr1[] = {2, 4, 6, 5, 9, 1, 3, 7};
  int arr2[] = {9, 8, 7, 6, 5, 4, 3, 2, 1};
  int arr3[] = {1, 2, 3, 4, 5, 6, 7, 8, 9};
  int arr4[] = {5, 1, 5, 1, 5, 1};
  // int arr5[] = {};
  int arr6[] = {7, 7, 7, 7};

  // Run Test Cases
  TestCase(arr1);
  TestCase(arr2);
  TestCase(arr3);
  TestCase(arr4);
  TestCase(arr6);
  // Handling TestCase 5 separately because sizeof(arr5) / sizeof(arr5[0]
  // would be division by zero and program will crash
  // bubbleSort(arr5, 0);
  // assert(isSorted(arr5, 0));

  printf("All Arrays are Sorted\n");

  return 0;
}
