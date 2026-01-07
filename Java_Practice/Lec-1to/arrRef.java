class arrRef {
  public void increment(int arr[]) {
    System.out.println("Before increment val" + arr[0]);

    arr[0] = arr[0] + 10;
    System.out.println("after increment val" + arr[0]);

  }
}

class NewCaller {
  public static void main(String[] args) {
    arrRef obj = new arrRef();
    int arr[] = { 10, 20 };
    System.out.println("Before calling increment val" + arr[0]);

    obj.increment(arr);
    System.out.println("after calling increment val" + arr[0]);
  }
}