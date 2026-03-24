abstract class shape{
    abstract float area();
    abstract float perimeter();
}
class circle2 extends shape{
    float radius;
    public circle2(float radius){
        this.radius=radius;
    }
    @Override
    public float area() {
        return (float)Math.PI*radius*radius;
    }
    @Override
    float perimeter() {
        return 2*(float)Math.PI*radius;
    }
}
class square2 extends shape{
    float side;
    public square2(float shape){
        this.side=shape;
    }
    @Override
    float area() {
        return side*side;
    }
    @Override
    float perimeter() {
        return 4*side;
    }
}



class _16abstractClasses2 {
    public static void main(String[] args) {
        shape s = new square2(23.4f);    // you can not create object of abstract class but you can create reference variable of abstract class
        System.out.println("Area of square2 is "+s.area());
        System.out.println("Perimeter of square2 is "+s.perimeter());
    }
}