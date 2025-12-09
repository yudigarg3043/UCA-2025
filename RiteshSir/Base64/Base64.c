#include <stdio.h>
#include <string.h>

static const char map[] = "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789+/";

char* encoding(const char* str) {
  int len = strlen(str);
  static char ans[1024];
  int ansIdx = 0;

  for (int i = 0; i < len; i += 3) {
    if (len - i == 1) {
      int n = 0;
      n |= (str[i] << 4);

      ans[ansIdx++] = map[(n >> 6) & 63];
      ans[ansIdx++] = map[n && 63];
      ans[ansIdx++] = '=';
      ans[ansIdx++] = '=';
    } else if (len - i == 2) {
      int n = 0;
      n |= (str[i] << 10);
      n |= (str[i + 1] << 2);

      ans[ansIdx++] = map[(n >> 12) & 63];
      ans[ansIdx++] = map[(n >> 6) & 63];
      ans[ansIdx++] = map[n & 63];
      ans[ansIdx++] = '=';
    } else {
      int n = 0;
      n |= (str[i] << 16);
      n |= (str[i + 1] << 8);
      n |= (str[i + 2]);

      ans[ansIdx++] = map[(n >> 18) & 63];
      ans[ansIdx++] = map[(n >> 12) & 63];
      ans[ansIdx++] = map[(n >> 6) & 63];
      ans[ansIdx++] = map[n & 63];
    }
  }
  ans[ansIdx] = '\0';
  return ans;
}

char* decoding(const char* str) {
  int len = strlen(str);
  static char ans[1024];
  int ansIdx = 0;

  for (int i = 0; i < len; i += 4) {
    int base64one = (str[i] == '=') ? 0 : strchr(map, str[i]) - map;
    int base64two = (str[i + 1] == '=') ? 0 : strchr(map, str[i + 1]) - map;
    int base64three = (str[i + 2] == '=') ? 0 : strchr(map, str[i + 2]) - map;
    int base64four = (str[i + 3] == '=') ? 0 : strchr(map, str[i + 3]) - map;

    int n = 0;
    n |= base64one << 18;
    n |= base64two << 12;
    n |= base64three << 6;
    n |= base64four;

    ans[ansIdx++] = (n >> 16) & 255;
    if (str[i + 2] != '=') {
      ans[ansIdx++] = (n >> 8) & 255;
    }
    if (str[i + 3] != '=') {
      ans[ansIdx++] = n & 255;
    }
  }
  ans[ansIdx] = '\0';
  return ans;
}

int main() {
  char str[] = "abcd";
  char* base64 = encoding(str);
  printf("%s in Base64 from: %s\n", str, base64);
  printf("%s in normal from: %s\n", base64, decoding(base64));
  return 0;
}
