class threadMethod extends Thread {
    public threadMethod(String name){
        super(name);         // setting name to thread
        setPriority(Thread.MIN_PRIORITY+3);
    }
    public void run(){
        int i =1;
        while(true){
            System.out.println(i+"world");
            try{
                Thread.sleep(1000);
            }catch(InterruptedException e){
                System.out.println(e);
            }

        }
    }
}


class _07threadMethod {
    public static void main(String[] args) {
        threadMethod t = new threadMethod("thread 1");
        System.out.println(t.getName());
        System.out.println(t.threadId());
        System.out.println(t.getPriority());
        t.start();
        t.interrupt();
        System.out.println(t.getState());

    }
}