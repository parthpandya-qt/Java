class daemonThread extends Thread{
    @Override
    public void run() {
        int i =1;
        while(true){
            System.out.println(i+"hello");
            i++;
        }
    }
}


class _08Daemon {
    public static void main(String[] args) {
        daemonThread t = new daemonThread();
        t.setDaemon(true);
        t.start();
//        try{
//            t.sleep(1000);    //main thread sleeps 1 second  so the upper thread also sleeps after 1 second
//        }catch(InterruptedException e){
//            System.out.println(e);
//        }
//
        try {
            t.join(1000);   // wait 1 second for thread t
        } catch (InterruptedException e) {
            System.out.println(e);
        }
        int j =1;
        while(true){
            System.out.println(j+"world");
            j++;
            Thread.yield();

        }

    }
}