class _03MethodOverloading2{
        static int reverse(int x){
            int original =x;
            int rev=0;
            while(x>0){
                int lastDigit=x%10;
                rev=rev*10+lastDigit;
                x=x/10;
            }
            return rev;

        }
        static void reverse(int A[]){
            int i=0;
            int j = A.length-1;
            while(i<j){
                int temp=A[i];
                A[i]=A[j];
                A[j]=temp;
                i++;
                j--;
            }
        }
    public static void main(String[] args){
        int x=1044;
        System.out.println(reverse(x));
        int B[] = {2,3,54,6};

        for(int i:B){
            System.out.println(i);
        }
    }
}