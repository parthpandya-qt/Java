class _03IntegerWrapper{
    public static void main(String[] args) {
        Integer a = Integer.valueOf(23);
        Integer b = 23;
        System.out.println(a.equals(b));

        Integer c = Integer.valueOf("101010",2);
        System.out.println(c);

        System.out.println(Integer.parseInt("101010",2));

        System.out.println(Integer.reverse(23323));

        System.out.println(Integer.MIN_VALUE);
    }
}