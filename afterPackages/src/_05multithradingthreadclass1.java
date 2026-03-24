class run extends Thread{
    public void run(){
        int i=1;
        while(true){
            System.out.println(i+"Hello");
            i++;
        }
    }
}


class _05multithradingthreadclass1{
    public static void main() {
        run r = new run();
        r.start();
        int i=1;
        while(true){
            System.out.println(i+"world");
            i++;
        }

    }
}