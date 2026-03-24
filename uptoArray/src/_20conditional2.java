import java.util.Scanner;

class _20conditional2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter number :");
        String num = sc.nextLine();

        if(num.matches("[01]+")) {
            System.out.println("Binary");
        }
        else if(num.matches("[0-7]+")) {
            System.out.println("Octal");
        }
        else if(num.matches("[0-9]+")) {
            System.out.println("Decimal");
        }
        else if(num.matches("[0-9A-Fa-f]+")) {
            System.out.println("Hexadecimal");
        }
        else {
            System.out.println("Invalid number");
        }
    }
}