class _05StringBufferandBuilder {
    public static void main(String[] args) {

        String a = "Parth Pandya";
        StringBuffer b = new StringBuffer("Parth Tiwari");
        StringBuilder c = new StringBuilder("Aryan Dubey");

        String d = a.concat(" fool");
        b.append(" fool");
        c.append(" fool");
        System.out.println(a);
        System.out.println(b);
        System.out.println(c);
        System.out.println(d);
    }
}