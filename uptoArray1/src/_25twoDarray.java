class _25twoDarray{
    public static void main(String args[]){
        int A[][] = new int[3][4];
        int B[][] = {{1,2,3},{1,2,3},{1,2,3}};
        for(int i=0;i<B.length;i++){
            for(int j=0;j<B[i].length;j++){
                System.out.print(B[i][j]+" ");
            }
            System.out.println();
        }
        //+++++++++++++++++++++++++++++using for each
        for(int x[]:B){
            for(int y : x){
                System.out.print(y+" ");
            }
            System.out.println();
        }
        //++++++++++++++++++++++++++++++++jagged Array
        int C[][];
        C=new int[3][];
        C[0] = new int[3];
        C[1] = new int[6];
        C[2] = new int[1];
    }
}