@FunctionalInterface
interface show{
    void display(String name,int age);
}
@FunctionalInterface
interface add{
    public  int addition(int a,int b);
}

class _03lambdaExpression{
    public static void main(String[] args) {
        show a = (s,t)->{System.out.println("hello"+s+" your age is "+t);};
        a.display("Parth Pandya",20);

        add b = (p,q)->p+q;
        System.out.println(b.addition(10,20));
    }
}