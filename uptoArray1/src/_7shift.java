import java.util.Scanner;

class _7shift{
    public static void main(String args[]){
        int a=0b1010; //10 in binary
        int b = a>>2; //output 2
        int c = a<<2; //output 40
        int d = a>>>1; //output 5
        System.out.println(c);
        System.out.println(b);
        System.out.println(d);
        // signed number
        int p=-0b1010;   //-10
        int q = p>>2; //output -3
        int r = p<<2; //output -40
        int s = p>>>1; //output  very large number
        System.out.println(q);
        System.out.println(r);
        System.out.println(s);
    }
}