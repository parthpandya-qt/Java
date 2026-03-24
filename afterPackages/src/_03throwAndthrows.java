



class _03throwAndthrows{
    public static float area(float length,float width) throws Exception{
        if(length<0||width<0){
            throw new Exception("length or width is negative");
        }
        return length*width;
    }
    static public float meth1() {
        try {
            return area(14, -4);

        }catch(Exception e){
            System.out.println(e.getMessage());
        }
        return 0;
    }
    public static void main(String[] args){
        System.out.println(meth1());
    }
}