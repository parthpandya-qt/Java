class cylender{
    private float radius;
    private float height;

    public float getRadius(){
        return radius;
    } //getter method
    public float getHeight(){
        return height;
    }
    public void setRadius(float r){
        radius=r;
    } //setter method
    public void setHeight(float h){
        radius=h;
    }
    public cylender(){
        radius=1;
        height=1;
    }
    public cylender(float r,float h){
        radius=r;
        height=h;
    }
    public float area(){
        return (float)(Math.PI*radius*radius)*height;
    }
    public float volume(){
        return (float)(Math.PI*radius*radius)*height;
    }
}
class _09constructor2{
    public static void main(String[] args) {
        cylender obj=new cylender();
        System.out.println(obj.area());
        System.out.println(obj.volume());

        cylender obj2 = new cylender(32.5f,22.56f);
        System.out.println(obj2.area());
        System.out.println(obj2.volume());

    }
}