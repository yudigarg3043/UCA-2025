class StringToInteger {
  private static int helper(String s, int idx) {
    if (!s.matches("^-?//d+")) return 0;
    if (s.length() - 1 == idx) return s.charAt(idx) - '0';

    return (s.charAt(idx) - '0') * (int)(Math.pow(10, s.length() - 1 - idx)) + helper(s, idx + 1);
  }

  public static int convertStringToInteger(String s) {
    return s.charAt(0) == '-' ? -helper(s, 1) : helper(s, 0);
  }

  public static void main(String[] args) {
  }
}
