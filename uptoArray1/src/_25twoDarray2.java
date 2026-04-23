class _23twoDarray2{
    public static void main(String[] args){
        int B[][] = {{1,2,3},{1,2,3},{1,2,3}};
        int A[][] = {{1,2,3},{1,2,3},{1,2,3}};
        int C[][] = new int[3][3];

        //++++++++++++++++++  Matrix addition
//        for(int i=0;i<A.length;i++){
//            for(int j=0;j<A[i].length;j++){
//                C[i][j]=A[i][j]+B[i][j];
//            }
//        }
//        for(int i=0;i<C.length;i++){
//            for(int j=0;j<C[i].length;j++){
//                System.out.print(C[i][j]+" ");
//            }
//            System.out.println();
//        }


        //++++++++++++++++++++ Matrix multiplication
        for(int i=0;i<A.length;i++){
            for(int j=0;j<A[i].length;j++){
                for(int k=0;k<A[0].length;k++){
                    C[i][j]=A[i][k]*B[k][j];
                }
            }
        }
        for(int i=0;i<B.length;i++){
            for(int j=0;j<B[i].length;j++){
                System.out.print(C[i][j]+" ");
            }
            System.out.println();
        }
    }
}