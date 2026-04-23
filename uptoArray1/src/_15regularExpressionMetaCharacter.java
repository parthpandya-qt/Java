class _15regularExpressionMetaCharacter {
    public static void main(String[] args) {
        String a = "a";
        String b = "1";

        System.out.println(a.matches("\\w"));  //true   alphabet or digit
        System.out.println(b.matches("\\d"));  //true
        System.out.println(b.matches("\\D"));  //false

        String c = "%";
        System.out.println(c.matches("\\W"));  //true   neither alphabet nor digit
    }
}