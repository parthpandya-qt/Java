@interface MyAnnotation {
    String name();
    String date() default "13/07/2005";
}

@MyAnnotation(name="Parth Pandya")
class _02userDefinedAnnotation{
    public static void main(String args[]){
        @MyAnnotation(name="Parth Pandya", date="1/12/2026")
        int x = 34;
    }
}