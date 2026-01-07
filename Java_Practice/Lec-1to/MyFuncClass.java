class MyFuncClass {
  // public void printName(String name) {
  // System.out.println("Fuc");
  // }

  // public void swap(int a, int b) {
  // int temp = a;
  // a = b;
  // b = temp;
  // System.out.println(a + "" + b + "");
  // }

  public void increment(int val) {
    val = val + 10;
    System.out.println("New value is : " + val);
  }
}

class MySecMethod {
  public static void main(String[] args) {
    MyFuncClass obj = new MyFuncClass();
    // obj.printName("MyName");
    // int a = 5;
    // int b = 4;
    // obj.swap(a, b);
    // System.out.println(a + " " + b);
    int val = 10;
    obj.increment(val);
    System.out.println("Outside val" + val);

  }
}
