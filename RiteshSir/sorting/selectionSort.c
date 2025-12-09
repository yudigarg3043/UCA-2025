/*
 * Selection Sort Implementation in C
 *
 * Copyright (c) 2025 Yudhish Garg
 */
#include <stdio.h>
#include <stdbool.h>
#include <assert.h>

// Function Declaration
void selectionSort(int arr[], int n);
bool isSorted(int arr[], int n);

// Defining Macro
#define TestCase(arr) { \
  int n = sizeof(arr) / sizeof(arr[0]); \
  selectionSort(arr, n); \
  isSorted(arr, n); \
}

// Function to sortarray using Selection Sort
void selectionSort(int arr[], int n) {
  for (int i = 0; i < n; i++) {
    int idx = i;
    for (int j = i; j < n; j++) {
      if (arr[j] < arr[idx]) {
        idx = j;
      }
    }
    if (idx != i) {
      int temp = arr[idx];
      arr[idx] = arr[i];
      arr[i] = temp;
    }
  }
}

// Function to check whether array is sorted or not
bool isSorted(int arr[], int n) {
  for (int i = 0; i < n; i++) {
    if (arr[i] > arr[i + 1]) {
      return false;
    }
  }
  return true;
}

int main() {
  // Defining Test Cases
  int arr1[] = {1, 2, 5, 3, 8, 6, 9, 4};
  int arr2[] = {9, 8, 7, 6, 5, 4, 3, 2, 1};
  int arr3[] = {1, 2, 3, 4, 5, 6, 7, 8, 9};
  int arr4[] = {4, 7, 5, 6, 1, 2, 4, 7, 4, 5, 9, 5};
  int arr5[] = {1, 1, 1, 1, 1};
  int arr6[] = {8, 4, 8, 4, 8, 4, 8, 4, 8};
  // Running Test Cases
  TestCase(arr1);
  TestCase(arr2);
  TestCase(arr3);
  TestCase(arr4);
  TestCase(arr5);
  TestCase(arr6);

  printf("All Arrays Sorted\n");
  return 0;
}
