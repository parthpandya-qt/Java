class MyData{
    int value;
    boolean flag=true;
    synchronized  void set(int v){
        while (flag!=true){
            try{
                wait();
            }catch(Exception e){System.out.println(e);}

        }
        value=v;
        flag=false;
        notify();
    }
    synchronized int get(){
        int x=0;
        while (flag!=false){
            try{
                wait();
            }catch(Exception e){System.out.println(e);}
        }
        x=value;
        flag=true;
        notify();
        return x;
    }
}
class producer extends Thread{
    MyData data;
    producer(MyData data){
        this.data=data;
    }
    public void run(){
        int count =1;
        while(true){
            data.set(count);
            System.out.println("Producer "+count);
            count++;
        }
    }
}
class consumer extends Thread{
    MyData data;
    consumer(MyData data){
        this.data=data;
    }
    public void run(){
        int value;
        while(true){
            value=data.get();
            System.out.println("Consumer "+value);
        }
    }
}
class _10interpersonalCommunication {
    public static void main(String[] args) {
        MyData data = new MyData();
        producer p = new producer(data);
        consumer c = new consumer(data);
        p.start();
        c.start();
    }
}