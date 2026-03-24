interface Member
{
    void callBack();
}
class customer implements Member
{
    String name;
    customer(String name){
        this.name = name;
    }
    public void callBack()
    {
        System.out.println(name + " Ok you are registered");
    }
}
class store{
    Member[] mem = new  Member[100];
    int count  = 0;
    public void register(Member m){
        mem[count++] = m;
    }
    void inviteSale(){
        for(int i=0;i<count;i++ ){
            mem[i].callBack();
        }
    }
}
class _01interfaces3{
    public static void main(String[] args){
        store s = new store();
        customer c1 = new customer("Pandya");
        customer c2 = new customer("Tiwari");
        customer c3 = new customer("Jain");
        customer c4 = new customer("Aryan");
        customer c5 = new customer("Parikshit");
        s.register(c1);
        s.register(c2);
        s.register(c3);
        s.register(c4);
        s.register(c5);
        s.inviteSale();
    }
}