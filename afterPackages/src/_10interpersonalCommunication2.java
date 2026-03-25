class whiteBoard{
    String text;
    int noOfStudent=0;
    int count=0;
    synchronized void write(String t){
        System.out.print("teacher is writing "+t);
        while(count!=0){
            try {
                wait();
            } catch (InterruptedException e) {}
        }
        text=t;
        count=noOfStudent;
        notifyAll();
    }
    public void attendence(){
        noOfStudent++;
    }
    synchronized public String read(){
        while(count==0) {
            try {
                wait();
            } catch (InterruptedException e) {
                System.out.println(e);
            }
        }
        String t=text;
        count--;
        if(count==0){
            notify();
        }
        return t;
        }

}

class teacher extends Thread{
    whiteBoard board;
    String note[]={"java is language","java is multithreaded","java is high level","java is platform independent","it support thread","end"};
    teacher(whiteBoard board){
        this.board=board;
    }
    public void run(){
        for(int i=0;i<note.length;i++){
            board.write(note[i]);
        }
    }



}
class student  extends Thread
{
    String name;
    whiteBoard board;
    student(whiteBoard board,String name){
        this.board=board;
        this.name=name;
    }
    public void run(){
        String text;
        board.attendence();
        do {
            text = board.read();
            System.out.println(name+" is reading "+text);
            System.out.flush();

        }while(!text.equals("end"));
    }
}

class _10interpersonalCommunication2{
    public static void main(String[] args){
        whiteBoard board = new whiteBoard();
        teacher t = new teacher(board);
        student s1 = new student(board,"student 1");
        student s2 = new student(board,"student 2");
        student s3 = new student(board,"student 3");
        t.start();
        s1.start();
        s2.start();
        s3.start();
    }
}