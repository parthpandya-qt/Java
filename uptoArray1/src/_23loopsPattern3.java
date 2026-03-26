class _23loopsPattern3{
    public static void main(String[] args) {
        int n=5;
        int count = 0;
        for(int i = 1; i <= n; i++){
            for(int j = 1; j <= 5-i+1; j++){
                System.out.print(j +" ");   // print in same line
            }
            System.out.println();      // move to next line AFTER row
        }
    }
}