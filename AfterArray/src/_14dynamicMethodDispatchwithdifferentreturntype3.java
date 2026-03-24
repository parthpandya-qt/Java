class A{}
class B extends A{}
class Super3{
    public void meth1(){
        System.out.println("Super class meth 1");
    }
    public A meth2(){
        System.out.println("Super class meth 1");
        return new A();
    }
}
class Sub3 extends Super3 {
    @Override
    public B meth2(){
        System.out.println("Sub class");
        return new B();
    }
    public void meth3(){
        System.out.println("Super class meth 1");
    }
}
class _14dynamicMethodDispatchwithdifferentreturntype3{
    public static void main(String[] args){
        Super3 s=new Sub3();
        s.meth1();
        s.meth2();
        //s.meth3();   this can not be called

    }
}