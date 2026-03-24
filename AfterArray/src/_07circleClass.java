class circleParameters{
    public double radius;
    public double area(){
        return Math.PI * radius * radius;
    }
    public double circumference(){
        return 2*Math.PI * radius;
    }
}



class _06circleClass {

    public static void main(String[] args) {
            circleParameters p = new circleParameters();
            p.radius = 2.0;
            double circumference = p.circumference();
            double area = p.area();
            System.out.println(circumference);
            System.out.println(area);

            circleParameters p1 = new circleParameters();
            p1.radius = 6.0;
            System.out.println(p1.radius);
            System.out.println(p1.circumference());
            System.out.println(p1.area());
    }
}