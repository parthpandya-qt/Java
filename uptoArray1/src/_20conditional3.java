import java.util.Scanner;

class _20conditional3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter year");
        int num = sc.nextInt();
        if(num%4==0){
            if(num%100==0){
                if(num%400==0){
                    System.out.println(num+" is a leap year");
                }else{
                    System.out.println(num+" is not a leap year");
                }
            }else{
                System.out.println(num+" is not a leap year");
            }
        }else{
            System.out.println(num+" is not a leap year");
        }

    }
}