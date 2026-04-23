class _13stringMethods2{
    public static void main(String[] args) {
        String a="Parth";
        String b="Parth";
        String c = new String("Parth");
        String d = new String("Arya");
        System.out.println(a==b);  //true
        System.out.println(a==c);   //false

        System.out.println(a.equals(b));   //true
        System.out.println(a.equals(c));    //true  used to compare reference

        System.out.println(c.compareTo(d));   //compare dictionary wise  P = 80  A = 65  80 - 65 = 15

        String p = "Parth";
        String q = "parth";
        System.out.println(p.equalsIgnoreCase(q));
        System.out.println(p.contains("Pan"));

        System.out.println(p+q);
        System.out.println(p.concat(q));

        String j = String.valueOf(45);  //"45" is the output
        System.out.println(j);


    }
}