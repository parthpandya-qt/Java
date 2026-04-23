class rectangle5{
        float length;
        float width;
        rectangle5(float length,float width){
            this.length=length;
            this.width=width;
        }
        void display(){
            System.out.println("Volume of cuboid is: " + this.length);
            System.out.println("Volume of cuboid is: " + this.width);
        }


}
class _this{
    public static void main(){
        rectangle5 r1=new rectangle5(10,20);
        r1.display();
    }
}