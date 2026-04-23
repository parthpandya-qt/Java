 class _11string{
    public static void main(String[] args) {
            String p = "Parth Pandya"; // new object is created inside the pool whose reference is p
            String q = "Parth Pandya"; //  no new object is created because it is same as previous so the reference to this is same as previous
            String r = new String("Parth Pandya"); // this will be created i heap

            System.out.println(p==q);  // true
            System.out.println(p==r);  // false

            System.out.println(p);
            System.out.println(q);
            System.out.println(r);

            char a[]={'h','e','l','l','o'};  //using char array
            String s=new String(a);
            System.out.println(s);
            String u=new String(a,1,2);
            System.out.println(u);


            byte b[]={65,66,67,68};  //using byte array
            String t=new String(b);
            System.out.println(t);
            String v=new String(b,1,2);
            System.out.println(v);



    }
}