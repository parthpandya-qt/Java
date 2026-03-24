class outercClass{
    static int x=10;
    int y=45;
    static class innerclass{
        void display(){
            System.out.println(x);
            // System.out.println(y); // this will cause a compile-time error because static inner class cannot access non-static members of the outer class
        }
    }
}

class _03innerclassesStaticInner{
    public static void main(String[] args) {
        outercClass.innerclass obj = new outercClass.innerclass(); // directly creating the object of static inner class without creating the object of outer class
        obj.display();
    }
}