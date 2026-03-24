class test12 implements Runnable {
    @Override

    public void run() {
      int i = 1;
      while (true) {
        System.out.println(i+"hello");
        i++;
      }
    }
}


class _06multithreadingrunnable1 {
  public static void main(String[] args) {
    test12 t = new test12();
    Thread t1 = new Thread(t);

    int i = 1;
    while (true) {
      System.out.println(i+"world");
      i++;
    }
  }
}




