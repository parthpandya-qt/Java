class ATM{

    public synchronized   void checkBalance(String name,float Amount)

    {
        System.out.println(name + " is checking balance");
        try{Thread.sleep(100);}catch(Exception e){System.out.println(e);}
        System.out.println(Amount);
    }
    public synchronized void withdraw(String name,float Amount)
    {
        System.out.println(name + " is withdrawing withdraw");
        try{Thread.sleep(100);}catch(Exception e){System.out.println(e);}
        System.out.println(Amount);

    }

}
class customer extends Thread{
    String name;
    float Amount;
    ATM atm;
    customer (String name,float Amount,ATM atm)
    {
        this.name=name;
        this.Amount=Amount;
        this.atm=atm;
    }
    public void useATM(){
        atm.withdraw(name,Amount);
        atm.checkBalance(name,Amount);
    }
    public void run(){
       useATM();
    }

}
class _09synchrozisation2 {
    public static void main(String[] args) {
        ATM atm = new ATM();
        customer c1 = new customer("Parth",1000,atm);
        customer c2 = new customer("Rohit",2000,atm);
        c1.start();
        c2.start();
    }
}