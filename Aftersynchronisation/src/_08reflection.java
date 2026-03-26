import java.lang.reflect.*;


class reflection{
    private int a =12;
    public float b = 23.5f;
    protected double c = 34.545;
    short e = 34;
    reflection(){}
    reflection(String name , String value){}

    public void display(String yourName,String age){}
    public int show(int x,int y){return 0;}
}


class _08reflection {
    public static void main(String[] args) {
        Class c = reflection.class;
        Field[] field = c.getDeclaredFields();
        for(Field f : field){
            System.out.println(f);
        }
        Method[] method = c.getDeclaredMethods();
        for(Method m : method){
            System.out.println(m);
        }
        Constructor[] constructor = c.getDeclaredConstructors();
        for(Constructor ctor : constructor){
            System.out.println(ctor);
        }
        Parameter parameter[] = method[0].getParameters();
        for(Parameter p : parameter){
            System.out.println(p);
        }
    }
}