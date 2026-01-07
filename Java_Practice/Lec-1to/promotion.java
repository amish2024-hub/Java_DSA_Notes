package CODES;

class promotion {
  public static void main(String[] args) {
    promotion obj = new promotion();
    int val1 = 10;
    int val2 = 20;
    long res = obj.add(val1, val2);
    System.out.println(res);

  }

  private long add(int a, int b) {
    return a + b;
  }
}
