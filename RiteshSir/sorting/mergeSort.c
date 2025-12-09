/*
 * Merge Sort Implementation in C
 *
 * Copyright (c) 2025 Yudhish Garg
 */
#include <stdio.h>
#include <stdlib.h>
#include <stdbool.h>
#include <assert.h>

// Function Declaration
void merge(int arr[], int left, int mid, int right);
void mergeSOrt(int arr[], int left, int right);
bool isSorted(int arr[], int n);

// Defining Macro
#define TestCase(arr) { \
  int n = sizeof(arr) / sizeof(arr[0]); \
  mergeSort(arr, 0, n-1); \
  assert(isSorted(arr, n)); \
}

void merge(int arr[], int left, int mid, int right) {
  int n1 = mid - left + 1;
  int n2 = right - mid;

  // Temporary Array
  int L[n1];
  int R[n2];

  // Copy Data to temp array
  for (int i = 0; i < n1; i++) {
    L[i] = arr[left + i];
  }

  for (int j = 0; j < n2; j++) {
    R[j] = arr[mid + 1 + j];
  }

  // Merger temp array back to original array
  int i = 0, j = 0, k = left;

  while (i < n1 && j < n2) {
    if (L[i] <= R[j]) {
      arr[k++] = L[i++];
    } else {
      arr[k++] = R[j++];
    }
  }

  // Copy Remaining Elements
  while (i < n1) {
    arr[k++] = L[i++];
  }

  while (j < n2) {
    arr[k++] = R[j++];
  }
}

void mergeSort(int arr[], int left, int right) {
  if (left < right) {
    int mid = left + (right - left) / 2;

    // Recursively sort first and second halves
    mergeSort(arr, left, mid);
    mergeSort(arr, mid + 1, right);

    merge(arr, left, mid, right);
  }
}

// Function to check if array is sorted
bool isSorted(int arr[], int n) {
  for (int i = 0; i < n - 1; i++) {
    if (arr[i] > arr[i + 1]) {
      return false;
    }
  }
  return true;
}

int main() {
  // Defining Test Cases
  int arr1[] = {1, 4, 5, 3, 6, 2, 7, 9, 8};
  int arr2[] = {9, 8, 7, 6, 5, 4, 3, 2, 1};
  int arr3[] = {1, 2, 3, 4, 5, 6, 7, 8, 9};
  int arr4[] = {1, 5, 1, 5, 1, 5, 1, 5};
  int arr5[] = {7, 7, 7, 7, 7, 7, 7};

  // Running TestCases
  TestCase(arr1);
  TestCase(arr2);
  TestCase(arr3);
  TestCase(arr4);
  TestCase(arr5);

  printf("All Arrays are Sorted\n");

  return 0;
}

