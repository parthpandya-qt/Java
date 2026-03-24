class negativeValueError extends Exception{
    public String toString(){
        return "length or width is negative";
    }
}


class _04throwAndthrowsCustomClass{
    public static float area(float length,float width) throws negativeValueError{
        if(length<0||width<0){
            throw new negativeValueError();
        }
        return length*width;
    }
    static public float meth1() {
        try {
            return area(14, -4);

        }catch(negativeValueError e){
            System.out.println(e.toString());
        }
        return 0;
    }
    public static void main(String[] args){
        System.out.println(meth1());
    }}

