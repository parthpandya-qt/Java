class studentParameter{
    public String name;
    public int age;
    public String roll;
    public String toString(){
        return "Name of student is "+name+" age is "+age+" roll is "+roll;
    }  // returns the string representation of object
}


class _07studentClass {
    public static void main(String[] args) {
        studentParameter obj = new studentParameter();
        obj.name="Jack";
        obj.age=18;
        obj.roll="A";
        System.out.println(obj);


    }
}