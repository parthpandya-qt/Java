class _05multithradingthreadclass2 extends Thread {

    public void run() {
        int i = 1;
        while (true) {
            System.out.println(i + " Hello");
            i++;
        }
    }

    public static void main(String[] args) {
        _05multithradingthreadclass2 a = new _05multithradingthreadclass2();
        a.start();

        int j = 1;
        while (true) {
            System.out.println(j + " World");
            j++;
        }
    }
}