class phone{
    public void call(){
        System.out.println("Calling...");
    }
    public void sms(){
        System.out.println("Sms...");
    }
}
interface camera{
    void click();
    void record();
}
interface ImusicPlayer{
    void play();
    void stop();
}
class smartphone extends phone implements camera, ImusicPlayer{
    @Override
    public void click() {
        System.out.println("Clicking...");
    }
    @Override
    public void record() {
        System.out.println("Recording...");
    }
    @Override
    public void stop() {
        System.out.println("Stoping...");
    }
    @Override
    public void sms(){
        System.out.println("Sms...");
    }
    @Override
    public void play(){
        System.out.println("Playing...");
    }
    public void videocall(){
        System.out.println("Video Calling...");
    }

}
class _01interfaces2 {
    public static void main(String[] args) {
        smartphone sp = new smartphone();
        sp.call();
        sp.sms();
        sp.click();
        sp.record();
        sp.play();
        sp.stop();
        sp.videocall();

        phone  p = sp;      //reference of object of smartphone is assigned to reference variable of phone
        camera c = sp;
        ImusicPlayer i = sp;

        p.call();
        p.sms();
        c.click();
        c.record();
        i.stop();
        i.play();
    }
}