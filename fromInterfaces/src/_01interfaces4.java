interface test5{
    void message1();
    void message2();
    void message3();

    static void  message4(){
        System.out.println("Hello World");
    };   //this are concrete


    private void message6(){
        System.out.println("this is private method in the interface");
    }
    default void message5(){     // you can not call it using dot oprator with the help of interface name but you can call it with the help of object reference variable
        System.out.println("This is a default method in the interface");
        message6();
    }
    int X=10;
}
class test6 implements test5{
    @Override
    public void message1(){
        System.out.println("message 1");
    }
    @Override
    public void message2(){
        System.out.println("message 2");
    }
    @Override
    public void message3(){
        System.out.println("message 3");
    }
}
class _01interfaces4
{
    public static void main(String[] args){
        test5 t = new test6();
        t.message1();
        t.message2();
        t.message3();
        test5.message4(); // you can directly call the static method with the help of interface name and dot operator
        System.out.println(test5.X);

        t.message5();
    }
}