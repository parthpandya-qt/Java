class myObject{
    public String toString(){   //overriding the toString method of Object class
        return "myObject";
    }
    public int hashCode(){     //overriding the hashCode method of Object class
        return 1;
    }
    public boolean equals(Object o){   //overriding the equals method of Object class
        return this.hashCode() == o.hashCode();
    }
}



class _01Objectclass {
    public static void main(String[] args) {
        Object ob1 = new Object();
        Object ob2 = new Object();
        System.out.println(ob1);
        System.out.println(ob2.equals(ob1));
        Object ob3 = ob1;
        System.out.println(ob3.equals(ob1));


        System.out.println(ob1.hashCode());

        myObject ob4 = new myObject();
        System.out.println(ob4);
        System.out.println(ob4.hashCode());
        System.out.println(ob4.equals(ob4));
    }
}