import java.util.Arrays;

class _02PassingMethodsAsParameter{
    static void update1(int A[],int index,int value){
        A[index]=value;
    }
    static void update2(int x){
        x=40;
    }
    public static void main(String[] args) {
        int B[] = {1,2,3,4,5};    // array behaves like pass by reference
        update1(B,2,100);
        for(int i :B){
            System.out.print(i+" ");
        }
        // B also gets changed
        int y=20;
        update2(y);
        System.out.println(y); //Primitives use pass-by-value
        //here y is not changed
    }
}