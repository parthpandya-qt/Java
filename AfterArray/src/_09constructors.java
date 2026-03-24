class rectangle1{
    private float length;
    private float width;

    public rectangle1(){
        length =3;
        width =3;
    }
    public rectangle1(float l,float w){
        length=l;
        width=w;
    }
    public float getLength(){
        return length;
    }
    public void setLength(float length){
        this.length = length;
    }
    public float getWidth(){
        return width;
    }
    public void setWidth(float width){
        this.width = width;
    }
    public float area(){
        return length*width;
    }
    public float perimeter(){
        return 2*(length+width);
    }


}
class _09constructors{
    public static void main(String[] args) {
    rectangle1 obj1=new rectangle1();
    System.out.println(obj1.area());
    System.out.println(obj1.perimeter());


    rectangle1 obj2=new rectangle1(23.4f,45.5f);
    System.out.println(obj2.area());
    System.out.println(obj2.perimeter());
    }



}