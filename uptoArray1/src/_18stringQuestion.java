class _18stringQuestion{
    public static void main(String[] args) {
        int a = 10100;
        String b = ""+a;
        System.out.println(b.matches("[01]+"));
        String x = "1A";
        System.out.println(x.matches("[0-9A-f]+"));
        String date = "01/12/2000";
        System.out.println("[0-3][0-9]/[0-1][0-9]/[0-9]{4}");
    }
}