abstract class test3{
    abstract void display();
}
class outer2{
    public void meth(){
        test3 i =new  test3(){
            public void display(){
                System.out.println("Anonymous class");
            }
        };
        i.display();
    }
}
class _03innerclassesAnonymous{
    public static void main(String[] args) {
        outer2 o = new outer2();
        o.meth();
    }
}