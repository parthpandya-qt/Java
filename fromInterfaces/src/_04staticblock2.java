class test{
    static{
        System.out.println("static1");
    }
    static{
        System.out.println("static2");
    }
}


class _04staticblock2{
    public static void main(String[] args) {
        System.out.println("Hello World");
        test t = new test();
    }
}