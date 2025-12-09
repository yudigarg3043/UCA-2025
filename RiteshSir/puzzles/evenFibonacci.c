/*
 * C code to print sum of even fibonacci upto n
 *
 * Copyright (c) 2025 Yudhish Garg
 */
#include <stdio.h>

int evenFibbo(int n) {
  int sum = 0;

  int a = 2, b = 8;

  if (a <= n) sum += a;
  if (b <= n) sum += b;

  while (1) {
    int c = 4 * b + a;
    if (c > n) {
      break;
    }

    sum += c;
    a = b;
    b = c;
  }

  return sum;
}

int main() {
  int n;
  printf("Enter the limit: ");
  scanf("%d", &n);

  printf("Sum of even Fibbonacci numbers upto %d = %d\n", n ,evenFibbo(n));

  return 0;
}
