import java.util.Scanner;

class _20conditional {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        System.out.println("enter a marks:");
        int Maths = sc.nextInt();
        int Physics = sc.nextInt();
        int Chemistry = sc.nextInt();
        float average = (float)(Maths+Physics+Chemistry)/3;
        if (average > 90) {
            System.out.println("Grade A");
        } else if (average > 80) {
            System.out.println("Grade B");
        } else if (average > 70) {
            System.out.println("Grade C");
        } else if (average > 60) {
            System.out.println("Grade D");
        } else {
            System.out.println("Grade E");
        }

    }
}