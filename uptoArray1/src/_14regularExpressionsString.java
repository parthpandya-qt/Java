class _14regularExpressionsString{
  public static void main(String[] args){
      String  s = "P";

      String  q  = "f4";
      System.out.println(s.matches("."));   //true
      System.out.println(s.matches("[abc]"));   //false
      System.out.println(s.matches("[a-z0-9]"));   //false
      System.out.println(s.matches("[^abc]"));   //true
      System.out.println(q.matches("[a-z][0-9]"));  //true


  }
}