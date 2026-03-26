import java.util.Scanner;

class _24Array2{
    public static void main(String[] args){
        int A[] = new int[7];
        A[0] = 10;
        A[1] = 22;
        A[2] = 3;
        A[3] = 4;
        A[4] = 54;

//        int first = A[0];
//        int second = A[0];
//        for (int i = 1 ; i<A.length; i++){
//            if(A[i]>first){
//                second = first;
//                first = A[i];
//            }else{
//                if(A[i]>second){
//                    second = A[i];
//                }
//            }
//        }
//        System.out.print(second+" ");


        //++++++++++++++++++++++++++++++++++ insert
//        Scanner sc = new Scanner(System.in);
//        System.out.println("Enter Index of Array A amd Number :");
//        int index = sc.nextInt();
//        int number = sc.nextInt();
//        for(int i = A.length-2; i >= index; i--){
//            A[i+1]=A[i];
//        }
//        A[index]=number;
//        for(int i=0;i<A.length;i++){
//            System.out.print(A[i]+" ");
//        }


        //++++++++++++++++++++++++++++++++++ delete
//        Scanner sc = new Scanner(System.in);
//        System.out.println("Enter Array index which you have to delete:");
//        int n = sc.nextInt();
//        for(int i=n;i<A.length-1;i++){
//            A[i]=A[i+1];
//        }
//        for(int i=0;i<A.length;i++){
//            System.out.print(A[i]+" ");
//        }
        //+++++++++++++++++++++++++++++++++++ reverse copying array

//        int B[] = new int[15];
//        for(int i=A.length-1,j=0;i>=0;i--,j++){
//            B[j]=A[i];
//
//        }
//        for(int i =0;i<B.length;i++){
//            System.out.print(B[i]+" ");
//        }


        //++++++++++++++++++++++++++++++++++++ increasing size of array
        int B[]=new int[2*A.length];
        for(int i=0;i<=A.length-1;i++){
            B[i]=A[i];
        }
        A=B;
        B=null;
        for(int i=0;i<=A.length-1;i++){
            System.out.print(A[i]+" ");
        }




    }
}