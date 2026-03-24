class rectangle6{
    double length;
    double width;
    double x = 12.43f;
    rectangle6(double l,double w){
        length = l;
        width = w;
    }
}
class cuboid3 extends rectangle6{
    double height;
    double x = 14.43f;

    cuboid3(double l,double w,double h) {
        super(l, w);
        height = h;
    }
    double volume(){
        return length*width*height;
    }
    public void display(){
        System.out.println(this.x);
        System.out.println(super.x);
    }
}


class _12super{
    public static void main(String[] args) {
         cuboid3 c1 = new cuboid3(12.43f,12,56);
         c1.display();
    }
}