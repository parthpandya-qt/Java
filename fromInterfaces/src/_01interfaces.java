interface Test6{
    void meth1();
    void meth2();
}
class myClass implements Test6{
    @Override
    public void meth1() {
        System.out.println("meth1 of myClass");
    }
    @Override
    public void meth2() {
        System.out.println("meth2 of myClass");
    }
    public void meth3() {
        System.out.println("meth3 of myClass");
    }
}


class _01interfaces {
    public static void main(String[] args) {
        Test6 test = new myClass();
        test.meth1();
        test.meth2();
        // test.meth3(); // This will cause a compile-time error because meth3() is not defined in the Test interface
    }
}