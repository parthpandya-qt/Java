class staticKeyword{
    static float price = 1000000;
    float a=10,b=20;
    void show(){
        System.out.println(a);
        System.out.println(b);
    }
    static void display(){
        System.out.println("price:"+price);
    }
    static void onRoadPrice(String city){
        switch(city){
            case "Delhi":
                System.out.println(price+price*.9);
            case "Mumbai":
                System.out.println(price+price*.8);
        }
    }
}



class _04staticmember{
    public static void main(String[] args) {
    System.out.println(staticKeyword.price);
    staticKeyword.onRoadPrice("Delhi");

    staticKeyword h1 = new staticKeyword();
    staticKeyword h2 = new staticKeyword();


    h1.price = 100;
    System.out.println(h1.price); //change the real value of price inside the class and it will reflect in all the objects of the class because price is a static variable and it is shared among all the objects of the class
    System.out.println(h2.price); //output will be 100
    System.out.println(staticKeyword.price); //output will be 100
    }
}