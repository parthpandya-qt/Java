class _6increment {
    public static void main(String args[]){
        int x=10,y;
        y=x++;
        System.out.println(x);
        System.out.println(y);   // value of y will be 10

        int a=3,b=5,c;
        c=2 * ++a - b-- + b;
        System.out.println(c);
    }
}