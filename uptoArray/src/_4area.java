import java.util.*;

class Triangle {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter sides:");
        double a = sc.nextDouble();
        double b = sc.nextDouble();
        double c = sc.nextDouble();

        if (a + b > c && a + c > b && b + c > a) {
            double s = (a + b + c) / 2d;
            double product = s * (s - a) * (s - b) * (s - c);
            double area = Math.sqrt(product);

            System.out.println("Area is: " + area);
        } else {
            System.out.println("Invalid triangle");
        }
    }
}