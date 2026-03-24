class _23loop3{
    public static void main(String[] args) {
//        int n=1734;
//        int original = n;
//        int num = 0;
//        while (n>0){
//            int digit = n%10;
//            num=num*10+digit;
//            n=n/10;
//        }
//        System.out.print(num);
//        if(num==original){
//            System.out.println("True");
//        }else{
//            System.out.println("False");
//        }
        int n=1734;

        String num = "";
        while (n>0){
            int digit = n%10;
            num=num+digit;
            n=n/10;
        }
//        System.out.println(num);
        int size = num.length();
        for(int i=size-1;i>=0;i--){
            char num1=num.charAt(i);
            switch(num1){
                case '0': System.out.println("zero");
                break;
                case '1': System.out.println("one");
                break;
                case '2': System.out.println("two");
                break;
                case '3': System.out.println("three");
                break;
                case '4': System.out.println("four");
                break;
                case '5': System.out.println("five");
                break;
                case '6': System.out.println("six");
                break;
                case '7': System.out.println("seven");
                break;
                case '8': System.out.println("eight");
                break;
                case '9': System.out.println("nine");
                break;
            }
        }
    }
}