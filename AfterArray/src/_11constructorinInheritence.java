class parent{
    public parent(){
        System.out.println("Parent Constructor");
    }
}
class child extends parent{
    public child(){
        System.out.println("Child Constructor");
    }
}
class grandChild extends child{
    public grandChild(){
        System.out.println("GrandChild Constructor");
    }
}
class _11constructorinInheritence{
    public static void  main(String[] args){
        grandChild grandChild = new grandChild();
    }
}


//first the constructor of parent than child than grand child is called
