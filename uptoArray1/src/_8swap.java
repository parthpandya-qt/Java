import java.util.Scanner;

class _8swap{
    public static void main(String args[]){
    int a=12 , b=23;
    a=a^b;
    b=a^b;
    a=a^b;
    System.out.println(a);
    System.out.println(b);
    }
}