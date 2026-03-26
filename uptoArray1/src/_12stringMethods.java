class _12stringMethods{
    public static void main(String[] args) {
        String str=new String(    "Parth Pandya");
        int size = str.length();
        System.out.println(size);

        System.out.println(str.toLowerCase());

        System.out.println(str.toUpperCase());

        System.out.println(str.trim());

        String str1 = str.substring(8);
        System.out.println(str1);

        String str2 = str.substring(0,8);
        System.out.println(str2);

        String str3 = str.replace('P','A');
        System.out.println(str3);

        System.out.println(str.startsWith("Parth"));
        System.out.println(str.endsWith("P"));

        int pos = str.indexOf('P',2);
        System.out.println(pos);

        System.out.println(str.charAt(6));

        for(int i=0;i<size;i++){
            System.out.print(str.charAt(i));
        }

        System.out.println(str.lastIndexOf('P'));




    }
}