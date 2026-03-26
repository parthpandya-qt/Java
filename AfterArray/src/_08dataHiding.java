class rectangle{
    private float Length;
    private float Width;

    public float getLength(){
        return Length;
    }
    public float getWidth(){
        return Width;
    }
    public void setLength(float length){
        Length = length;
    }
    public void setWidth(float width){
        Width = width;
    }
    public float area(){
        return Length*Width;
    }
    public float perimeter(){
        return 2*(Length+Width);
    }

}


class _08dataHiding{
    public static void main(String[] args){
    rectangle rectangle1 = new rectangle();
    rectangle1.setWidth(23.4f);
    rectangle1.setLength(25.4f);
    System.out.println(rectangle1.getLength());
    System.out.println(rectangle1.getWidth());
    System.out.println(rectangle1.area());
    System.out.println(rectangle1.perimeter());

    }
}