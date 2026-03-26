
class _16regulareExpressionQuantifier {
  public   static void main(String args[]){
        String a = "parth";
        System.out.println(a.matches(".*"));      //true

        System.out.println(a.matches("[a-z]*"));     //true

        String b="alfdg24lnag";
        System.out.println(b.matches("[a-z0-9]*"));    //true

        String c="acc";
        System.out.println(c.matches("[a-z]{3}"));

        String d="";
        System.out.println(d.matches("[abc]*"));    //true

        String e="a";
        System.out.println(d.matches("[a-z]?"));    //true

        String f= "aabccabb";
        System.out.println(f.matches("[abc]{6,9}"));   //between 6 and 9


        String email = "parth.pandya1307@gamil.com";
        System.out.println(email.matches(".*gamil.*"));    //true  gmail comes in the email or not
  }
}