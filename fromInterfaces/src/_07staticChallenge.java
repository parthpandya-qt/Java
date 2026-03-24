import java.lang.*;
import java.util.*;


class generateId{
    private String roll;
    private static int counter=1;
    private String generateid(){
        String ID;
        Date d = new Date();
        ID="EN"+(d.getYear()+1900)+counter;
        counter++;
        return ID;
    }
    generateId(){
        this.roll=generateid();
    }
    String getID(){
        return this.roll;
    }

}
class _07staticChallenge{
    public static void main(String[] args) {
        generateId user1=new generateId();
        generateId user2=new generateId();
        generateId user3=new generateId();
        System.out.println(user1.getID());
        System.out.println(user2.getID());
        System.out.println(user3.getID());
    }
}