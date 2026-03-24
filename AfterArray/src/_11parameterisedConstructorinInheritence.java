class rectangle3{
    public float length;
    public float width;
    rectangle3(){
        length =1;
        width =1;
    }
    rectangle3(float l,float w){
        length=l;
        width=w;
    }
}
class cuboid extends rectangle3{
    public float height;
    cuboid(){
        height=1;
    }
    cuboid(float h){
        height=h;
    }
    cuboid(float l,float w,float h){
        super(l,w);
        height=h;
    }
    public float volume(){
        return width*height*length;
    }
}

class _11parameterisedConstructorinInheritence {
    public static void main(String[] args) {
        cuboid c = new cuboid();
        System.out.println("Volume of cuboid is: " + c.volume());

        cuboid c1 = new cuboid(23.34f);
        System.out.println("Volume of cuboid is: " + c1.volume());

        cuboid c2 = new cuboid(23.34f,12,56);
        System.out.println("Volume of cuboid is: " + c2.volume());
    }
}