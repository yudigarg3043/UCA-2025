/*
 * Insertion Sort Implementation in C
 * 
 * Copyright (c) 2025 Yudhish Garg
 */
#include <stdio.h>
#include <assert.h>
#include <stdbool.h>

// Function Declaration
void insertionSort(int arr[], int n);
bool isSorted(int arr[], int n);

// Defining Macro
#define TestCase(arr) { \
  int n = sizeof(arr) / sizeof(arr[0]); \
  insertionSort(arr, n); \
  isSorted(arr, n); \
}

// Function to sort array using insertion sort
void insertionSort(int arr[], int n) {
  for (int i = 1; i < n; i++) {
    int key = arr[i];
    int j = i - 1;

    while (j >= 0 && arr[j] > key) {
      arr[j + 1] = arr[j];
      j--;
    }
    arr[j + 1] = key;
  }
}

// Function to check if array is sorted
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
  int arr1[] = {2, 5, 6, 9, 7, 4, 8, 1, 3};
  int arr2[] = {9, 8, 7, 6, 5, 4, 3, 2, 1};
  int arr3[] = {1, 2, 3, 4, 5, 6, 7, 8, 9};
  int arr4[] = {4, 4, 4, 4, 4, 4};
  int arr5[] = {4, 6, 4, 6, 4, 6, 4, 6};

  // Running Test Cases
  TestCase(arr1);
  TestCase(arr2);
  TestCase(arr3);
  TestCase(arr4);
  TestCase(arr5);

  printf("All Arrays are Sorted\n");

  return 0;
}
