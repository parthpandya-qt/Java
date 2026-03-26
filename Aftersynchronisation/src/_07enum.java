enum Dept{
    CS("John","Section 1"),IT("Amit","Section 2"),ME("Parth","section 3"),CE("Yash","section 4");// all must be in capital
    String name;

    String dept;
    private Dept(String name,String dept){
        this.name=name;
        this.dept=dept;
    }
    public void  display(){
        System.out.println(this.name()+this.ordinal());
    }
    public String getName(){
        return name;
    }
    public String getDept(){
        return dept;
    }
}

class _07enum{
    public static void main(String[] args) {
        Dept d = Dept.CS;
        d.display();
        System.out.println(d.getDept());
        System.out.println(d.getName());


//        Dept cs = Dept.IT;
//        Dept me = Dept.CE;
//        System.out.println(d);
//        System.out.println(cs);
//        System.out.println(me);
//        System.out.println(d.ordinal());
//
//        Dept list[] =  Dept.values();
//        for(Dept x:list){
//            System.out.println(x);
//        }

    }
}