class test8 {
    final public void method1() {
        System.out.println("method1");
    }
}


class test10 extends test8{
    //can not override method1
    void method2(){
        System.out.println("method2");
    }
}

class _05finalmethod2{
    public static  void main(String[] args) {
        System.out.println("Hello World");
    }
}