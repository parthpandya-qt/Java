class _10print{
  public static void main(String[] args){
    int x = 10;
    float y = 10.34f;
    String s = "Parth";
    System.out.println("addition of "+x+" and "+y+" is "+(x+y));
    System.out.printf("x and y is %d %f", x , y);
    System.out.printf("\n x in ocatal is %o",x);  //convert decimal to octal
    System.out.printf("\nx in hexadecimal is %x", x);  //convert decimal to hexadecimal

    System.out.printf(" \n %3$s %2$f %1$d %3$s %2$f",x,y,s);  //positional argument
    int  p =3;
    System.out.printf(" \n%05d",p);  // 0 is flag and 5 is printing width 00003

    float q = 1.3434f;
    System.out.printf("\n%05.2f",q);  //01.34
  }
}