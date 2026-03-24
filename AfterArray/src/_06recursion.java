import java.util.Scanner;

class _06recursion {

    static void recursion(int n){
        if(n==0){
            return;
        }
        System.out.print(n+"\n ");
        recursion(n-1);
    }
    static int addition(int n){
        if(n==0){
            return n;
        }
        return n=n+addition(n-1);

    }

    public static void main(String[] args) {
        Scanner a = new Scanner(System.in);
        int n = a.nextInt();
        //recursion(n);
        int b = addition(n);
        System.out.println(b);
    }
}