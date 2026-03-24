class _03MethodOverloading{
    static int max(int x,int y){
        return x>y?x:y;
    }
    static float max(float x,float y){
        return x>y?x:y;
    }
    static int max(int x , int y,int z){
        return x>y && x>z?x:(y>z?y:z);
    }
    public static void main(String[] args){
        int a=10,b=20;
        System.out.println(max(a,b));
        float c=3.14f,d=7.3f;
        System.out.println(max(c,d));
        int e=23,f=23,g=23;
        System.out.println(max(e,f,g));
    }
    //method overloading
}