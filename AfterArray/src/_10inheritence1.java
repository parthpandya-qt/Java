class circle{
    public float radius;

    public float getArea(){
        return (float)Math.PI*(radius*radius);
    }
}
class cylinder extends circle{
    public float height;

    public float volume(){
        return getArea()*height;
    }
}

class _10inheritence1 {
    public static void main(String[] args) {
        cylinder cy = new cylinder();
        cy.radius=10.34f;
        cy.height=14.34f;
        System.out.println(cy.getArea());
        System.out.println(cy.volume());
    }
}