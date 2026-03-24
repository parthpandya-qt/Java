import java.util.Scanner;

class _23loopFibonacci{
        public static void main(String[] args){
            Scanner input = new Scanner(System.in);
            System.out.print("Enter the number of term you wants to print : ");
            int n= input.nextInt();
            int a=0,b=1,c;
            if(n==1){
                System.out.println(a);
            }else if(n==2){
                System.out.println(a+" "+b+" ");
            }else{
                System.out.print(a+" "+b+" ");
                for (int i=0;i<=n-2;i++){
                    c=a+b;
                    System.out.print(c+" ");
                    a=b;
                    b=c;
                }
            }


        }
}