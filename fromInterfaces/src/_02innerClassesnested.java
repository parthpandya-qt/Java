class outerclass{
    int x=10;
    class innerclass{
        int y=13;
        public void innerDisplay(){
            System.out.println(y);
            System.out.println(x);
        }
        }
    public void outerDisplay(){
        innerclass obj=new innerclass();
        obj.innerDisplay();
        System.out.println(obj.y);
    }
}
class _02innerClassesnested{
    public static void main(String[] args){
        outerclass obj1=new outerclass();
        obj1.outerDisplay();

        outerclass.innerclass inner =new outerclass().new innerclass(); //directly creating the object of inner class
        inner.innerDisplay();
    }
}