import java.util.*;

class quadratic{
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        float a,b,c;
        double r1,r2;
        a = sc.nextFloat();
        b = sc.nextFloat();
        c = sc.nextFloat();
        r1 =(-b+Math.sqrt(b*b-4*a*c))/(2*a);
        r2 = (-b-Math.sqrt(b*b-4*a*c))/(2*a);
        System.out.println("r1="+r1);
        System.out.println("r2="+r2);
    }
}