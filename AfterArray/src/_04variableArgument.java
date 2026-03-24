class _04variableArgument{
    static float average(float ...x){
        float sum=0;
        for(int i=0;i<x.length;i++){
            sum=sum+x[i];
        }

        return sum/x.length;
    }

    public static void main(String[] args){
        System.out.println(average(10,10,10));
    }
}