class runThread
{
    synchronized void display(String s){
        for(int i=0;i<=s.length()-1;i++){
            System.out.print(s.charAt(i));
        }
    }
}

class thread1 extends Thread
{
    runThread t;
    public thread1(runThread t){
        this.t=t;
    }
    public void run()
    {
        t.display("Hello World");
        try{Thread.sleep(100);}catch(Exception e){System.out.println(e);}
    }
}
class thread2 extends Thread
{
    runThread t;
    public thread2(runThread t){
        this.t=t;
    }
    public void run()
    {
        t.display("Parth Pandya");
        try{Thread.sleep(100);}catch(Exception e){System.out.println(e);}
    }
}




class _09synchronisation{
    public static void main(String[] args) throws InterruptedException {
        runThread t = new runThread();
        thread1 t1 = new thread1(t);
        thread2 t2 = new thread2(t);
        t1.start();
        t2.start();

    }
}