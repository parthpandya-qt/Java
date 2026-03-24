class lowbalanceException extends Exception{

    public String toString(){
        return "balance islow";
    }
}


class _02trycatch{
    public static void main(String[] args){
        try{
            int A[] = {14,0,6,53,4,23};
            try{
                System.out.println(A[10]);
            }catch(Exception e){
                System.out.println(e.getMessage());
                System.out.println(e.toString());
                e.printStackTrace();
            }
            int c=A[0]/A[1];
            System.out.println(c);
        }catch(ArithmeticException e){
            System.out.println("denominator is zero "+e);
        }finally{
            System.out.println("finally block");
        }
    }
}