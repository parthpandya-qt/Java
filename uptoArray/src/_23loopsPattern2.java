class _23loopsPattern2{
    public static void main(String[] args) {
        int n=5;
        int count = 5;
        for(int i = 1; i <= n; i++){
            for(int j = 1; j <= i; j++){
                System.out.print(++count +" ");   // print in same line
            }
            System.out.println();      // move to next line AFTER row
        }
    }
}
