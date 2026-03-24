class subject{
    private String roll;
    private float maxScore;
    private float obtainedScore;
    private String name;
    public subject(float maxScore,float obtainedScore,String name){

        this.maxScore=maxScore;
        this.obtainedScore=obtainedScore;
        this.name=name;
    }

    public float getMaxScore(){
        return maxScore;
    }
    public float getObtainedScore(){
        return obtainedScore;
    }
    public String getName(){
        return name;
    }
    public void setMaxmarks(float maxscore){
        this.maxScore=maxscore;
    }
    public void setObtainedScore(float obtainedscore){
        this.obtainedScore=obtainedscore;
    }
    public String toString(){
        return "Name of subject is "+name+" obtained marks "+ obtainedScore+" out of "+maxScore;
    }
}
class student{
    private String roll;
    private subject subjects[];   // array

    public student(String roll, subject subjects[]){
        this.roll = roll;
        this.subjects = subjects;
    }

    public String getRoll(){
        return roll;
    }

    public subject[] getSubjects(){
        return subjects;
    }

    public void display(){
        System.out.println("Student: " + roll);
        for(subject s : subjects){
            System.out.println(s);
        }
    }
}
class _09constructors3{
    public static void main(String[] args) {
        subject subs1[] = new subject[3];
        subs1[0]=new subject(100,93,"Physics");
        subs1[1]=new subject(100,90,"Chemistry");
        subs1[2]=new subject(100,96,"Maths");

        student student1[] = new student[1];
        student1[0]= new student("Parth Pandya",subs1);
        student1[0].display();

    }
}