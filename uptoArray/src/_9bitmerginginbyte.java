

class _9bitmerginginbyte
{
  public  static void main(String args[])
  {
    byte a=9 , b=12 , c;
    c=(byte)(a<<4);  //always return in Int
    c=(byte)(c|b);
    System.out.println((c&0b11110000)>>4);  // extraction
    System.out.println(c&0b00001111);  //extraction

  }
}