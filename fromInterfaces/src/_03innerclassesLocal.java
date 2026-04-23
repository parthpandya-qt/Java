public class _03innerclassesLocal {
    void display(){
        class innerClass4{
            void display1(){
                System.out.println("This is a default method in the interface");
            }
        }
        innerClass4 local = new innerClass4();
        local.display1();
    }
}
class test18{
    public static void main(String[] args) {
        _03innerclassesLocal local = new _03innerclassesLocal();
        local.display();

    }
}