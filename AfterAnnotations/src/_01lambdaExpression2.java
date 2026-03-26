@FunctionalInterface
interface MyLambda{
    public void display();
}
class useLambda{
    public void callLambda(MyLambda ml){
        ml.display();
    }
}
class demo{
    public void method1(){
        useLambda lambda = new useLambda();
        lambda.callLambda(()->System.out.println("Hello World"));
    }
}

class _01lambdaExpression2{
    public static void main(String[] args) {
        demo d = new demo();
        d.method1();
    }
}