abstract class Animal{
  abstract public void legs();
  public void eat(){
    System.out.println("can be carnivouras or herbivouras");
  };
}

class monkey extends Animal{
  @Override
  public void legs(){
        System.out.println("monkey have two legs");
    }
}
class _16abstractClass {
  public static void main(String[] args) {
    monkey m = new monkey();
    m.legs();
    m.eat();
  }
}