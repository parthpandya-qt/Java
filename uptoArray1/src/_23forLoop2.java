class _23forLoop2{
    public static void main(String[] args) {
//        int n=0;
//        for(int j=1;j<=10;j++){
//            n=n+j;
//        }
//        System.out.println(n);
//
 //+++++++++++++++++++++++++++++++++++++++++display number
//          int n=24534534;
//          int digits=0;
//          while (n>0){
//
//              int last=n%10;
//              digits=digits+1;
//              n=n/10;
//              System.out.println(last);
//          }
//          System.out.println(digits);
//+++++++++++++++++++++++++++++armstrong number++++++++++++++++++++
        int n = 153;
        int original = n;
        int result = 0;

        while(n > 0){
            int digit = n % 10;
            result = result + (int)Math.pow(digit, 3);
            n = n / 10;   // integer division
        }

        System.out.println(result);

        if(result == original){
            System.out.println("True");
        }else{
            System.out.println("False");
        }
    }
}