

class _19studentQuestion{
    public  static void main(String args[]){
        String a = "adfa@#435#adf645#376adf75&%asdf6836@43@#$3465364%3!24";
        String b= a.replaceAll("[^a-zA-Z0-9]","");
        System.out.println(b);

        String c = "fs  sdf sdf trwre  ag";
        String d = c.replaceAll("\\s+","");
        System.out.println(d);



    }
}