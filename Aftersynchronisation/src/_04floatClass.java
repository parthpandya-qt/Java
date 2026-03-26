class _04floatClass {
    public static void main(String[] args) {
        float f = 23.4f;
        Float p = 23.4f;
        System.out.println(p.equals(f));

        Float t = 34.5f/0;
        System.out.println(t.isInfinite());
        System.out.println(t==Float.POSITIVE_INFINITY);


        Float b = (float)Math.sqrt(-1);
        System.out.println(b.isNaN());
    }
}