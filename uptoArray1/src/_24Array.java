class _24Array{
    public static void main(String[] args){
        int A[]=new int[5];  //  A=[0,0,0,0,0]
        int B[]={32,34,243,556,4,6546,4,3,45,2,3,3,41,545,6,5,76,7,68,8};
        for(int i=0;i<B.length;i++){
            System.out.print(B[i]+" \n");
        }
        for(int i = B.length-1;i>=0;i--){
            System.out.print(B[i]+" ");
        }
        for(int i:B){   // for each loop
            System.out.print(i+" ");
        }

        //+++++++++++++++++++++++++++++++    sort
        java.util.Arrays.sort(A);
        for(int i=0;i<A.length;i++){
            System.out.print(A[i]+" ");
        }
    }
}