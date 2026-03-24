
class Super2{
    public void meth1(){
        System.out.println("Super class meth 1");
    }
    protected void meth2(){
        System.out.println("Super class meth 1");
    }
}
class Sub2 extends Super2 {
    @Override
    public void meth2(){
        System.out.println("Sub class");
    }
    public void meth3(){
        System.out.println("Super class meth 1");
    }
}
class _14dynamicMethodDispatch2{
    public static void main(String[] args){
        Super2 s=new Sub2();
        s.meth1();
        s.meth2();
        //s.meth3();   this can not be called

    }
}