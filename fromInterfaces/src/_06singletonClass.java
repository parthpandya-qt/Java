class singletonClass1{
    private float milkQty;
    private float coffeeQty;
    private float waterQty;
    private float sugarQty;
    private static singletonClass1 my = null;   //private static instance variable
    private singletonClass1() {
        milkQty = 100.0f;
        coffeeQty = 100.0f;
        waterQty = 100.0f;
        sugarQty = 100.0f;
    }
    public void fillWater(float waterQty){
        this.waterQty = waterQty;
    }
    public void fillCoffee(float coffeeQty){
        this.coffeeQty = coffeeQty;
    }
    public void fillSugar(float sugarQty){
        this.sugarQty = sugarQty;
    }
    public void fillMilk(float milkQty){
        this.milkQty = milkQty;
    }

    static public singletonClass1 getInstance(){
        if(my == null){
            my = new singletonClass1();
        }
        return my;
    }
}
class _06singletonClass1{
    public static void main(String[] args) {
        singletonClass1 my1 = singletonClass1.getInstance();
        singletonClass1 my2 = singletonClass1.getInstance();
        singletonClass1 my3 = singletonClass1.getInstance();

        System.out.println(my1==my2);
    }
}

